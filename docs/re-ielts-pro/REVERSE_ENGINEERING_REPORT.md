# Reverse Engineering Report: `IELTS Practice Pro` (`com.ltpro.ieltspracticetest`)

## 1. Authorized Scope & Tooling Evidence
- **Target Device**: Physical Samsung Galaxy `SM-G988B` (serial `RRCN3008VYE`, Android 13, `adb 35.0.1-11580240`).
- **Installed Package Inspection (`rea.inspect_adb_package`)**:
  - `package_name`: `com.ltpro.ieltspracticetest`
  - `version_name`: `ielts.pro.5.7`
  - `version_code`: `585`
  - `first_install_time` / `last_update_time`: `2026-12-04 08:10:48`
  - `pkg_flags`: `[ HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP LARGE_HEAP ]`
  - `requested_permissions_count`: `14`
- **Host-Local APK Extraction (`rea.pull_adb_package`)**:
  - Stored outside repo at `D:\AI-TOOLS\REA\temp\ielts_pro_20261204\com.ltpro.ieltspracticetest\base.apk`
  - Size: `38,409,925` bytes
  - SHA-256: `bcd2cbd5e3f84822c09a4a35dfaa2aee6670643b7e88a1d95f73d9a3ecafa71d`
- **Static Tool Coverage (`rea.inspect_android_package` / JADX `0.8.0`, `rea.inspect_artifact`, `rea.project_android_application_graph`)**:
  - `class_count`: `8,988` (`177` app-scoped classes matching `com.ltpro`)
  - `resource_count`: `1,719` (`1,670` ZIP nodes, `1,720` occurrences)
  - `min_sdk`: `21`, `target_sdk`: `33`
  - `components`: `77` total (`42` activities, `13` services, `19` receivers, `3` providers)
  - `declared_permissions` (`14`): `INTERNET`, `RECEIVE_BOOT_COMPLETED`, `VIBRATE`, `ACCESS_NETWORK_STATE`, `ACCESS_WIFI_STATE`, `RECORD_AUDIO`, `WAKE_LOCK`, `POST_NOTIFICATIONS`, `FOREGROUND_SERVICE`, `C2D_MESSAGE`, `BIND_GET_INSTALL_REFERRER_SERVICE`, `AD_ID`, `WRITE_EXTERNAL_STORAGE`, `READ_EXTERNAL_STORAGE`
  - **Tool Limitation Observed**: `rea.decode_android_resources` (`apktool d --no-src`) returned `capability_unavailable` because `apktool` is not installed on Windows `PATH` (`REA_APKTOOL_COMMAND` unset). Manifest, components, classes, SQLite schemas, and bundled assets were completely analyzed via JADX + `inspect_artifact` + live `mobile-mcp` UI Automator exploration instead.

## 2. Architecture & UI Navigation Topology
- **Hybrid Runtime**: Native Android (`androidx.drawerlayout`, `RecyclerView`, native `Activity` screens, AdAdblock WebView, native AudioRecorder) paired with an embedded Flutter module (`lib/arm64-v8a/libflutter.so`, `libapp.so`, `FlutterActivity`, `flutter_inappwebview`).
- **Home Grid (`16` tiles observed via `mobile-mcp`)**:
  1. `Writing Task 1`
  2. `Writing Task 2`
  3. `200 Sample Task 2`
  4. `English Essays`
  5. `Cambridge Writing`
  6. `IELTS Speaking`
  7. `IELTS Reading`
  8. `IELTS Listening`
  9. `IELTS Exercises`
  10. `IELTS Channel` (YouTube integration — online only)
  11. `Irregular Verbs`
  12. `Common Slangs`
  13. `Idioms & Phrasal`
  14. `Grammar&Tenses`
  15. `Our Website` (online WebView)
  16. `Setting`
- **Top Toolbar & Navigation Drawer**:
  - Toolbar actions: `Open navigation drawer`, `Translate` (`TranslateActivity`), `Settings` (`SettingActivity`).
  - Drawer items: `What new?`, `Online Dictionary`, `Setting App`, `Our Website`, `Telegram Community`, `Help Us! Rate 5 Star`, `Send Feedback`, `Share App With Friend`, `Our Apps`.
