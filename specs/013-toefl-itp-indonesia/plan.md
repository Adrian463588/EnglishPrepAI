# Plan 013 — TOEFL ITP Indonesia

1. **Gate 0 (Specs)**: Update `PRD.md` and author modular contracts in `specs/toefl-itp-scoring.md`, `specs/knowledge-base-schema.md`, `specs/ux-flow-and-motion.md`, and `specs/013-toefl-itp-indonesia/*`.
2. **Checkpoint 2 (Python Pipeline)**: Add `scripts/toefl_itp_pipeline/` (`schemas.py`, `crawl_sources.py`, `extract_pdf_bank.py`, `build_seed_bundle.py`, `test_pipeline.py`) and export verified assets to `app/src/main/assets/toefl_itp/`.
3. **Checkpoint 3 (`:core:scoring` & Persistence)**: Add `:core:scoring` Gradle JVM module with `ItpScoringEngine` + exhaustive JUnit 5 tests; extend `UserPreferencesRepository` with `itpTargetScore` / `itpTargetPreset`; store full 140-item estimated ITP scores atomically on `ExamViewModel.submitExam()`.
4. **Checkpoint 4 (Compose UI & Micro-Interactions)**: Add Goal Hub + Target Sheet (`feature:home`), `InteractiveErrorSentence` (`core:designsystem` + `feature:exam`), `0.85x/1.0x/1.15x/1.25x` audio speeds (`AppComponents`), ITP Score Report + `Ditandai` filter (`feature:review`), and Compose UI / Roborazzi tests.
5. **Checkpoint 5 (End-to-End & Release Gate)**: Run Python, JUnit 5, Robolectric, Roborazzi, Lint, R8 `assembleRelease`, `aapt2`, `devsecops_scan.py`, and `SM-G988B` connected tests + live `mobile-mcp`; record exact results in `specs/013-toefl-itp-indonesia/acceptance.md`.
