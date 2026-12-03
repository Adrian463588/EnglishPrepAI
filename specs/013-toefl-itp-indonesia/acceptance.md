# Acceptance Evidence — Sprint 013 TOEFL ITP Indonesia

## Verified Automated & On-Device Evidence Matrix (`2026-12-04`)

| ID | Verification Check | Actual Result | Command / Environment | Evidence Path | Status |
|---|---|---|---|---|---|
| `ITP-01` | Gate 0 specs & scoring contracts | Updated `PRD.md` & created 4 spec contracts | Manual & spec audit | `PRD.md`, `specs/toefl-itp-scoring.md`, `specs/knowledge-base-schema.md`, `specs/ux-flow-and-motion.md` | `PASS` |
| `ITP-02` | Python pipeline & seed bundle | 5 forms (`700` items), `175` verified audio files, `10` mastery topics (`30` drills), `10` OER digests, `0` duplicates, `7/7` tests pass | `python -m unittest scripts.test_ingest_datasets scripts.toefl_itp_pipeline.test_pipeline` | `scripts/toefl_itp_pipeline/`, `scripts/toefl_itp_pipeline/sources_manifest.json`, `app/src/main/assets/toefl_itp/` | `PASS` |
| `ITP-03` | Pure Kotlin `:core:scoring` & persistence | `19/19` JUnit 5 tests (`0` fail/skip), covering golden vectors, `106,641` L1 + `33,046` L2 combinations, CEFR cutoffs & invalid table rejection | `.\gradlew.bat :core:scoring:test :core:model:test --console=plain` | `core/scoring/src/test/kotlin/com/englishprep/ai/scoring/ItpScoringEngineTest.kt` | `PASS` |
| `ITP-04` | Compose UI, anti-jargon & Roborazzi baselines | `62/62` JVM + Robolectric UI/a11y tests (`0` fail/skip); `10/10` Roborazzi snapshots verified (`0` diffs) | `.\gradlew.bat :app:testDebugUnitTest :app:verifyRoborazziDebug --console=plain` | `app/src/test/java/com/englishprep/ai/ui/`, `app/src/test/snapshots/` | `PASS` |
| `ITP-05A` | Connected device journey & live UI QA | `5/5` instrumentation tests pass + live Goal Hub target switch (`LPDP Magister 500` -> `LPDP Doktor 530`) + `0` crashes in `logcat` | `.\gradlew.bat :app:connectedDebugAndroidTest` + `mobile-mcp` on `RRCN3008VYE` (`SM-G988B`, Android 13) | `app/src/androidTest/java/com/englishprep/ai/ExamMateJourneyTest.kt` | `PASS` |
| `ITP-05B` | Lint, Debug/R8 Release APK & DevSecOps | `lintDebug`: `0` errors (`81` warnings); `devsecops_scan.py`: `865` tracked files, `0` alerts; `aapt2`: `0` `INTERNET`, `0` `application-debuggable` on Release | `.\gradlew.bat :app:lintDebug :app:assembleDebug :app:assembleRelease` + `python tools/devsecops_scan.py` + `aapt2` | `app/build/outputs/apk/debug/app-debug.apk` (`210,882,905` B, sha256 `87bd52de20a9f304730e38789ed331a5e737737bc601cf28da5fd97324a23d03`), `app/build/outputs/apk/release/app-release-unsigned.apk` (`190,000,861` B, sha256 `538462df9b297a72dadd020289fef715d6691b96917fde55eef7909c527f6fb9`, `mapping.txt` `64,118,826` B) | `PASS` |

## Scoring Method & Limitations
- Current full 140-item ITP submissions use `ESTIMATE_V1` (internal uncalibrated baseline with ETS integer thirds aggregation `floor((10*(L+S+R)+1)/3)`) and label every score explicitly as an unofficial practice estimate (`officialEquivalent = false`).
- Partial or mini sessions and TOEFL iBT 2026 / IELTS Academic flows never extrapolate into a `310–677` score.

## Open External & Content Release Gates (`BLOCKED_EXTERNAL`)
- Expanding bundled `5` Level 1 forms (`700` items) and `10` ITP modules (`30` drills) to `10` disjoint forms (`1,400` items) and `1,600` distinct mastery items.
- Adding `3` separate `95`-item Level 2 forms (`200–500` scale; contract already implemented in `:core:scoring`).
- Supplying licensed ETS conversion tables (`AUTHORIZED_FORM_TABLE`) and independent human educator psychometric review.
- Standalone physical Switch Access hardware audit session.
