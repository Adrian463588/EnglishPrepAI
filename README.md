# English Prep AI

<p align="left">
  <img src="docs/screenshots/app-icon-512.png" alt="English Prep AI App Icon" width="88" />
</p>

[![Version](https://img.shields.io/badge/version-v1.3.0-245C73)](https://github.com/Adrian463588/EnglishPrepAI/releases/latest)
[![Android DevSecOps Gate](https://github.com/Adrian463588/EnglishPrepAI/actions/workflows/android-devsecops.yml/badge.svg)](https://github.com/Adrian463588/EnglishPrepAI/actions/workflows/android-devsecops.yml)
[![Offline-First](https://img.shields.io/badge/Offline--First-Zero%20INTERNET%20Permission-286447)](#architecture-diagrams)
[![Android](https://img.shields.io/badge/Android-8.0%2B%20(API%2026%20--%2035)-3DDC84)](#tech-stack--frameworks)

## Download & Installation

- **Latest Release APK (Signed R8 Release Build):** [Download `app-release.apk`](https://github.com/Adrian463588/EnglishPrepAI/releases/latest/download/app-release.apk)
- **Releases Page:** [All GitHub Releases](https://github.com/Adrian463588/EnglishPrepAI/releases)

> Note on CI Publication: Every tagged release (`v*`) builds, signs with v2/v3 APK Signature Scheme, and publishes `app-release.apk` (minified via R8 + shrunk resources, no debug APK distribution). Configure `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, and `KEY_PASSWORD` in GitHub Repository Secrets before cutting a release tag on CI.

### 3-Step Android Installation
1. Tap the [direct `app-release.apk` download link](https://github.com/Adrian463588/EnglishPrepAI/releases/latest/download/app-release.apk) on your Android 8.0+ phone.
2. Open the downloaded `.apk` file; if prompted by Android, enable **Install from unknown sources** for your browser or file manager.
3. Confirm **Install** and launch **English Prep AI** offline with zero account setup required.

---

## Overview

**English Prep AI** is an offline-first native Android study and simulation platform for Indonesian learners preparing for **TOEFL ITP Level 1**, **TOEFL ITP Level 2**, **TOEFL iBT (2026 format)**, **IELTS Academic**, and **IELTS General Training**. It combines `82` structured bilingual mastery lessons, `19` full-blueprint practice tests (`2,130` original items + `12` attributed QuALITY CC BY 4.0 reading items) with `458` bundled MS IMA-ADPCM listening audio tracks (`66.79 MB`), a `260`-entry offline vocabulary dictionary and SM-2 flashcard deck (`ACADEMIC`, `IDIOM`, `PHRASAL_VERB`, `IRREGULAR_VERB`, `SLANG` with saved favorites and Android `TextToSpeech`), a `54`-entry Writing Task 1/2, Topic Ideas, and Speaking Cue Card sample bank with a built-in `60s`/`120s` practice timer, section-filtered drills, mistake-notebook retry sessions (`Buku Kesalahan`), deterministic integer and IELTS Band scoring (`IeltsBandCalculator` + Indonesian scholarship targets `400`, `475`, `500`, `530`, or custom `310-677`), and optional local AI tutoring via Storage Access Framework (SAF). Official ETS/IELTS scores remain exclusive to authorized test centers; in-app scaled totals (`ESTIMATE_V1`) and Band estimates are clearly labeled as unofficial practice estimates.

---

## Tech Stack & Frameworks

- **Languages:** Kotlin `2.3.0`, Java 17 toolchain, Python `3.12+` (offline data & audio pipeline)
- **UI & Navigation:** Jetpack Compose (`BOM 2025.02.00`), Material Design 3, Type-Safe Navigation Compose, `WindowSizeClass` adaptive panes, `kotlinx.collections.immutable`
- **Architecture & DI:** Multi-module Clean MVVM + UDF (`:app`, `:feature:{home,exam,review}`, `:core:{model,scoring,database,data,media,designsystem}`), Hilt, Coroutines & `StateFlow`
- **Persistence & Media:** Room SQLite (`v4`, non-destructive `MIGRATION_1_2`, `MIGRATION_2_3` & `MIGRATION_3_4`, `vocab_reviews` w/ `isFavorite`, `@Upsert`, FTS4), DataStore Preferences, WorkManager, Media3 ExoPlayer (`1.5.1`, IMA-ADPCM WAV), Android `TextToSpeech`
- **Offline AI & Security:** LiteRT-LM Gemma 4 (`0.13.1`), ONNX Runtime Mobile Whisper (`1.22.0`), SAF validation (`SafSecurityValidator`), R8 Full Mode (`isMinifyEnabled = true`, `isShrinkResources = true`), `AndroidKeyStore` AES-GCM, ECDSA detached signature verification
- **Verification & Data Pipeline:** JUnit 5 (`:core:scoring`, `:core:model`), JUnit 4 + Robolectric + Compose UI Test + Roborazzi (`1.81.0`), 200-case deterministic AI evaluation (`TutorEvaluationSuiteTest`), Connected Android tests (`SM-G988B`), `pydantic`, `pymupdf`, `httpx`, `devsecops_scan.py`

---

## Application Menus & Screenshots

| Goal & Readiness Hub (`Beranda` Light) | Goal & Readiness Hub (`Beranda` Dark) | Interactive Textbook Reader (`Materi`) | Intent-Aware Local AI Tutor (`Tutor Belajar`) |
| :---: | :---: | :---: | :---: |
| ![Home Light](app/src/test/snapshots/home_light_compact.png) | ![Home Dark](app/src/test/snapshots/home_dark_compact.png) | ![Module Reader](app/src/test/snapshots/module_reader_light.png) | ![Chat Tutor](app/src/test/snapshots/chat_greeting_dark.png) |
| Academic Teal surfaces, single focal CTA, LPDP target readiness ring (`543` vs `500`), CEFR indicator, and `Ubah target` sheet. | High-contrast dark editorial surfaces with `83D5BC` teal accents and scannable hierarchy. | Untrimmed `Structure` header, `Aa` Sans/Serif font controls, jump chips, left-accented objectives, and numbered rules. | Conversational greeting handling, `Mode Pencarian Materi Aktif` banner, human module citations, and 48dp actions. |

| Written Expression (`[A]-[D]` Inline) | Unofficial ITP Score Report (`Hasil`) | Grouped Preferences & Diagnostics (`Profil`) | Listening Audio Runner (`Ujian`) |
| :---: | :---: | :---: | :---: |
| ![Written Expression](app/src/test/snapshots/exam_written_expression_light.png) | ![Score Report](app/src/test/snapshots/results_itp_score_report_light.png) | ![Grouped Profile](app/src/test/snapshots/profile_grouped_dark.png) | ![Listening](app/src/test/snapshots/exam_listening_dark.png) |
| Tappable underlined inline error spans `[A]-[D]` synced with `>=48dp` option rows and haptic feedback. | Estimated scaled score (`310-677`), CEFR badge, Indonesian target delta, section breakdown, and `Ditandai` filter. | 4 bordered sections (`AI Tutor & Model Lokal`, `Preferensi Belajar`, `Konten & Cadangan Offline`, `Zona Berbahaya`) with real device RAM readout. | Media3 ExoPlayer with speed control (`0.85x-1.25x`) in practice and replay enforcement in strict simulation. |

---

## Architecture Diagrams

### Entity Relationship Diagram (Room SQLite v4)

```mermaid
erDiagram
    exam_profiles ||--o{ course_modules : "owns"
    exam_profiles ||--o{ content_packs : "owns"
    content_packs ||--o{ passages : "contains"
    content_packs ||--o{ media_assets : "contains"
    content_packs ||--o{ questions : "contains"
    questions ||--o{ question_options : "has_options"
    exam_sessions ||--o{ strict_audio_plays : "tracks_replay"
    exam_sessions ||--o{ user_answers : "records"
    exam_sessions ||--o{ evaluations : "scores"
    exam_sessions ||--o{ speech_recordings : "stores"
    vocab_reviews {
        string entryId PK
        int intervalDays
        float easeFactor
        int repetitions
        int isFavorite
    }
    chat_threads ||--o{ chat_messages : "contains"
```

### User Flow Diagram

```mermaid
flowchart TD
    Home["Beranda: 5-Track Selector & LPDP Readiness Hub"] --> TargetSheet["Target Sheet: 400 / 475 / 500 / 530 / Custom"]
    Home --> Learn["Materi: 82 Modules & Bacaan Referensi"]
    Home --> Samples["Sampel Esai & Speaking: 54 Entries + 60s/120s Timer"]
    Home --> Vocab["Kosakata & Flashcards: 260 Entries + Favorites + SM-2 + TTS"]
    Home --> Practice["Latihan: 19 READY Packs (2,130 Items) & Section Filter"]
    Home --> Chat["Tutor Belajar: Offline Retrieval / Gemma 4"]
    Learn --> Vocab
    Learn --> Samples
    Learn --> Practice
    Practice --> Exam["Exam Engine: Listening / Written Expression / Reading / Writing / Speaking"]
    Exam --> Navigator["Question Navigator & Flagging"]
    Exam --> Submit["Atomic Submission & :core:scoring / IeltsBandCalculator"]
    Submit --> Results["Hasil: Unofficial Score Report, CEFR, Target Delta & Review"]
    Results --> Retry["Ulangi Soal Salah / Materi Link"]
    Results --> Progress["Progres Analytics, History, Band Calculator & Buku Kesalahan"]
    Home --> Profile["Profil: Preferences, Reminders & ModelManager"]
```

---

## Step-by-Step Usage Guide

### A. Learner Workflow (100% Offline)
1. Launch **English Prep AI**, choose an edition (`TOEFL ITP Level 1`, `TOEFL ITP Level 2`, `TOEFL iBT (2026)`, `IELTS Academic`, or `IELTS General Training`), and for TOEFL ITP tap **Ubah target** to set `LPDP Afirmasi (400)`, `BUMN / CPNS (475)`, `LPDP Magister DN (500)`, `LPDP Doktor DN (530)`, or a custom target (`310-677`).
2. Study bilingual grammar, listening, reading, writing, and speaking modules under **Materi** (with keyword search), browse indexed **Bacaan Referensi**, open **Sampel Esai & Speaking** (`54` Task 1/2 essays, topic ideas, and Cue Cards with a `60s`/`120s` prep-speak timer), or open **Kosakata & Flashcards** (`260` terms across academic words, idioms, phrasal verbs, irregular verbs, and spoken slang with saved favorites).
3. Open **Latihan** to filter by full package or individual skill (`Listening`, `Reading`, `Structure`, `Writing`, `Speaking`) and start in **Mulai latihan** (instant feedback, transcript toggle, `0.85x-1.25x` audio speeds) or **Mulai simulasi** (section timers, strict listening replay limit, automatic state recovery).
4. Review section scaled estimates, CEFR level, target gap, and filterable question explanations (`Semua`, `Salah`, `Dilewati`, `Ditandai`, `Benar`) under **Hasil**, simulate conversions in **Progres -> Kalkulator Skor Band & ITP**, or retry missed questions directly from **Buku Kesalahan**.
5. Optional: Open **Profil** to import compatible `.litertlm` or Whisper `.onnx` models from device storage via Android SAF, or export/restore local progress JSON.

### B. Developer Build, Test & Signed Release
Requires **JDK 17**, Android SDK (Compile/Target SDK 35, Min SDK 26), and Python `3.12+`:

```bash
# 1. Verify repository hygiene and Python pipeline
python tools/devsecops_scan.py
python -m unittest scripts.test_ingest_datasets scripts.toefl_itp_pipeline.test_pipeline tools.test_sprint015_pipeline tools.test_sprint016_pipeline

# 2. Run pure scoring, scheduling, and Robolectric Compose unit tests
./gradlew :core:scoring:test :core:model:test :app:testDebugUnitTest :app:verifyRoborazziDebug --console=plain

# 3. Run Android Lint & build R8-minified APK
./gradlew :app:lintDebug :app:assembleRelease --console=plain
```

Provide signing credentials exclusively through CI secrets (`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) or local untracked `keystore.properties` (never committed):

```bash
export KEYSTORE_FILE="/path/to/release-keystore.jks"
export KEYSTORE_PASSWORD="<release-keystore-password>"
export KEY_ALIAS="<release-key-alias>"
export KEY_PASSWORD="<release-key-password>"
./gradlew :app:assembleRelease --console=plain
```

---

## Developers & Maintainers

| Name | Role | GitHub Profile |
|---|---|---|
| **Adrian Syah Abidin** | Creator, Lead Android Architect & DevOps Maintainer | [github.com/Adrian463588](https://github.com/Adrian463588) |

**Dibuat oleh Adrian Syah Abidin**