- **Decompiled Activity Map (`42` total, key `com.ltpro.*` routes)**:
  - Writing & Samples: `CamWritingTopicActivity`, `CamWritingDetailActivity`, `DetailEssayActivity`, `EssayDetails`, `EssayDetailsAdvanced`, `WritingDetailActivity`, `SearchTask1Activity`, `SearchGTTaskActivity`, `WritingGTQuestionActivity`, `SearchTask2Activity`
  - Listening / Reading / Speaking / Quizzes: `ListeningDetailActivity`, `ReadingDetailActivity`, `SpeakingDetailActivity`, `DetailSpeakingPracticeActivity`, `QuestionActivity`, `AudioRecorderActivity`, `AudioPlayOnlyActivity`
  - Lexicon & Study Tools: `SlangsActivity`, `TranslateActivity`, `SearchActivity`, `FavoriteActivity`, `SettingActivity`, widget providers (`IELTSWidget`, `IdiomsWidget`, `IrregularWidget`, `PhrasalWidget`)
  - Online/Blog/Video (excluded from offline target): `ChannelVideoActivity`, `ListVideoActivity`, `PlayVideo`, `CategoryActivity`, `ListPostActivity`, `DailySearchActivity`, `DailyDetailActivity`, `WebviewDetailActivity`

## 3. Content Organization & SQLite Schema (`493` APK Assets)
- **`assets/menu.json` (`24` categories)**:
  - Speaking (`70` Vocab, `178` Part 1, `577` Cue Card, `86` Cue Card Audio, `170` Part 3, `25` Practice, `86` Recent Exam, `6` Tips)
  - Writing (`60` GT Task 1, `100` Full Review, `454` Task 1, `428` Task 2, `43` Writing Vocab, `46` IELTS Ideas, `23` Exercises, `56` Examiner Essays, `62` Books, `8` Tips)
  - Reading & Listening (`120` Reading Practices, `9` Reading Tips, `70` Listening Practice, `4` Listening Tips, `79` Vocabulary, `30` Recent Post)
- **`assets/ielts_database.db` (`4.37 MB`, `10` tables)**:
  - `contents` (`1,295` rows): `[title, question, detail_question, answer, audioPath]`
  - `essay` (`156` rows): `[_id, title, content]`
  - `idioms` (`2,950` rows) & `phrasalverb` (`3,212` rows): `[id, keyword, definition, examples, favorite]`
  - `ielts_word` (`5,014` rows): `[id, keyword, part_of_speech, definition, example, favorite]`
  - `irregular_verb` (`373` rows): `[keyword, past, past_participle]`
  - `question` (`3,925` rows): `[Id, test_number, question, optiona..optiond, answer]`
  - `result` (`392` rows): `[ID, test_number, score, total_question, time_done]`
  - `writing_task2` (`26` rows): `[id, name, question, solution]`
- **`assets/SlangDB.db` (`139 KB`)**: `Slangs` (`216` rows: `[SlangID, Slang, Define, Example, Etymology, Synonyms, favorite]`).
- **Static HTML & Flutter Packs**:
  - `assets/Grammar/` (`107` HTML files: Passive/Active, Articles, Conditionals, Determiners, Distributives, Gerunds/Infinitives, Modals, Parts of Speech, Phrases, Quantifiers, Question Tags, Relative Clauses, Reported Speech, Common Mistakes, Sentence Types).
  - `assets/Tenses/` (`18` HTML files covering Present, Past, Future simple/continuous/perfect/perfect-continuous).
  - `assets/SpeakingSample/` (`50` HTML files), `assets/Essays/` (`essays.txt`, `data.txt`), `assets/ielts_idea.json`, `assets/task2.json`.
  - `assets/flutter_assets/assets/`: Listening (`22` test folders, 5 files each: `6` Academic + `6` General + `4` Vol 2 + `6` Vol 3) and Reading (`6` Academic + `2+` General HTML solution packs).

## 4. Clean-Room & Security Separation Strategy
All proprietary HTML/SQLite rows/audio/JSON from `D:\AI-TOOLS\REA\temp\ielts_pro_20261204\` remain strictly outside the repository and APK. Functional parity is achieved with 100% original bilingual lessons, original IELTS Academic & General packs, original sample essays & Cue Cards with timers, original spoken-slang dictionary + favorites, pure IELTS Band calculator, and offline Room v4 persistence with zero `INTERNET` permission.
