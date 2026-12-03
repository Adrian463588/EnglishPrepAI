"""Layout-aware PyMuPDF extractor limited strictly to cleared open OER PDFs."""

from __future__ import annotations

import json
import re
import sys
from pathlib import Path
from typing import List

import pymupdf

if __package__ in (None, ""):
    sys.path.insert(0, str(Path(__file__).resolve().parents[2]))

from scripts.toefl_itp_pipeline.schemas import APPROVED_LICENSES, OerStudyDigestModel

REPO_ROOT = Path(__file__).resolve().parents[2]
MANIFEST_PATH = REPO_ROOT / "material_bank" / "MANIFEST.json"

TOPIC_KEYWORDS = {
    "STRUCTURE": ("clause", "verb", "agreement", "parallel", "adjective", "passive", "modifier"),
    "READING": ("main idea", "inference", "vocabulary", "passage", "evidence", "topic sentence"),
    "LISTENING": ("listening", "dialogue", "conversation", "lecture", "speaker", "stress"),
}


def _clean_text(text: str) -> str:
    lines = [re.sub(r"\s+", " ", line).strip() for line in text.splitlines()]
    joined = " ".join(line for line in lines if line and not re.fullmatch(r"\d{1,4}", line))
    return re.sub(r"\s+", " ", joined).strip()


def extract_digests_from_pdf(
    pdf_path: Path,
    source_id: str,
    title: str,
    skill: str,
    license_name: str,
    max_pages_to_scan: int = 12,
    max_digests: int = 2,
) -> List[OerStudyDigestModel]:
    """Extract clean, page-attributed concept blocks from one cleared open OER PDF."""
    if license_name not in APPROVED_LICENSES:
        raise ValueError(f"Refusing to extract non-allowlisted license '{license_name}' from {pdf_path.name}")
    if not pdf_path.is_file():
        return []

    keywords = TOPIC_KEYWORDS.get(skill.upper(), TOPIC_KEYWORDS["STRUCTURE"])
    digests: List[OerStudyDigestModel] = []
    seen_excerpts = set()

    with pymupdf.open(pdf_path) as doc:
        limit = min(len(doc), max_pages_to_scan)
        for idx in range(limit):
            raw = doc[idx].get_text("text", sort=True)
            cleaned = _clean_text(raw)
            if len(cleaned) < 120:
                continue
            low = cleaned.lower()
            # Skip front-matter copyright/table-of-contents boilerplate when looking for instructional text
            if idx < 2 and "table of contents" in low:
                continue
            if not any(kw in low for kw in keywords) and len(digests) > 0:
                continue
            excerpt = cleaned[:420].rstrip()
            if excerpt in seen_excerpts:
                continue
            seen_excerpts.add(excerpt)
            digests.append(
                OerStudyDigestModel(
                    sourceId=source_id,
                    fileName=pdf_path.name,
                    title=title,
                    skill=skill,
                    license=license_name,
                    pageNumber=idx + 1,
                    excerpt=excerpt,
                )
            )
            if len(digests) >= max_digests:
                break
    return digests


def extract_all_cleared_oer_digests(manifest_path: Path = MANIFEST_PATH) -> List[OerStudyDigestModel]:
    """Extract digests ONLY for tier=='open_oer' & redistributable==True entries."""
    if not manifest_path.is_file():
        return []
    manifest = json.loads(manifest_path.read_text(encoding="utf-8"))
    results: List[OerStudyDigestModel] = []
    sources = sorted(manifest.get("sources", []), key=lambda s: s["id"])
    for src in sources:
        if src.get("tier") != "open_oer" or src.get("redistributable") is not True:
            continue
        if src.get("license") not in APPROVED_LICENSES:
            continue
        pdf_path = REPO_ROOT / src["localRelativePath"]
        results.extend(
            extract_digests_from_pdf(
                pdf_path=pdf_path,
                source_id=src["id"],
                title=src["title"],
                skill=src.get("skill", "STRUCTURE"),
                license_name=src["license"],
            )
        )
    return results


if __name__ == "__main__":
    items = extract_all_cleared_oer_digests()
    print(f"Extracted {len(items)} cleared OER study digests via PyMuPDF.")
