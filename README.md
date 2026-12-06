<p align="center">
  <img src="docs/screenshots/repo-banner.png" alt="English Prep AI Repository Banner" width="100%" />
</p>

<h1 align="center">English Prep AI</h1>

<p align="center">
  An <strong>offline-first native Android study &amp; exam simulation app</strong> for <strong>TOEFL ITP Level 1 &amp; 2</strong>, <strong>TOEFL iBT (2026)</strong>, <strong>IELTS Academic</strong>, and <strong>IELTS General Training</strong>.
</p>

<p align="center">
  <a href="https://github.com/Adrian463588/EnglishPrepAI/releases/latest"><img src="https://img.shields.io/badge/version-v1.5.0-146C5B?style=flat-square" alt="Version v1.5.0" /></a>
  <a href="https://github.com/Adrian463588/EnglishPrepAI/actions/workflows/android-devsecops.yml"><img src="https://github.com/Adrian463588/EnglishPrepAI/actions/workflows/android-devsecops.yml/badge.svg" alt="Android DevSecOps Gate" /></a>
  <a href="#offline-first--privacy-by-design"><img src="https://img.shields.io/badge/Offline--First-Zero%20INTERNET%20Permission-286447?style=flat-square" alt="Zero INTERNET Permission" /></a>
  <a href="#tech-stack"><img src="https://img.shields.io/badge/Android-8.0%2B%20(API%2026--35)-3DDC84?style=flat-square" alt="Android 8.0+" /></a>
</p>

<p align="center">
  <a href="#download--install">Download APK</a> &bull;
  <a href="#what-is-inside">What Is Inside</a> &bull;
  <a href="#supported-exam-tracks">Exam Tracks</a> &bull;
  <a href="#screenshots">Screenshots</a> &bull;
  <a href="#how-to-use-the-app">Learner Guide</a> &bull;
  <a href="#developer-setup--verification">Developer Setup</a>
</p>

---

## Why English Prep AI?

Preparing for TOEFL or IELTS often means juggling noisy web apps, subscriptions, mandatory accounts, or constant internet access. **English Prep AI** bundles the full core study loop directly inside a clean Material 3 Android app:

- **100% Offline Core (`0` Network Permissions):** No login, no telemetry, no analytics SDK, and no `android.permission.INTERNET` in the compiled APK.
- **5 Dedicated Exam Blueprints:** Structured for Indonesian and international test-takers preparing for university admissions, **LPDP**, and **BUMN / CPNS** score benchmarks.
- **Deterministic Objective Scoring:** Multiple-choice, inline Written Expression `[A]-[D]`, matching, ordering, and gap-fill answers are graded deterministically on device, never guessed by an LLM.
- **Optional On-Device AI Tutor (via SAF):** Works out of the box using Room FTS4 retrieval across local modules; optionally unlock **Gemma 4** (`LiteRT-LM`) and **Whisper** (`ONNX Runtime Mobile`) by importing open models from your own phone storage.

---

## What Is Inside

| Feature Area | What You Get Offline | Details |
| :--- | :--- | :--- |
| **Interactive Modules** | **82 bilingual lessons** | Grammar rules, listening tactics, reading strategies, worked examples, common pitfalls, and 3+ quick drills per module (`Materi`). |
| **Full Mock Exams** | **19 `READY` packs (`2,130` items)** | Realistic timed simulations plus instant-feedback **Practice Mode** and single-section drills (`Listening`, `Reading`, `Structure`, `Writing`, `Speaking`). |
| **Listening Audio** | **458 offline WAV tracks (`66.79 MB`)** | Bundled MS IMA-ADPCM audio via Media3 ExoPlayer (`0.85x-1.25x` playback speed in Practice mode; strict replay enforcement in Exam simulation). |
| **Writing & Speaking Studio** | **54 original practice samples** | Academic & GT Task 1 models, Task 2 essays, Topic Ideas, and IELTS Speaking Cue Cards with built-in **60s prep / 120s speak** timer & TTS. |
| **Vocabulary & Flashcards** | **260 categorized entries + SM-2** | `ACADEMIC`, `IDIOM`, `PHRASAL_VERB`, `IRREGULAR_VERB`, and `SLANG` terms with saved star filters (`Tersimpan`), FTS4 search, and `TextToSpeech`. |
| **Score Calculator & Review** | **Band 0-9 & ITP 310-677 (`ESTIMATE_V1`)** | Unofficial practice score estimator, CEFR level (`B1-C2`), target delta (`LPDP` / custom), Mistake Notebook (`Buku Kesalahan`), and JSON backup/restore. |

