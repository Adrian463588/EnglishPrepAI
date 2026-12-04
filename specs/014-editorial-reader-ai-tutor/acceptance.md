# Acceptance Evidence — Sprint 014 (`specs/014-editorial-reader-ai-tutor`)

**Status:** Verified for Sprint 014 scope (`Academic Editorial Overhaul, Textbook Reader & Intent-Aware AI Tutor`) on `2026-12-04`. Multi-sprint external expansions remain tracked as `BLOCKED_EXTERNAL`.

## 1. Automated Verification Results
- `python tools/devsecops_scan.py`: passed (`888` tracked files, `0` secret/signing hygiene issues, R8/manifest hardened, 15 READY packs & Material Bank intact).
- `python -m unittest scripts.test_ingest_datasets scripts.toefl_itp_pipeline.test_pipeline`: `7` tests ran, `0` failures, `OK`.
- `.\gradlew.bat :core:scoring:test :core:model:test :app:testDebugUnitTest :app:verifyRoborazziDebug :app:lintDebug :app:assembleDebug :app:assembleRelease --console=plain`: `BUILD SUCCESSFUL` (`652` tasks).
  - `:core:scoring:test`: `19` tests, `0` failures, `0` errors, `0` skipped.
  - `:core:model:test`: `2` tests, `0` failures, `0` errors, `0` skipped.
  - `:app:testDebugUnitTest`: `73` tests, `0` failures, `0` errors, `0` skipped (includes `RagPromptSanitizerTest`, `UiAndAccessibilityTest`, and 14 `ExamMateScreenshotTest` cases).
  - `:app:verifyRoborazziDebug`: `14/14` screenshot baselines matched with `0` diffs (visually inspected `home_dark_compact.png`, `home_light_compact.png`, `chat_greeting_dark.png`, `module_reader_dark.png`, `module_reader_light.png`, and `profile_grouped_dark.png`).
  - `:app:lintDebug`: `0` errors, `82` warnings.
- `aapt2 dump badging`:
  - `app/build/outputs/apk/debug/app-debug.apk`: `210,667,573` bytes, `versionCode='5'`, `versionName='1.3.0'`, zero `INTERNET` permission.
  - `app/build/outputs/apk/release/app-release-unsigned.apk`: `190,017,258` bytes, `versionCode='5'`, `versionName='1.3.0'`, zero `INTERNET` permission.
- CRLF/Checksum Protection: `.gitattributes` enforces `app/src/main/assets/**/*.json text eol=lf`; Python SHA-256 verification passed for `QUALITY-IBT_2026-99922-1`, `QUALITY-IELTS_ACADEMIC-99930-1`, and `QUALITY-ITP_L1-99905-1`.

## 2. Physical Device QA (`SM-G988B`, `RRCN3008VYE`, Android 13, `arm64-v8a`)
- `.\gradlew.bat :app:connectedDebugAndroidTest --console=plain`: `5/5` passed (`0` skipped, `0` failed).
- `:app:installDebug` + `mobile-mcp` walkthrough verified:
  - `ChatScreen`: `"Mode Pencarian Materi Aktif"` banner + `"Kelola Model"` CTA; sending `"halo"` replied with warm `"Halo! Saat ini mode pencarian materi TOEFL ITP Level 1 aktif di perangkat..."` and `0` raw `[ITP-MOD-09]` dump; `>=48dp` Copy/Regenerate buttons (`126x126 px`).
  - `ModuleDetailScreen` (`Structure: Clauses, Inversion & Subject-Verb Agreement`): clean `"Structure"` TopBar without ellipsis, `"Aa"` button opening `"Pengaturan Tampilan Baca"` sheet (`16pt`/`18pt`/`20pt`, `Sans-Serif`/`Serif Editorial`), horizontal jump chips (`Tujuan`, `Konsep`, `Contoh`, `Kesalahan`, `Latihan`), left-accented objective surface, and numbered rule cards.
  - `ProfileScreen`: grouped `"AI Tutor & Model Lokal"` + `"Preferensi Belajar"` cards displaying real device hardware readout (`10.6 GB RAM • 5.3 GB ruang tersedia • Kompatibel dengan Gemma 4 E2B IT (±2,6 GB)`).
- `adb -s RRCN3008VYE logcat -d -b crash` & `AndroidRuntime:E FATAL:E`: `0` crashes.

## 3. Explicitly Unverified / `BLOCKED_EXTERNAL` Scope
- Real 2.6 GB `gemma-4-E2B-it.litertlm` SAF inference throughput (latency/tok-s) requires user-imported weights not stored in Git.
- Multi-sprint 260-chapter curriculum expansion, full IELTS General Training track, and 250-case human-evaluated AI rubric calibration dataset remain `BLOCKED_EXTERNAL`.
