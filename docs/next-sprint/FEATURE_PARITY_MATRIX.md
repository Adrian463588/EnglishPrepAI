# Feature Parity Matrix — Sprint 015

Statuses restricted to `NOT_STARTED`, `IN_PROGRESS`, `IMPLEMENTED`, `VERIFIED`, `BLOCKED`.

| ID | Benchmark Capability | English Prep AI Target | Status |
|---|---|---|---|
| CMP-01..04 | IELTS Listening, Reading, Writing, Speaking | Full offline workflows + IMA-ADPCM audio + rubric hints | VERIFIED |
| CMP-05 | Academic & General Training split | Separate `IELTS_ACADEMIC` & `IELTS_GENERAL` exam profiles | VERIFIED |
| CMP-06 | Comprehensive Grammar lessons | `ITP-MOD-11..36` covering all 19 Patterns & Ch. 1-15 | VERIFIED |
| CMP-07..10 | Question bank, model explanations, transcripts, mock timer | 18 READY packs (`2,045` Qs) + strict/practice simulation | VERIFIED |
| CMP-11..16 | Dictionary, Idioms, Phrasal & Irregular Verbs, TTS, ID translation | `vocab_bank.json` (`219` entries) + `VocabFlashcardScreen` + Android `TextToSpeech` | VERIFIED |
| CMP-17..19 | Offline-first, daily reminders, speaking recorder | Zero `INTERNET`, `StudyReminderWorker`, `WavAudioRecorder` | VERIFIED |
| CMP-20..21 | Writing/speaking rubric feedback | Deterministic rubric analyzer + Gemma 4 SAF option | VERIFIED |
| CMP-24..28 | Analytics, SM-2 Flashcards, FTS search, Light/Dark, Bookmarks | `ProgressScreen`, Room v3 `vocab_reviews`, FTS4, Academic Teal | VERIFIED |
| EXT-01..05 | TOEFL ITP L1/L2, iBT 2026, Grounded Tutor, `TOEFLITP` ingestion, Mistake Notebook | 5 ExamIds + `docs/content/*` + `Buku Kesalahan` (`Ulangi Soal Salah`) | VERIFIED |