> Note: Official TOEFL and IELTS scores are issued exclusively by authorized ETS and IELTS test centers. All in-app scores and AI feedback on essays/speech are unofficial study estimates designed for practice.

---

## Supported Exam Tracks

For TOEFL iBT, open **Latihan**, choose **Reading**, **Writing** or **Speaking**, then select **Jenis soal** to practise one format from a bundled pack.

You can switch exam tracks anytime from the pill selector on **Beranda** (`Home`):

| Exam Track | Modules | Full Practice Packs | Items per Pack | Score / Scale Modeled (Unofficial Estimate) |
| :--- | :---: | :---: | :---: | :--- |
| **TOEFL ITP Level 1** | 36 | 6 (`ITP-L1-01..06`) | 140 | `310-677` (`ESTIMATE_V1` + LPDP / BUMN targets & CEFR) |
| **TOEFL ITP Level 2** | 6 | 1 (`ITP-L2-01`) | 95 | Scaled Level 2 section estimate & CEFR |
| **TOEFL iBT (2026)** | 10 | 5 (`IBT26-01..05`) | 120 | Updated `1.0-6.0` scale summary across Reading, Listening, Writing & Speaking |
| **IELTS Academic** | 16 | 5 (`IELTS-A-01..05`) | 85 | `0.0-9.0` Band with official `.25` / `.75` half-up rounding |
| **IELTS General Training** | 14 | 2 (`IELTS-G-01..02`) | 85 | `0.0-9.0` Band (`General Reading` & `Academic/Listening` tables) |

In addition, **3 supplemental QuALITY reading packs** (`12` CC BY 4.0 items) are bundled for extra reading comprehension practice.

---

## Download & Install

The release page lists the latest published APK. Feature descriptions here apply to the source branch. [Sprint 017](specs/017-ibt-task-practice-native-scoring/spec.md) is a development candidate.

