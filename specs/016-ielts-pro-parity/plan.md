# Implementation Plan 016 — Clean-Room IELTS Practice Pro Parity

1. Document REA/JADX/SQLite/UI Automator findings & parity matrix (`docs/re-ielts-pro/`).
2. Expand Python pipeline (`tools/curriculum_ielts_grammar_tenses.py`, `tools/packs_ielts_gt.py`, `tools/build_vocab_bank.py`, `tools/build_sample_bank.py`, `tools/test_sprint016_pipeline.py`) to generate `82` modules, `19` READY packs (`2,130` Qs), `260` vocab entries, and `54` sample bank entries.
3. Upgrade `core/model` (`VocabCategory.SLANG`, `SampleCategory`, `SampleBankEntry`, `IeltsBandCalculator`) and Room v4 (`MIGRATION_3_4` adding `vocab_reviews.isFavorite`, FTS4 indexing for `SAMPLE-*`).
4. Implement clean editorial Jetpack Compose UI (`SampleBankScreen`, section filter in `PracticeScreen`, `Tersimpan` stars in `VocabFlashcardScreen`, quick search in `LearnScreens`, `"Kalkulator Skor Band & ITP"` in `ProgressScreen`).
5. Verify with JUnit 5/4 unit tests, Roborazzi visual inspection, Lint, Debug & Release APKs (`aapt2` zero `INTERNET`), `:app:connectedDebugAndroidTest` (v1->v4 Room migration), live `mobile-mcp` walkthrough on `SM-G988B`, and local commit on `main`.
