# Feature Parity Matrix: `IELTS Practice Pro` (`v5.7`) vs `English Prep AI`

Allowed statuses: `VERIFIED`, `IMPLEMENTED`, `IN_PROGRESS`, `NOT_STARTED`, `BLOCKED`, `EXCLUDED_OFFLINE_POLICY`.

| Area | Reference Capability (`com.ltpro.ieltspracticetest`) | English Prep AI Clean-Room Target | Status |
|---|---|---|---|
| Exam Coverage | IELTS Academic & General Training Listening/Reading | `IELTS_ACADEMIC` (`5` READY packs) & `IELTS_GENERAL` (`2` READY packs: `IELTS-G-01..02`) + TOEFL ITP L1/L2 + iBT 2026 | VERIFIED |
| Grammar & Tenses | `Grammar/` (`107` HTML) & `Tenses/` (`18` HTML) | `82` interactive modules including `IELTS-GRAM-01..06` (Tenses, Conditionals, Passive, Clauses) & `IELTS-GT-GRAM-01..06` (Modals, Articles, Reported Speech, Mistakes) with drills | VERIFIED |
| Writing Sample Bank | Writing Task 1 Academic/GT, Task 2 Essays, 200 Sample Task 2, Cambridge Writing, IELTS Ideas | Original `sample_bank.json` (`36` Writing/Ideas entries: `8` Task 1 Acad, `8` Task 1 GT Letters, `12` Task 2 Essays, `8` Topic Idea sets) + `SampleBankScreen` + Tutor integration | VERIFIED |
| Speaking Studio | IELTS Speaking Part 1/2 Cue Cards/Part 3 + AudioRecorder + Samples | `18` original Speaking Cue Cards (`60s` prep / `120s` speak countdown timer + TTS + Part 1/2/3 notes) + offline Whisper ONNX/WAV practice in Exams | VERIFIED |
| Lexicon & Flashcards | `ielts_word`, `idioms`, `phrasalverb`, `irregular_verb`, `Slangs` + `favorite` star + search | `vocab_bank.json` (`260` entries across `ACADEMIC`, `IDIOM`, `PHRASAL_VERB`, `IRREGULAR_VERB`, `SLANG`) + Room v4 `vocab_reviews.isFavorite` (`Tersimpan`) + SM-2 Flashcards + TTS | VERIFIED |
| Listening Audio Practice | Multi-section Listening tests + transcripts + audio player | `Media3` ExoPlayer (`0.85x-1.25x` in Practice, transcript toggle, strict replay limit) + `458` bundled IMA-ADPCM WAV tracks | VERIFIED |
| Section-Based Practice | Direct skill/section drills (`Listening Practice`, `Reading Practices`, `IELTS Exercises`) | `PracticeScreen` section filter (`Paket Penuh`, `Listening`, `Reading`, `Writing`, `Speaking`, `Structure`) spawning single-section practice sessions | VERIFIED |
| Band & Score Estimation | Raw score table & exam history (`result` table) | `IeltsBandCalculator` (`.25 -> .5`, `.75 -> +1.0` official half-up rounding + 40-item Academic/General/Listening tables) + `Kalkulator Skor Band & ITP` modal in `ProgressScreen` | VERIFIED |
| Bookmarks, History & Mistakes | Favorites + result log + search | Module bookmarks, `Search` in `Materi`/`Kosakata`/`Sampel`, `ProgressScreen` analytics + `Buku Kesalahan` (`Ulangi Soal Salah`), JSON backup/restore | VERIFIED |
| TOEFL ITP Bank (`material_bank/TOEFLITP/`) | N/A (IELTS-only in reference) | All `14` reference files inventoried in `docs/content/*`, `36` `ITP_L1` + `6` `ITP_L2` modules, `6` `ITP-L1` + `1` `ITP-L2` READY packs, local private SAF builder (`Rule 8`) | VERIFIED |
| Offline-First & Privacy | Requires `INTERNET`, `AD_ID`, Firebase messaging, AdBlock WebView, YouTube (`ChannelVideoActivity`), `Our Website`, `Telegram`, `Online Dictionary` | Strictly offline (`0` `INTERNET` permission, `allowBackup=false`, R8 full mode, on-device Gemma 4 / Whisper SAF option) | EXCLUDED_OFFLINE_POLICY |
