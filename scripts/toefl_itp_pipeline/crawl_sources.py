"""Generate and optionally check the TOEFL ITP source & rights manifest."""

from __future__ import annotations

import argparse
import json
import sys
from pathlib import Path
from typing import List
from urllib.parse import urlparse
from urllib.robotparser import RobotFileParser

import httpx

if __package__ in (None, ""):
    sys.path.insert(0, str(Path(__file__).resolve().parents[2]))

from scripts.toefl_itp_pipeline.schemas import RightsStatus, SourceManifestEntry

REPO_ROOT = Path(__file__).resolve().parents[2]
MANIFEST_IN = REPO_ROOT / "material_bank" / "MANIFEST.json"
MANIFEST_OUT = REPO_ROOT / "scripts" / "toefl_itp_pipeline" / "sources_manifest.json"

EXTERNAL_DISCOVERY_LEDGER: List[SourceManifestEntry] = [
    SourceManifestEntry(
        source_id="REF-ETS-ITP-CONTENT",
        title="ETS TOEFL ITP Test Content & Timing Specification",
        url="https://www.ets.org/toefl/itp/test-content.html",
        content_type="text/html",
        license="ETS Copyright (Reference Only)",
        rights_status=RightsStatus.REFERENCE_ONLY,
        intended_use="Authoritative Level 1/2 section counts & timer specification reference",
    ),
    SourceManifestEntry(
        source_id="REF-ETS-ITP-SCORING",
        title="ETS TOEFL ITP Score Interpretation & Reporting",
        url="https://www.ets.org/toefl/itp/scoring.html",
        content_type="text/html",
        license="ETS Copyright (Reference Only)",
        rights_status=RightsStatus.REFERENCE_ONLY,
        intended_use="Score scale (310-677 / 200-500) & CEFR mapping reference",
    ),
    SourceManifestEntry(
        source_id="REF-IIEF-ID",
        title="IIEF Indonesia Official TOEFL ITP Benchmark Reference",
        url="https://www.iief.or.id/toefl-family-of-assessments/toefl-itp-assessment-series",
        content_type="text/html",
        license="IIEF / ETS Copyright (Reference Only)",
        rights_status=RightsStatus.REFERENCE_ONLY,
        intended_use="Indonesian scholarship & institutional target reference",
    ),
    SourceManifestEntry(
        source_id="REF-BREHE-GRAMMAR",
        title="Brehe's Grammar Anatomy (CC BY-SA 4.0 OER Reference)",
        url="https://collection.bccampus.ca/resource/gzgRcPDb/",
        content_type="application/pdf",
        license="CC BY-SA 4.0",
        rights_status=RightsStatus.REFERENCE_ONLY,
        intended_use="Grammar curriculum topic structure reference",
    ),
    SourceManifestEntry(
        source_id="EXCL-WRITE-IMPROVE-2024",
        title="Cambridge Write & Improve Corpus 2024",
        url="https://researchdatasets.cambridge.org/datasets/write-and-improve-corpus-2024",
        content_type="dataset",
        license="Restricted (No onward redistribution)",
        rights_status=RightsStatus.EXCLUDED_RESTRICTED,
        intended_use="Excluded from bundled app bank per rights review",
    ),
    SourceManifestEntry(
        source_id="ORIG-ITP-L1-PACKS",
        title="English Prep Original TOEFL ITP Level 1 Forms 01-05 & Modules 01-10",
        url="local://app/src/main/assets/packs/ITP-L1-01..05.json",
        content_type="application/json",
        license="Original",
        rights_status=RightsStatus.APPROVED_ORIGINAL,
        intended_use="Offline 5x140 practice exams, 390 audio assets & 10 mastery lessons",
    ),
]


def _check_robots_and_head(client: httpx.Client, url: str) -> str:
    parsed = urlparse(url)
    if parsed.scheme not in ("http", "https"):
        return "SKIPPED_LOCAL"
    robots_url = f"{parsed.scheme}://{parsed.netloc}/robots.txt"
    rp = RobotFileParser()
    try:
        r = client.get(robots_url, timeout=5.0)
        if r.status_code == 200:
            rp.parse(r.text.splitlines())
            if not rp.can_fetch("EnglishPrepBot/1.0", url):
                return "DISALLOWED_BY_ROBOTS"
    except httpx.HTTPError:
        return "ROBOTS_UNREACHABLE"
    try:
        head = client.head(url, timeout=5.0, follow_redirects=True)
        return f"HTTP_{head.status_code}"
    except httpx.HTTPError:
        return "HTTP_ERROR"


def build_sources_manifest(check_online: bool = False) -> dict:
    entries: List[SourceManifestEntry] = list(EXTERNAL_DISCOVERY_LEDGER)
    if MANIFEST_IN.is_file():
        raw = json.loads(MANIFEST_IN.read_text(encoding="utf-8"))
        for src in raw.get("sources", []):
            is_open = src.get("tier") == "open_oer" and src.get("redistributable") is True
            status = RightsStatus.APPROVED_CC_BY if is_open else RightsStatus.EXCLUDED_RESTRICTED
            entries.append(
                SourceManifestEntry(
                    source_id=src["id"],
                    title=src["title"],
                    url=src["url"],
                    content_type="application/pdf",
                    license=src["license"],
                    rights_status=status,
                    intended_use=(
                        "Offline cleared OER extraction via pymupdf"
                        if is_open
                        else "Local/copyrighted reference excluded from redistribution"
                    ),
                    local_path=src.get("localRelativePath") if is_open else None,
                    sha256=src.get("sha256") if is_open else None,
                )
            )

    entries.sort(key=lambda e: e.source_id)
    online_checks = {}
    if check_online:
        with httpx.Client(headers={"User-Agent": "EnglishPrepBot/1.0"}) as client:
            for e in entries:
                if e.rights_status != RightsStatus.EXCLUDED_RESTRICTED:
                    online_checks[e.source_id] = _check_robots_and_head(client, e.url)

    payload = {
        "schemaVersion": 1,
        "approvedCount": sum(
            1
            for e in entries
            if e.rights_status in (RightsStatus.APPROVED_ORIGINAL, RightsStatus.APPROVED_CC_BY)
        ),
        "referenceOnlyCount": sum(1 for e in entries if e.rights_status == RightsStatus.REFERENCE_ONLY),
        "excludedCount": sum(1 for e in entries if e.rights_status == RightsStatus.EXCLUDED_RESTRICTED),
        "sources": [e.model_dump(mode="json") for e in entries],
    }
    if check_online:
        payload["onlineChecks"] = online_checks
    return payload


def main() -> None:
    parser = argparse.ArgumentParser(description="Build TOEFL ITP source & license manifest.")
    parser.add_argument("--check-online", action="store_true", help="Respect robots.txt and check HTTP HEAD status.")
    parser.add_argument("--output", type=Path, default=MANIFEST_OUT)
    args = parser.parse_args()

    payload = build_sources_manifest(check_online=args.check_online)
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps(payload, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(
        f"Wrote {args.output} ({len(payload['sources'])} sources: "
        f"{payload['approvedCount']} approved, {payload['referenceOnlyCount']} ref-only, "
        f"{payload['excludedCount']} excluded)"
    )


if __name__ == "__main__":
    main()
