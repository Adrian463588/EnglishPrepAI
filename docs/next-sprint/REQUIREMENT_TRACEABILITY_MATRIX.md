# Requirement Traceability Matrix — Sprint 015

| Req ID | Requirement | Verification Target | Status |
|---|---|---|---|
| MAT-01..04 | 100% file inventory (`material_bank/TOEFLITP/`) & validation reports | `tools/ingest_toeflitp_bank.py`, `docs/content/*`, `test_sprint015_pipeline.py` | VERIFIED |
| EXM-01..04 | ITP L1/L2, iBT 2026, IELTS Academic & General profiles/schedules/packs | `ExamId`, `ExamSchedule`, `ExamScoreEstimator`, `AssetSeederAndFtsTest` | VERIFIED |
| LRN-01..03 | 70 Interactive modules + `vocab_bank.json` SM-2 Flashcards + `Buku Kesalahan` | `SpacedRepetitionSchedulerTest`, `VocabFlashcardScreen`, `ProgressScreen`, `UiAndAccessibilityTest` | VERIFIED |
| AI-01..03 | Intent-aware Tutor + 200-case deterministic evaluation suite | `GroundedTutorPromptBuilder`, `TutorEvaluationSuiteTest` (`200` cases) | VERIFIED |
| UI-01..02 | Clean Academic Editorial UI in Light/Dark + Roborazzi screenshots | `ExamMateScreenshotTest`, `:app:verifyRoborazziDebug` (`vocab_flashcard_{light,dark}`) | VERIFIED |
| REL-01 | Debug/R8 Release builds (`0` `INTERNET`) + connected `SM-G988B` QA | `aapt2`, `:app:connectedDebugAndroidTest` (`6/6`), `mobile-mcp` | VERIFIED |