- **Published Android build:** [v1.2.0 universal debug APK](https://github.com/Adrian463588/EnglishPrepAI/releases/download/v1.2.0/EnglishPrepAI-v1.2.0-universal-debug.apk)
- **All Releases:** [GitHub Releases](https://github.com/Adrian463588/EnglishPrepAI/releases)

### 3-Step Installation on Android (`8.0+` / API `26-35`)
1. Download the APK listed on the [release page](https://github.com/Adrian463588/EnglishPrepAI/releases/latest) on your Android device.
2. Open the `.apk` file and allow **Install from unknown sources** for your browser or file manager if prompted.
3. Tap **Install** and open **English Prep AI** with no sign-up or internet connection required.

> Note for CI releases: Every tagged release (`v*`) builds, signs with APK Signature Scheme v2/v3, verifies zero `INTERNET` permission via `aapt2`, and attaches `app-release.apk` (with R8 minification and resource shrinking enabled). Configure `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, and `KEY_PASSWORD` in repository secrets before pushing a release tag.

---

## Screenshots

| Home Hub (Light) | Home Hub (Dark) | Module Reader (`Materi`) | Local AI Tutor (`Tutor Belajar`) |
| :---: | :---: | :---: | :---: |
| ![Home Light](app/src/test/snapshots/home_light_compact.png) | ![Home Dark](app/src/test/snapshots/home_dark_compact.png) | ![Module Reader](app/src/test/snapshots/module_reader_light.png) | ![Chat Tutor](app/src/test/snapshots/chat_greeting_dark.png) |
| Clean track switcher, LPDP readiness ring (`543` vs `500`), and quick links. | Academic Teal dark palette (`#83D5BC` on `#111614`). | Customizable `Aa` typography, section jump chips, and rules + drills. | Intent-aware local retrieval with clean human source citations. |

| Speaking & Writing Samples | Vocabulary & SM-2 Flashcards | Written Expression (`[A]-[D]`) | Score Report & Diagnostics |
| :---: | :---: | :---: | :---: |
| ![Sample Bank Light](app/src/test/snapshots/sample_bank_light.png) | ![Vocab Flashcards Light](app/src/test/snapshots/vocab_flashcard_light.png) | ![Written Expression](app/src/test/snapshots/exam_written_expression_light.png) | ![Score Report](app/src/test/snapshots/results_itp_score_report_light.png) |
| 54 Band 8+ models & Speaking Cue Cards with 60s/120s timer. | 260 terms across 5 categories, SM-2 ratings, TTS, and `Tersimpan` stars. | Interactive underlined `[A]-[D]` spans synced with `>=48dp` option rows. | Section breakdown, CEFR badge, target delta, and Band/ITP calculator. |

---

## How to Use the App

1. **Choose Your Exam Target:** Open **Beranda**, tap the active track chip, and pick your exam (`TOEFL ITP`, `TOEFL iBT`, or `IELTS`). On TOEFL ITP, tap **Ubah target** to choose `LPDP Afirmasi (400)`, `BUMN / CPNS (475)`, `LPDP Magister DN (500)`, `LPDP Doktor DN (530)`, or a custom target (`310-677`).
2. **Learn Concepts & Samples:** Browse **Materi** (search across `82` lessons or open **Bacaan Referensi**), practice **Kosakata & Flashcards** (`260` words + **Tersimpan** favorites), or expand Band 8+ essays and Cue Cards inside **Sampel Esai & Speaking**.
3. **Train by Full Test or Single Skill:** In **Latihan**, keep **Paket Penuh** selected or tap a single-skill chip (`Listening`, `Reading`, `Structure`, `Writing`, `Speaking`). Choose **Mulai latihan** for immediate feedback + speed control (`0.85x-1.25x`), or **Mulai simulasi** for strict exam timers.
4. **Analyze Progress & Fix Mistakes:** Open **Progres** to inspect section accuracy trends, simulate raw scores in **Kalkulator Skor Band & ITP**, and launch targeted drills on missed questions from **Buku Kesalahan (`Ulangi Soal Salah`)**.
5. **Optional Local AI Models (`Profil`):** Import your own downloaded **Gemma 4 `.litertlm`** bundle or **Whisper ONNX** folder using Android's Storage Access Framework (`SAF`), or export/restore your local study progress as JSON.

---

## Offline-First & Privacy by Design

- Zero `android.permission.INTERNET` and `android:usesCleartextTraffic="false"` in `AndroidManifest.xml`.
- `android:allowBackup="false"` and encrypted device storage helpers (`AndroidKeyStore` AES-GCM).
- R8 Full Mode obfuscation (`isMinifyEnabled = true`, `isShrinkResources = true`, `-repackageclasses 'o'`) with `Log` stripping in Release builds.
- Automated `tools/devsecops_scan.py` checks tracked files for secret patterns, keystore artifacts, signing password assignments, and pack integrity.

---

## Architecture & Tech Stack

### Tech Stack
- **Languages & Tooling:** Kotlin `2.3.0`, Java `17`, Gradle KTS, Python `3.12+` (offline asset, WAV audio & banner pipelines)
- **UI & Design System:** Jetpack Compose (`BOM 2025.02.00`), Material Design 3, Type-Safe Navigation Compose, `WindowSizeClass`, `kotlinx.collections.immutable`
- **Architecture & DI:** Multi-module Clean MVVM + Unidirectional Data Flow (`:app`, `:feature:{home,exam,review}`, `:core:{model,scoring,database,data,media,designsystem}`), Hilt, Coroutines & `StateFlow`
- **Local Storage & Media:** Room SQLite (`v4`, non-destructive `MIGRATION_1_2`, `MIGRATION_2_3`, `MIGRATION_3_4`, `vocab_reviews` w/ `isFavorite`, `@Upsert`, FTS4), DataStore Preferences, WorkManager, Media3 ExoPlayer (`1.5.1`), Android `TextToSpeech`
- **Local AI & Speech:** LiteRT-LM (`0.13.1`), ONNX Runtime Mobile (`1.22.0`), SAF security checks (`SafSecurityValidator`)
- **Testing:** JUnit 5 (`:core:scoring`, `:core:model`), JUnit 4 + Robolectric + Compose UI Test + Roborazzi (`1.81.0`), `TutorEvaluationSuiteTest`, Connected Android tests (`SM-G988B`)

### Database Schema (Room SQLite v4)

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

### Learner App Flow

```mermaid
flowchart TD
    Home["Beranda: 5-Track Selector & Readiness Hub"] --> TargetSheet["Target Sheet: 400 / 475 / 500 / 530 / Custom"]
    Home --> Learn["Materi: 82 Modules & Bacaan Referensi"]
    Home --> Samples["Sampel Esai & Speaking: 54 Entries + 60s/120s Timer"]
    Home --> Vocab["Kosakata & Flashcards: 260 Entries + Favorites + SM-2"]
    Home --> Practice["Latihan: 19 READY Packs (2,130 Items) & Section Filter"]
    Home --> Chat["Tutor Belajar: FTS4 Retrieval / Local Gemma 4"]
    Learn --> Vocab
    Learn --> Samples
    Learn --> Practice
    Practice --> Exam["Exam Engine: Listening / Written Expression / Reading / Writing / Speaking"]
    Exam --> Navigator["Question Navigator & Flagging"]
    Exam --> Submit["Atomic Submission & :core:scoring / IeltsBandCalculator"]
    Submit --> Results["Hasil: Unofficial Score Report, CEFR & Explanations"]
    Results --> Retry["Ulangi Soal Salah / Materi Link"]
    Results --> Progress["Progres: Trends, Band Calculator & Buku Kesalahan"]
    Home --> Profile["Profil: Preferences, JSON Backup & ModelManager"]
```

---

## Developer Setup & Verification

The Android build uses NDK 28.0.13004108, Rust Android targets for arm64 and x86_64, and cargo-ndk 4.1.2. CI uses Rust 1.100.0. See the [architecture](ARSITEKTUR.md#rust-itp-section-estimation) and [Sprint 017 acceptance record](specs/017-ibt-task-practice-native-scoring/acceptance.md).


### Prerequisites
- **JDK 17**
- **Android SDK** (`compileSdk = 35`, `targetSdk = 35`, `minSdk = 26`)
- **Python 3.12+** (only needed for regenerating bundled curriculum/packs/audio/banner assets or running DevSecOps checks)

### Run Tests & Build Locally

```bash
# 1. Verify repository hygiene and offline data pipelines
python tools/devsecops_scan.py
python -m unittest scripts.test_ingest_datasets tools.test_sprint015_pipeline tools.test_sprint016_pipeline

# 2. Run pure scoring, scheduling, Robolectric UI, and Roborazzi snapshot tests
./gradlew :core:scoring:test :core:model:test :app:testDebugUnitTest :app:verifyRoborazziDebug --console=plain

# 3. Run Android Lint and build Debug + R8 Release APKs
./gradlew :app:lintDebug :app:assembleDebug :app:assembleRelease --console=plain

# 4. Run connected Room migration & UI tests on a physical Android device
./gradlew :app:connectedDebugAndroidTest --console=plain
```

<details>
<summary>Signing a Release APK Locally (Never Commit Keystores)</summary>

Provide signing credentials via environment variables or an untracked `keystore.properties` file:

```bash
export KEYSTORE_FILE="/path/to/release-keystore.jks"
export KEYSTORE_PASSWORD="<release-keystore-password>"
export KEY_ALIAS="<release-key-alias>"
export KEY_PASSWORD="<release-key-password>"
./gradlew :app:assembleRelease --console=plain
```

</details>

---

## Project Structure

- `app/`: Jetpack Compose screens (`Beranda`, `Materi`, `Latihan`, `Progres`, `Profil`, `Exam`, `Results`, `Chat`, `Vocab`, `Samples`, `ModelManager`), Navigation, DI, and bundled JSON/WAV assets.
- `core/model/`: Domain models, SM-2 scheduler (`SpacedRepetitionScheduler`), and IELTS Band conversion/rounding (`IeltsBandCalculator`).
- `core/scoring/`: Deterministic pure-JVM TOEFL ITP scoring & CEFR engine.
- `core/database/`: Room v4 database, non-destructive migrations (`1->2->3->4`), FTS4 tables, and `AssetSeeder`.
- `core/data/`: Repositories, JSON backup/restore, SAF security validator, and on-device LLM/STT engines.
- `core/media/` & `core/designsystem/`: Media3 IMA-ADPCM ExoPlayer wrapper and Academic Teal Material 3 design tokens.
- `feature/home/`, `feature/exam/`, `feature/review/`: Modular feature slices.
- `tools/`: Reproducible Python asset generators (`generate_assets.py`, `generate_repo_banner.py`), DevSecOps scanner (`devsecops_scan.py`), and pipeline unit tests.
- `specs/` & `docs/`: Spec Kit specs, BMAD review notes, verification checklists, and repository visuals.

---

## Developers & Maintainers

| Name | Role | GitHub Profile |
| :--- | :--- | :--- |
| **Adrian Syah Abidin** | Creator, Lead Android Architect & DevOps Maintainer | [github.com/Adrian463588](https://github.com/Adrian463588) |

**Dibuat oleh Adrian Syah Abidin**
