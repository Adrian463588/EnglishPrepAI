"""Validate TOEFL ITP Level 1 packs, curriculum modules & OER digests into deterministic Android seed assets."""

from __future__ import annotations

import hashlib
import json
import sys
from pathlib import Path
from typing import List, Tuple

if __package__ in (None, ""):
    sys.path.insert(0, str(Path(__file__).resolve().parents[2]))

from scripts.toefl_itp_pipeline.extract_pdf_bank import extract_all_cleared_oer_digests
from scripts.toefl_itp_pipeline.schemas import (
    ItpFullFormModel,
    MasteryTopicModel,
    detect_duplicate_prompts,
)

REPO_ROOT = Path(__file__).resolve().parents[2]
ASSETS_ROOT = REPO_ROOT / "app" / "src" / "main" / "assets"
PACKS_DIR = ASSETS_ROOT / "packs"
CURRICULUM_FILE = ASSETS_ROOT / "curriculum" / "curriculum.json"
OUT_DIR = ASSETS_ROOT / "toefl_itp"

ITP_PACK_IDS = ["ITP-L1-01", "ITP-L1-02", "ITP-L1-03", "ITP-L1-04", "ITP-L1-05"]


def _sha256_bytes(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def build_verified_itp_bundle(
    assets_root: Path = ASSETS_ROOT,
    out_dir: Path = OUT_DIR,
) -> Tuple[dict, dict]:
    packs: List[ItpFullFormModel] = []
    all_item_ids = set()
    prompt_pairs: List[Tuple[str, str]] = []
    verified_audio_count = 0

    for pack_id in ITP_PACK_IDS:
        pack_path = assets_root / "packs" / f"{pack_id}.json"
        raw = json.loads(pack_path.read_text(encoding="utf-8"))
        model = ItpFullFormModel.model_validate(raw)

        for asset in model.assets:
            audio_file = assets_root / asset.relativePath
            if not audio_file.is_file():
                raise FileNotFoundError(f"Missing bundled audio file {audio_file}")
            actual_sha = _sha256_bytes(audio_file.read_bytes())
            if actual_sha != asset.sha256:
                raise ValueError(f"SHA-256 mismatch for {asset.relativePath}: {actual_sha} != {asset.sha256}")
            verified_audio_count += 1

        for item in model.items:
            if item.id in all_item_ids:
                raise ValueError(f"Duplicate item ID across packs: {item.id}")
            all_item_ids.add(item.id)
            prompt_pairs.append((item.id, item.prompt))
        packs.append(model)

    collisions = detect_duplicate_prompts(prompt_pairs)
    if collisions:
        first = collisions[0]
        raise ValueError(f"Duplicate/near-duplicate prompt collision: {first[0]} vs {first[1]}")

    curriculum_raw = json.loads((assets_root / "curriculum" / "curriculum.json").read_text(encoding="utf-8"))
    modules: List[MasteryTopicModel] = []
    for mod in curriculum_raw.get("modules", []):
        if mod.get("examId") == "ITP_L1":
            topic = MasteryTopicModel.model_validate(mod)
            modules.append(topic)
    modules.sort(key=lambda m: m.sortIndex)

    if len(modules) < 10:
        raise ValueError(f"Expected >=10 ITP_L1 mastery modules, found {len(modules)}")

    oer_digests = extract_all_cleared_oer_digests()

    bundle = {
        "schemaVersion": 1,
        "exam": "ITP_L1",
        "formsCount": len(packs),
        "totalFormItems": sum(p.availableCount for p in packs),
        "masteryTopicsCount": len(modules),
        "totalMasteryDrills": sum(len(m.drills) for m in modules),
        "oerDigestsCount": len(oer_digests),
        "forms": [
            {
                "packId": p.packId,
                "title": p.title,
                "status": p.status,
                "itemCount": len(p.items),
                "durationMinutes": p.durationMinutes,
                "sections": {
                    "LISTENING": sum(1 for q in p.items if q.section == "LISTENING"),
                    "STRUCTURE": sum(1 for q in p.items if q.section == "STRUCTURE"),
                    "READING": sum(1 for q in p.items if q.section == "READING"),
                },
                "license": p.license,
            }
            for p in packs
        ],
        "masteryTopics": [
            {
                "id": m.id,
                "section": m.section,
                "title": m.title,
                "difficulty": m.difficulty,
                "estimatedMinutes": m.estimatedMinutes,
                "drillCount": len(m.drills),
                "license": m.license,
            }
            for m in modules
        ],
        "oerDigests": [d.model_dump(mode="json") for d in oer_digests],
    }

    bundle_bytes = (json.dumps(bundle, indent=2, ensure_ascii=False, sort_keys=True) + "\n").encode("utf-8")
    bundle_sha = _sha256_bytes(bundle_bytes)

    manifest = {
        "schemaVersion": 1,
        "bundleFile": "itp_seed_bundle.json",
        "bundleSha256": bundle_sha,
        "formsCount": bundle["formsCount"],
        "totalFormItems": bundle["totalFormItems"],
        "verifiedAudioFiles": verified_audio_count,
        "masteryTopicsCount": bundle["masteryTopicsCount"],
        "totalMasteryDrills": bundle["totalMasteryDrills"],
        "oerDigestsCount": bundle["oerDigestsCount"],
        "duplicatePromptCollisions": 0,
    }
    manifest_bytes = (json.dumps(manifest, indent=2, ensure_ascii=False, sort_keys=True) + "\n").encode("utf-8")

    out_dir.mkdir(parents=True, exist_ok=True)
    (out_dir / "itp_seed_bundle.json").write_bytes(bundle_bytes)
    (out_dir / "manifest.json").write_bytes(manifest_bytes)
    return bundle, manifest


def main() -> None:
    bundle, manifest = build_verified_itp_bundle()
    print(
        f"Built TOEFL ITP seed bundle: {bundle['formsCount']} forms ({bundle['totalFormItems']} items), "
        f"{manifest['verifiedAudioFiles']} verified audio files, {bundle['masteryTopicsCount']} mastery topics "
        f"({bundle['totalMasteryDrills']} drills), {bundle['oerDigestsCount']} OER digests, "
        f"sha256={manifest['bundleSha256'][:12]}..."
    )


if __name__ == "__main__":
    main()
