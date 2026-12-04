# Acceptance Evidence — Sprint 015

**Overall Status:** `VERIFIED` (`2026-12-04`)

## Executed Gates
- **TOEFLITP Inventory & Asset Pipeline**: `python tools/ingest_toeflitp_bank.py` inventoried all `14` copyrighted files with SHA-256 and topic mappings into `docs/content/*` while keeping `material_bank/TOEFLITP/` ignored in `.gitignore`. `python tools/generate_assets.py` built `70` modules, `18` READY packs (`2,045` questions), `3` QuALITY `SAMPLE` packs (`12` questions), `452` IMA-ADPCM WAVs (`65.38 MB`), and `219` `vocab_bank.json` entries.
- **Python & DevSecOps Tests**: `python -m unittest scripts.test_ingest_datasets scripts.toefl_itp_pipeline.test_pipeline tools.test_sprint015_pipeline` passed `12/12` (`OK`). `python tools/devsecops_scan.py` passed (`0` secrets/hygiene alerts).
- **JVM Unit & Visual Tests**: `:core:scoring:test` `19/19`, `:core:model:test` `5/5`, `:app:testDebugUnitTest` `79/79` (including `TutorEvaluationSuiteTest` 200 cases, `AssetSeederAndFtsTest`, `UiAndAccessibilityTest`), and `:app:verifyRoborazziDebug` passed (`vocab_flashcard_light`, `vocab_flashcard_dark`, `home_*`, `module_*`, etc. visually inspected via `read_file`).
- **Lint & APK Security**: `:app:lintDebug` reported `0` errors (`82` warnings). `assembleDebug` (`app-debug.apk`, `209.61 MB`) and R8 `assembleRelease` (`app-release-unsigned.apk`, `189.74 MB`) verified with `aapt2 dump badging` (`0` `android.permission.INTERNET`).
- **Connected Physical Device QA (`SM-G988B`, `RRCN3008VYE`, Android 13)**: `:app:connectedDebugAndroidTest` passed `6/6` (`0` failed, `0` skipped, including `ExamMateMigrationTest` v1 -> v3). Live `mobile-mcp` walkthrough verified 5-track exam switcher, `Kosakata & Flashcards` (`Kamus (219)` + `Flashcards (219)` reveal/SM-2 rate buttons), `Materi`, and `Progres` with `0` crash logs in `adb logcat`.
