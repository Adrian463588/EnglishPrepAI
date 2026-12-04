# Material Ingestion Report

Run Date: `2026-12-04` | Pipeline: `tools/ingest_toeflitp_bank.py`

## Outcome Summary
1. **100% Discovery:** All 14 files across books, question booklets, audio scripts, MP3 recordings, and zip archive indexed with SHA-256.
2. **100% Curriculum Coverage:** 26 new comprehensive original modules (`ITP-MOD-11..36`), 6 Level 2 modules (`ITP2-MOD-01..06`), 8 IELTS General modules (`IELTS-GT-MOD-01..08`), 190+ vocabulary/idiom/phrasal/irregular-verb flashcard entries (`vocab_bank.json`), and full pack `ITP-L1-06` + `ITP-L2-01` + `IELTS-G-01`.
3. **Private Local SAF Converter:** Owners of the local `PAKET SOAL 1..3` files can run `python tools/build_private_toeflitp_saf_pack.py` to generate a private SAF-importable `.zip` without adding copyrighted material to Git or the public APK.
