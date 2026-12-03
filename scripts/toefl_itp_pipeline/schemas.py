"""Strict Pydantic schemas and deduplication checks for TOEFL ITP Level 1 assets."""

from __future__ import annotations

import re
from enum import Enum
from typing import Dict, List, Optional, Tuple

from pydantic import BaseModel, Field, field_validator, model_validator

APPROVED_LICENSES = {
    "Original",
    "CC BY 4.0",
    "CC BY-SA 4.0",
    "Public Domain",
    "CC BY 4.0 / Original",
    "CC BY 4.0 / OER",
    "OER / Original",
    "Public Domain / Original",
}


class RightsStatus(str, Enum):
    APPROVED_ORIGINAL = "APPROVED_ORIGINAL"
    APPROVED_CC_BY = "APPROVED_CC_BY"
    REFERENCE_ONLY = "REFERENCE_ONLY"
    EXCLUDED_RESTRICTED = "EXCLUDED_RESTRICTED"


class SourceManifestEntry(BaseModel):
    source_id: str = Field(min_length=3)
    title: str = Field(min_length=3)
    url: str = Field(min_length=4)
    content_type: str = Field(min_length=2)
    license: str = Field(min_length=2)
    rights_status: RightsStatus
    intended_use: str = Field(min_length=3)
    local_path: Optional[str] = None
    sha256: Optional[str] = None


class DrillItemModel(BaseModel):
    id: str = Field(min_length=3)
    taskType: str
    prompt: str = Field(min_length=5)
    options: List[str]
    answer: str
    explanation: str = Field(min_length=5)

    @model_validator(mode="after")
    def validate_choices_and_key(self) -> "DrillItemModel":
        cleaned = [o.strip() for o in self.options if o.strip()]
        if self.taskType in ("CHOICE_SINGLE", "ERROR_IDENTIFICATION"):
            if len(cleaned) != 4:
                raise ValueError(f"Drill {self.id} must have 4 non-empty options, got {len(cleaned)}")
            if len(set(cleaned)) != 4:
                raise ValueError(f"Drill {self.id} has duplicate options")
            if self.answer.strip() not in cleaned:
                raise ValueError(f"Drill {self.id} answer key not found in options")
        return self


class MasteryTopicModel(BaseModel):
    id: str = Field(min_length=3)
    examId: str
    section: str
    title: str = Field(min_length=3)
    objective: str = Field(min_length=5)
    theory: str = Field(min_length=10)
    workedExample: str = Field(min_length=5)
    commonMistake: str = Field(min_length=5)
    difficulty: str
    estimatedMinutes: int = Field(gt=0)
    sortIndex: int
    license: str
    provenance: str
    drills: List[DrillItemModel]

    @field_validator("license")
    @classmethod
    def check_license(cls, v: str) -> str:
        if v not in APPROVED_LICENSES:
            raise ValueError(f"Disallowed license '{v}'")
        return v


class MediaAssetModel(BaseModel):
    id: str = Field(min_length=3)
    relativePath: str = Field(min_length=3)
    kind: str
    caption: str = Field(min_length=3)
    license: str
    sha256: str = Field(min_length=64, max_length=64)
    byteSize: int = Field(gt=0)
    durationMs: int = Field(gt=0)

    @field_validator("license")
    @classmethod
    def check_license(cls, v: str) -> str:
        if v not in APPROVED_LICENSES:
            raise ValueError(f"Disallowed asset license '{v}'")
        return v


class PassageModel(BaseModel):
    id: str = Field(min_length=3)
    title: str = Field(min_length=3)
    body: str = Field(min_length=20)
    license: str = "Original"
    sourceLicense: Optional[str] = None
    readingOrder: int

    @model_validator(mode="after")
    def validate_passage_license(self) -> "PassageModel":
        eff = self.sourceLicense or self.license
        if eff not in APPROVED_LICENSES:
            raise ValueError(f"Disallowed passage license '{eff}'")
        return self


