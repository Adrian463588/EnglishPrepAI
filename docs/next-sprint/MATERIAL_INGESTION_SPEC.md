# Material Ingestion Specification (`TOEFLITP`)

- **Pipeline:** `tools/ingest_toeflitp_bank.py` (audit & reports -> `docs/content/*`) + `tools/curriculum_toeflitp_comprehensive.py` (original competency transformation) + `tools/build_private_toeflitp_saf_pack.py` (owner-local private SAF ZIP builder).
- **Zero-Leaks Guarantee:** `material_bank/TOEFLITP/` is excluded via `.gitignore` and enforced by `tools/devsecops_scan.py`.
- **Verification:** `tools/test_sprint015_pipeline.py` verifies `SOURCE_REGISTRY.json` covers all 14 discovered files, `curriculum.json` has 70 valid modules (`>=210` drills), `vocab_bank.json` has `>=190` entries with zero duplicates, and all 18 READY packs pass `validate_pack_collection`.
