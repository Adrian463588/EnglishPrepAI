# Feature Specification 016 — IELTS Practice Pro Reverse Engineering & Functional Parity

## Goal
Achieve clean-room functional parity with all offline learning workflows discovered in `IELTS Practice Pro` (`com.ltpro.ieltspracticetest`, `ielts.pro.5.7`, versionCode `585`) while keeping clean Academic Editorial UI, zero `INTERNET` permission, zero copied proprietary text/media, and zero regressions across TOEFL ITP Level 1/2, TOEFL iBT 2026, IELTS Academic/General, and local AI tutoring.

## Requirements
- **RE-01**: Authorized static & runtime inspection of `com.ltpro.ieltspracticetest` on `RRCN3008VYE` documented in `docs/re-ielts-pro/REVERSE_ENGINEERING_REPORT.md` and `FEATURE_PARITY_MATRIX.md`.
- **CNT-01 (`70 -> 82` modules)**: Add `12` original IELTS Grammar & Tenses mastery modules (`IELTS-GRAM-01..06` and `IELTS-GT-GRAM-01..06`).
- **CNT-02 (`18 -> 19` READY packs, `2,130` Qs)**: Add full-blueprint `IELTS-G-02` (`85` questions, 6 bundled IMA-ADPCM WAV tracks).
- **CNT-03 (`219 -> 260` vocab entries)**: Add `SLANG` (`Spoken & Slang`) category (`41` original spoken expressions).
- **CNT-04 (`54` original samples)**: Add `sample_bank.json` (`WRITING_TASK_1_ACADEMIC`, `WRITING_TASK_1_GENERAL`, `WRITING_TASK_2`, `IELTS_IDEAS`, `SPEAKING_CUE_CARD`) indexed into `curriculum_fts`.
- **UI-01 (`SampleBankScreen`)**: Clean Material 3 sample essay, topic idea & Speaking Cue Card studio with category filter, search, examiner notes, `"Tanya Tutor"`, `TextToSpeech`, and `60s / 120s` countdown timer.
- **UI-02 (Section Practice & Favorites & Score Calculator)**: Section filter chips in `PracticeScreen`, `Tersimpan` star filter in `VocabFlashcardScreen`, quick module search in `LearnScreens`, and `"Kalkulator Skor Band & ITP"` modal sheet in `ProgressScreen` backed by deterministic `IeltsBandCalculator` and `ItpScoringEngine`.
- **DB-01 (Room v4 `MIGRATION_3_4`)**: Add `isFavorite: Boolean` to `VocabReviewEntity` cleanly without losing prior user/session data.
