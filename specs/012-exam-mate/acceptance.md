# Acceptance evidence

## Build and host tests

| Check | Result | Evidence |
|---|---|---|
| Debug assembly | Pass | `app/build/outputs/apk/debug/app-debug.apk`, 210,549,174 bytes, SHA-256 `fd4d4ccbd59330d4a47bbeecb3be3051454d8ef1854845842558d7c7191372cf` (`0` `INTERNET` via `aapt2`). |
| R8 Release assembly | Pass | `app/build/outputs/apk/release/app-release-unsigned.apk`, 189,964,662 bytes (`mapping.txt` 63,230,635 bytes), SHA-256 `e5710884d4300fc49f977405395d8d7c20abb41bad4b141870a7236732262846` (`0` `INTERNET`, `0` `application-debuggable` via `aapt2`). |
| JUnit 5 timing | 2 passed | `:core:model:test` (`tests=2 failures=0 errors=0 skipped=0`) covers fixed section membership and clock restoration. |
| App JVM suite | 57 passed | `:app:testDebugUnitTest` (`tests=57 failures=0 errors=0 skipped=0`) including Compose UI/a11y, jargon-scrub, and Roborazzi screenshot suites. |
| Roborazzi visual gate | 8 baselines pass | `:app:verifyRoborazziDebug` verified all 8 baselines under `app/src/test/snapshots/` (Light/Dark compact, tablet expanded, 200% font scale, Listening, Review). |
| Connected Android suite | 5 passed | `:app:connectedDebugAndroidTest` on `SM-G988B` Android 13 (`RRCN3008VYE`): 4 `ExamMateJourneyTest` cases (including `accessibilityAndPassageErgonomicsOnDevice` `>=48.dp` & sheets) + 1 `ExamMateMigrationTest` (`tests=5 failures=0 errors=0 skipped=0`). |
| Android Lint | 0 errors, 81 warnings | `:app:lintDebug` report (`app/build/reports/lint-results-debug.xml`). |
| Repository hygiene | Pass | `python tools/devsecops_scan.py` (843 tracked files, 0 alerts). |

The offline Python gate (`python -m unittest scripts.test_ingest_datasets`: 3 tests) and earlier device walkthrough artifacts remain under `captures/exam-mate`.

## Content

Three Python tests passed. All three supplemental pack files and the supplemental index reproduced byte for byte from the pinned JSONL. The offline seed test loaded 1,725 original form items and 12 licensed supplemental items across the three active editions. The 15 forms are structurally complete for local practice. The draft starter, educator review target, and official scale validation remain separate release gates.

## Design

FigCraft headless MCP v0.19.0 generated [editable source](../../design/ExamMate.figcraft) and rendered [compact Reading](../../design/exports/exam-mate-compact.png), [expanded Reading](../../design/exports/exam-mate-expanded.png), and [dark review](../../design/exports/exam-mate-review-dark.png). Visual inspection covered text layout, hierarchy, action placement and selected-choice contrast. Across both modes, all 14 measured text/background pairs exceeded 4.5:1. Automated Roborazzi baselines (`app/src/test/snapshots/`) and connected `SM-G988B` checks verify `320dp @ 2.0f`, tablet expanded `840dp+`, Light/Dark theme surfaces, and `>=48.dp` interactive targets; independent physical Switch Access testing remains separate.

## Samsung device walkthrough

The manual walkthrough used Android 13 on SM-G988B with application ID `com.englishprep.ai.qa`. After a process force-stop, the Reading session resumed on question 2 of 4. The strict Listening player showed its 11-second bundled clip starting, and a second force-stop preserved the consumed play. Advancing from question 50 switched to Structure at question 51 with 25 minutes and a 40-question navigator. The device evidence is under `captures/exam-mate`.