class TestItemModel(BaseModel):
    id: str = Field(min_length=3)
    section: str
    taskType: str
    prompt: str = Field(min_length=5)
    options: List[str]
    answer: str
    explanation: str = Field(min_length=5)
    rationaleSource: str = Field(min_length=2)
    difficulty: str
    points: int = Field(gt=0)
    license: str
    reviewStatus: str
    passageId: Optional[str] = None
    audioAssetId: Optional[str] = None
    sortIndex: int

    @field_validator("license")
    @classmethod
    def check_license(cls, v: str) -> str:
        if v not in APPROVED_LICENSES:
            raise ValueError(f"Disallowed item license '{v}'")
        return v

    @model_validator(mode="after")
    def validate_item(self) -> "TestItemModel":
        cleaned = [o.strip() for o in self.options if o.strip()]
        if len(cleaned) != 4:
            raise ValueError(f"Item {self.id} must have 4 distinct non-empty options, got {len(cleaned)}")
        if len(set(cleaned)) != 4:
            raise ValueError(f"Item {self.id} contains duplicate options")
        if self.answer.strip() not in cleaned:
            raise ValueError(f"Item {self.id} answer key not present in options")
        if self.taskType == "ERROR_IDENTIFICATION":
            for marker in ("[A]", "[B]", "[C]", "[D]"):
                if marker not in self.prompt:
                    raise ValueError(f"Error ID item {self.id} missing marker {marker} in prompt")
        return self


class ItpFullFormModel(BaseModel):
    packId: str = Field(min_length=3)
    exam: str
    edition: str
    title: str
    status: str
    blueprintCount: int = 140
    availableCount: int = 140
    durationMinutes: int = 115
    license: str
    passages: List[PassageModel]
    assets: List[MediaAssetModel]
    items: List[TestItemModel]

    @field_validator("exam")
    @classmethod
    def must_be_itp_l1(cls, v: str) -> str:
        if v != "ITP_L1":
            raise ValueError(f"Expected ITP_L1 form, got {v}")
        return v

    @field_validator("license")
    @classmethod
    def check_pack_license(cls, v: str) -> str:
        if v not in APPROVED_LICENSES:
            raise ValueError(f"Disallowed pack license '{v}'")
        return v

    @model_validator(mode="after")
    def validate_section_blueprint(self) -> "ItpFullFormModel":
        if len(self.items) != 140:
            raise ValueError(f"Pack {self.packId} expected 140 items, got {len(self.items)}")
        listening = [q for q in self.items if q.section == "LISTENING"]
        structure = [q for q in self.items if q.section == "STRUCTURE"]
        reading = [q for q in self.items if q.section == "READING"]
        if len(listening) != 50 or len(structure) != 40 or len(reading) != 50:
            raise ValueError(
                f"Pack {self.packId} invalid section counts: L={len(listening)} S={len(structure)} R={len(reading)}"
            )
        completion = [q for q in structure if q.taskType == "CHOICE_SINGLE"]
        error_id = [q for q in structure if q.taskType == "ERROR_IDENTIFICATION"]
        if len(completion) != 15 or len(error_id) != 25:
            raise ValueError(
                f"Pack {self.packId} Structure split must be 15 completion / 25 error ID, "
                f"got {len(completion)}/{len(error_id)}"
            )
        passage_ids = {p.id for p in self.passages}
        asset_ids = {a.id for a in self.assets}
        for q in listening:
            if not q.audioAssetId or q.audioAssetId not in asset_ids:
                raise ValueError(f"Listening item {q.id} missing valid audioAssetId")
        for q in reading:
            if not q.passageId or q.passageId not in passage_ids:
                raise ValueError(f"Reading item {q.id} missing valid passageId")
        return self


class OerStudyDigestModel(BaseModel):
    sourceId: str = Field(min_length=3)
    fileName: str
    title: str
    skill: str
    license: str
    pageNumber: int = Field(gt=0)
    excerpt: str = Field(min_length=40)

    @field_validator("license")
    @classmethod
    def check_oer_license(cls, v: str) -> str:
        if v not in APPROVED_LICENSES:
            raise ValueError(f"Disallowed OER digest license '{v}'")
        return v


def normalize_prompt_key(text: str) -> str:
    """Normalize whitespace and punctuation for exact/near-duplicate prompt detection."""
    cleaned = re.sub(r"\[[a-d]\]", "", text.lower())
    cleaned = re.sub(r"[^a-z0-9\s]", " ", cleaned)
    return re.sub(r"\s+", " ", cleaned).strip()


def detect_duplicate_prompts(items: List[Tuple[str, str]]) -> List[Tuple[str, str, str]]:
    """Return list of (existing_id, duplicate_id, normalized_stem) collisions."""
    seen: Dict[str, str] = {}
    collisions: List[Tuple[str, str, str]] = []
    for item_id, prompt in items:
        key = normalize_prompt_key(prompt)
        if not key:
            continue
        if key in seen:
            collisions.append((seen[key], item_id, key))
        else:
            seen[key] = item_id
    return collisions
