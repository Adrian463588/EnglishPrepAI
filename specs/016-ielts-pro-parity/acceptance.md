# Acceptance Evidence — Sprint 016

Status: `VERIFIED` (verified `2026-12-04` across Python pipeline, JVM/Robolectric/Roborazzi, Lint, R8 Release APK, and live physical device `RRCN3008VYE` / `SM-G988B` Android 13).

- **Reverse Engineering Discovery (`com.ltpro.ieltspracticetest`, `ielts.pro.5.7`, versionCode `585`)**: Documented in `docs/re-ielts-pro/REVERSE_ENGINEERING_REPORT.md` & `docs/re-ielts-pro/FEATURE_PARITY_MATRIX.md` with zero proprietary assets/code copied into the repo.
- **Asset & Pipeline Verification**:
  - `python tools/generate_assets.py` -> `82` curriculum modules, `19` READY packs (`2,130` items), `458` IMA-ADPCM WAV files (`66.79 MB`), `260` vocab entries (`vocab_bank.json`), `54` sample bank entries (`sample_bank.json`).
  - `python tools/devsecops_scan.py` -> `1003` tracked files, `0` secrets/signing hygiene issues.
  - `python -m unittest scripts.test_ingest_datasets scripts.toefl_itp_pipeline.test_pipeline tools.test_sprint015_pipeline tools.test_sprint016_pipeline` -> `Ran 16 tests in 1.920s OK`.
- **JVM, Robolectric, Roborazzi & Lint Verification**:
  - `:core:scoring:test` -> `19/19` passed (`0` failures, `0` skipped).
  - `:core:model:test` -> `8/8` passed (`0` failures, `0` skipped; includes `IeltsBandCalculatorTest` official half-up `.25 -> .5` & `.75 -> +1.0` rounding).
  - `:app:testDebugUnitTest` -> `85/85` passed (`0` failures, `0` skipped).
  - `:app:verifyRoborazziDebug` -> passed (`sample_bank_light`, `sample_bank_dark`, `profile_grouped_dark` inspected & verified).
  - `:app:lintDebug` -> `0` errors (`83` warnings in `app/build/reports/lint-results-debug.xml`).
  - `:app:assembleDebug` (`221,573,342` bytes) & `:app:assembleRelease` (`200,533,182` bytes) -> built cleanly; `aapt2 dump permissions` confirmed `0` `android.permission.INTERNET` on both APKs.
- **Connected Device QA (`RRCN3008VYE` / `SM-G988B`, Android 13)**:
  - `:app:connectedDebugAndroidTest` -> `7/7` passed (`0` failures, `0` skipped, includes `ExamMateMigrationTest` v1->v4).
  - Live `mobile-mcp` walkthrough verified `Sampel Esai & Speaking` (`54` items, `Speaking Cue` `18` items, 2-row Cue Card countdown timer layout without clipping), `Kosakata & Flashcards` (`260` items, `Spoken & Slang` `41` items, favorite toggle -> `Tersimpan (1)`), `Latihan` (`IELTS Academic` single-section `Listening` filter chips), and `Progres` -> `Kalkulator Skor Band & ITP` modal (`IELTS Band` + `TOEFL ITP L1`).
  - `adb -s RRCN3008VYE logcat -d -b crash` & `AndroidRuntime:E FATAL:E *:S` -> `0` crashes.
