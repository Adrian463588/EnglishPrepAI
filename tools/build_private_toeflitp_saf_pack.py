#!/usr/bin/env python3
"""Local-only converter turning private PAKET SOAL PDFs/scripts into a SAF-importable ZIP.

Per AGENTS.md Rule 8, output ZIPs stay local on the owner's machine/phone and must never be
committed to Git or bundled inside release APKs.
"""

from __future__ import annotations

import argparse
import hashlib
import json
import re
import zipfile
from pathlib import Path
import pymupdf


def parse_numbered_questions(pdf_path: Path) -> list[dict]:
    doc = pymupdf.open(str(pdf_path))
    full_text = "\n".join(doc[i].get_text("text") for i in range(doc.page_count))
    doc.close()

    blocks = re.split(r"(?m)(?=^\s*\d{1,2}\.\s+)", full_text)
    items: list[dict] = []
    for blk in blocks:
        m = re.match(r"^\s*(\d{1,2})\.\s+(.*)", blk, flags=re.S)
        if not m:
            continue
        qnum = int(m.group(1))
        body = re.sub(r"\s+", " ", m.group(2)).strip()
        opt_matches = list(re.finditer(r"\(([A-D])\)\s*([^\(\)]+)", body))
        if len(opt_matches) >= 4:
            stem = body[: opt_matches[0].start()].strip()
            options = [om.group(2).strip() for om in opt_matches[:4]]
        else:
            stem = body
            options = ["(A)", "(B)", "(C)", "(D)"]
        if qnum < 1 or qnum > 50 or not stem:
            continue
        section = "LISTENING" if len(items) < 50 else ("STRUCTURE" if len(items) < 90 else "READING")
        items.append(
            {
                "id": f"PRIV-{qnum:02d}-{len(items) + 1:03d}",
                "section": section,
                "taskType": "CHOICE_SINGLE",
                "prompt": stem,
                "options": options,
                "answer": options[0],
                "acceptedAnswers": [options[0]],
                "explanation": "Sertakan kunci jawaban dari Skrip/Answer Key lokal Anda.",
                "rationaleSource": pdf_path.name,
                "difficulty": "B2",
                "points": 1,
                "license": "Private-Personal-Study-Only",
                "reviewStatus": "LOCAL_SAF_IMPORT",
            }
        )
    return items[:140]


def build_saf_zip(source_pdf: Path, output_zip: Path, pack_id: str, title: str) -> Path:
    items = parse_numbered_questions(source_pdf)
    payload = {
        "schemaVersion": 1,
        "packId": pack_id,
        "exam": "ITP_L1",
        "edition": "local-private",
        "title": title,
        "theme": "Private local import converted via tools/build_private_toeflitp_saf_pack.py",
        "status": "READY" if len(items) == 140 else "SAMPLE",
        "blueprintCount": 140,
        "durationMinutes": 115,
        "blueprintDurationMinutes": 115,
        "license": "Private-Personal-Study-Only",
        "provenance": source_pdf.name,
        "checksum": "",
        "passages": [],
        "assets": [],
        "items": items,
    }
    raw = json.dumps(payload, indent=2, ensure_ascii=False).encode("utf-8")
    payload["checksum"] = hashlib.sha256(raw).hexdigest()
    final_json = json.dumps(payload, indent=2, ensure_ascii=False).encode("utf-8")

    output_zip.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(output_zip, "w", compression=zipfile.ZIP_DEFLATED) as zf:
        zf.writestr("pack.json", final_json)
    return output_zip


def main() -> int:
    parser = argparse.ArgumentParser(description="Convert a local TOEFL ITP PDF into a private SAF ZIP.")
    parser.add_argument("--pdf", required=True, type=Path, help="Path to local question PDF")
    parser.add_argument("--out", required=True, type=Path, help="Destination .zip path outside Git repo")
    parser.add_argument("--pack-id", default="LOCAL-ITP-01")
    parser.add_argument("--title", default="Private Local TOEFL ITP Practice Set")
    args = parser.parse_args()
    out = build_saf_zip(args.pdf, args.out, args.pack_id, args.title)
    print(f"Wrote private SAF zip: {out}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
