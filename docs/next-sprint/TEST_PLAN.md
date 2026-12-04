# Sprint 015 Test & Verification Plan

1. **Python Pipeline & DevSecOps Gate:** `tools/devsecops_scan.py`, `unittest` across `scripts.test_ingest_datasets`, `scripts.toefl_itp_pipeline.test_pipeline`, and `tools.test_sprint015_pipeline`.
2. **Core JVM Modules:** `:core:scoring:test` (JUnit 5 ITP L1/L2 integer scoring) and `:core:model:test` (JUnit 5 `SpacedRepetitionSchedulerTest` SM-2 + model tests).
3. **Android Unit, DB & Accessibility Suite (`:app:testDebugUnitTest`):**
   - `AssetSeederAndFtsTest` (5 ExamIds, 70 modules, 18 READY packs = 2,045 Qs + 12 QuALITY Qs, vocab FTS hits).
   - `TutorEvaluationSuiteTest` (**200 deterministic reviewed cases** checking intent, prompt injection neutralization, sentence-boundary truncation, EN/ID prompts, citation validity, strict-mode lock, offline fallback).
   - `UiAndAccessibilityTest` (`>=48dp` touch targets, `VocabFlashcardScreen`, `ProgressScreen` `Buku Kesalahan`, 5-exam switcher, light/dark, banned jargon `== 0`).
   - `ExamMateScreenshotTest` + `:app:verifyRoborazziDebug` (16 visual baselines including `vocab_flashcard_dark` & `vocab_flashcard_light`).
4. **Device & Release Gates:** `:app:lintDebug` (`0` errors), `:app:assembleRelease` R8 (`aapt2` `0` `INTERNET`), `:app:connectedDebugAndroidTest` (`MIGRATION_1_2` & `MIGRATION_2_3` + UI journey), live `mobile-mcp` walkthrough on `RRCN3008VYE` (`SM-G988B`) with `0` crashes in `logcat`.
