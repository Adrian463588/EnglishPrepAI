# PRD — English Prep AI
Status: implementation-ready specification, not shipped product. Version 2026-11-16.

## Product vision
A privacy-respecting offline Android study companion in Bahasa Indonesia/English for TOEFL ITP Level 1, TOEFL iBT 2026 and IELTS Academic, with trustworthy deterministic mock-test grading and optional small local AI tutor.

## Personas and outcomes
- Student with limited internet: download/import content once, keep practicing offline.
- Working learner: resume a 10–20 minute module quickly.
- Test candidate: finish timed mock tests, review mistakes and track weak skills.
- Advanced learner: practice Writing/Speaking and receive clearly qualified offline AI feedback.

## Screens / core journeys
Home -> select exam -> (Study | Practice | Mock Test) -> select section/module/package -> attempt -> results -> explanation -> retry mistakes.
Bottom navigation only: Home, Learn, Practice, Progress, Profile; contextual exam selector persisted. Chatbot entry as a single discrete action in Home / learning detail, never floating clutter over exam tasks; within Chat screen use clean thread and composer, no suggestion chips above messages. All downloads/model settings and reminder settings consolidated under Profile.

## Features and priorities
P0: exams catalog, curriculum, browse topics, objective question types, seeded original practice, Media3 offline playback, strict/practice timer, auto-save session, explanations, Room history, analytics, export backup, SAF imports, accessible UI.
P1: Gemma 4 local chatbot, local passage-grounded retrieval, import validated quantized model, on-device text evaluation for IELTS/iBT Writing, voice recorder and Whisper-compatible offline STT, speaking feedback.
P2: study reminders, optional external downloads through system browser, user-created packs, adaptive practice from errors, TTS production, polished exam-like IELTS interaction, General Training content as separate future exam variant.

## Test modes and validation
ITP Level 1: Listening 50/35min; Structure+Written Expression 40/25min; Reading 50/55min; 140 total/115min; score scale 310–677. True converted score requires authentic ETS conversion tables; without licensed tables show raw correct and clearly labeled non-official prediction only.
iBT since 2026-01-21: Reading approximately 50 tasks/30min; Listening ~47/29min; Writing ~12/23min; Speaking ~11/8min; adaptive test content and timing can vary. Format task catalog: Complete the Words, Read in Daily Life, Read an Academic Passage; Listen and Choose a Response/Conversation/Announcement/Academic Talk; Build a Sentence/Write an Email/Academic Discussion; Listen and Repeat/Take an Interview. Official overall scale 1–6; comparable 0–120 in transition. NEVER claim a fixed local linear formula matches official adaptive scoring. Show practice raw metrics + optional uncalibrated estimated proficiency.
IELTS Academic: Listening 40 (~30min, 4 parts), Reading 40 (60min, 3 passages), Writing 2 tasks (60min), Speaking 3 parts (11–14min); overall band 0–9. For writing/speaking show rubric-aligned AI coaching, not an official predicted band unless calibrated and transparent.

## Five packages per exam
15 package manifest IDs: ITP-L1-01..05, IBT26-01..05, IELTS-A-01..05, as detailed in packs/index.json. Each has distinct theme, blueprint counts, durations, source/license, QA status. P0 demonstrator has 1+ original sample questions per package; complete full-length packages are content-production backlog, never label complete until item-count checks pass. User may import third-party legitimately licensed full packs.

## Curriculum
Complete hierarchy and learning objectives in content/CURRICULUM.md. Each module contains theory, worked example, drills, mistake explanation, difficulty, estimated duration, source trace, optional audio/script. Schedule: diagnostic -> targeted units -> sectional mocks -> full-length mock -> mistake review.

## Nonfunctional requirements
- Core fully usable without network once content and models are installed.
- Cold start target <3 seconds on midrange phone (measure, do not promise).
- Preserve answers after interruption; no loss on rotation/process recovery.
- Use stable IDs and database migrations. Audio begins only on explicit action or according to exam instructions; no autoplay surprises in practice mode.
- Screen-reader labels, contrast >= WCAG AA where feasible, 48dp touch targets, font scaling up to 200%, reduced-motion support.
- APK size target <80MB excluding imported model/audio (nonbinding until measured); validate storage requirements before model import.
- AI supports graceful degradation if no model loaded or RAM insufficient; objective exams always work.

## Acceptance examples
AC-01: airplane mode: browse imported course, answer questions, play local audio, obtain reproducible score.
AC-02: revoked SAF permission: understandable error + re-link action, no crash or silent data deletion.
AC-03: model incompatible: show model runtime/format/ABI mismatch and suggested compatible import.
AC-04: 15 package cards exist but incomplete packages visibly say 'Sample / Content pending', never impersonate a full test.
AC-05: exam questions maintain scroll/selection, do not show explanations until submitted in strict mode.
AC-06: AI-disabled experience never blocks quiz, playback, and statistics.
AC-07: results list objective key + explanation + corresponding lesson; writing/speaking evaluation shows method/limitations.

## Out of scope
Official ETS/British Council endorsement; protected licensed question duplication; exact official adaptive scoring replication; online login, cloud sync, payment, social feeds, remote AI inference, and anti-cheat surveillance.

## Sources
https://www.ets.org/toefl/itp/test-content.html
https://www.ets.org/toefl/test-takers/ibt/about/content.html?version=after-jan-2026
https://ielts.org/take-a-test/test-types/ielts-academic-test

## Sprint 012 — Exam Mate

The release scope is TOEFL ITP Level 1, TOEFL iBT 2026 and IELTS Academic. The supplied research proposes Level 2, legacy iBT, General Training, 5,000 educator-reviewed items and 25 reviewed mocks as expansion targets. The supplied starter bank is draft material. Keep those targets and drafts outside the learner catalog until reviewed.

| Priority / story | Acceptance |
|---|---|
| P0 / EX-01 Select an exam | Given the app is offline, when I select an exam, then the catalog shows only that edition’s lessons and forms. |
| P0 / EX-03 Timed sections and resume | Given a fixed-form simulation, when I answer, flag, leave or return, then the saved response, active section and cursor are restored. When time expires, the section closes without revealing answers. |
| P0 / EX-04 Listening | Given a linked local recording, when I open a listening task, then I can play it offline. In practice I can seek and change speed. In simulation replay and review follow the form rules. |
| P0 / EX-05 Reading and structure | Given a passage-based question, when I use a phone or tablet, then the passage and answer controls remain readable. Given a structure question, when I choose an option, then its key is graded deterministically. |
| P0 / EX-06–07 Writing and speaking | Given a subjective task, when I type or record, then I can resume the response on this device and review it against the task criteria after submission. |
| P0 / EX-08 Diagnostic review | Given a submitted session, when I open the review, then I see the objective numerator and denominator by section, unanswered items, explanations and writing or speaking criteria where applicable. |
| P0 / EX-09 Readable screens | Given dark mode, narrow width or enlarged text, when I complete an exam, then the active task, next action and remaining time have a clear hierarchy, and interactive controls remain accessible. |
| P0 / EX-10 Licensed ingestion | Given a pinned dataset and a shortlist with an explicit rights decision, when I normalize it twice, then I get byte-identical pack output. Invalid keys, duplicate content, missing assets and unapproved sources fail before publication. |

| Concern | Stack and verification |
|---|---|
| Core | Kotlin, Coroutines and Flow, Compose BOM, Material 3, type-safe Navigation Compose |
| Architecture | Gradle feature and core libraries, Hilt composition root, lifecycle-aware immutable UDF. See [architecture](specs/architecture.md). |
| Data and media | Room, DataStore, Kotlinx Serialization, Media3/ExoPlayer. Answer and cursor writes persist locally. |
| Quality | JUnit 5 for the pure timing module. JUnit 4, Robolectric, Turbine and Compose UI tests for app integration. Connected Android and visual inspection cover on-device behavior. The screenshot baseline gate calls for Roborazzi or Paparazzi. |
| Engineering and design | Spec Kit, BMAD role review, Karpathy, Ponytail, TDD, FigCraft, Android Compose, adaptive layout and evidence-based verification. |

Benchmarks inform specific interactions. [ETS TestReady](https://www.ets.org/toefl/test-takers/ibt/prepare/toefl-testready.html) and [British Council IELTS Ready](https://takeielts.britishcouncil.org/prepare/ielts-ready) inform timed familiarisation and the transition into review. Exam Mate uses a split reading pane on wide windows, a question navigator with text equivalents for its states, and a steady countdown. [Duolingo’s learning path](https://blog.duolingo.com/new-duolingo-home-screen-design/) informs the visible next action. [Khan Academy Mastery](https://support.khanacademy.org/hc/en-us/articles/115002552631-What-are-Course-and-Unit-Mastery) informs feedback tied to activity evidence.

[ETS ITP](https://www.ets.org/toefl/itp/test-content.html) specifies 50/40/50 items and 35/25/55 minutes. [ETS iBT content](https://www.ets.org/toefl/test-takers/ibt/about/content.html) describes variable adaptive counts and timing. The product offers fixed-form practice. The [2026 reporting scale](https://www.ets.org/toefl/test-takers/ibt/scores/understand-scores.htm.html) is 1–6 in half bands with a comparable 0–120 overall during the transition. [IELTS Academic](https://ielts.org/take-a-test/test-types/ielts-academic-test/) specifies 40 Listening, 40 Reading, two Writing tasks and three Speaking parts. IELTS section band anchors are averages that vary by form. The diagnostic contract uses raw practice accuracy for uncalibrated forms, with task criteria for subjective work. No score receives an official label.

See the [source and license register](specs/012-exam-mate/sources.md), [design system](specs/design-system.md), [spec](specs/012-exam-mate/spec.md), [plan](specs/012-exam-mate/plan.md), and [acceptance evidence](specs/012-exam-mate/acceptance.md).

## Definition of Done
- Semua alur utama berjalan sepenuhnya tanpa internet setelah aset diimpor.
- Build debug berhasil, unit/instrumented tests lulus; manual QA pada ponsel nyata.
- Tidak ada crash untuk SAF URI hilang, file corrupt, izin dicabut, low storage, audio focus, background/rotation.
- Aksesibilitas TalkBack, font scaling 200%, target sentuh ≥48dp, kontras dan reduced motion diperiksa.
- Tidak ada klaim nilai resmi, bank soal berhak cipta yang disalin, atau model yang dipalsukan.
- Dokumentasi, changelog, dan checklist verifikasi diperbarui berdasarkan hasil aktual.

## Sprint 013 — TOEFL ITP Indonesia: Unifikasi Mastery, Simulasi & Skor

### Target & Persona Pengguna Indonesia
- **Kandidat LPDP & Beasiswa**: Mengejar ambang resmi pendaftaran seperti LPDP Afirmasi (`400`), LPDP Magister Dalam Negeri (`500`), atau LPDP Doktor Dalam Negeri (`530`).
- **Pelamar BUMN / CPNS & Lulusan Perguruan Tinggi**: Mengejar target `475` hingga `500+` atau target kustom pada rentang `310–677` tanpa ketergantungan akun cloud atau koneksi internet.
- **Batas Konten Jujur**: Repository saat ini membundel `5` paket lengkap Level 1 orisinal (`700` butir: `5 x 140`), `10` modul TOEFL ITP dwibahasa, dan `31` entri referensi bacaan OER. Target perluasan jangka panjang ke `10` paket terpisah (`1.400` butir simulasi) + `1.600` butir mastery + `3` paket Level 2 (`95` butir masing-masing), peninjauan psikometri oleh pengajar independen, dan tabel konversi resmi berlisensi ETS tetap menjadi gerbang rilis terpisah yang tidak boleh diklaim selesai sebelum terisi dan terverifikasi.

### Matriks Keahlian & Perkakas Teknis
- **Pengumpulan & Validasi Data**: Python `3.12+`, `httpx` (pengecekan opsional patuh `robots.txt`), `pymupdf` (`import pymupdf`) untuk ekstraksi PDF berlisensi terbuka, `pydantic` (`2.x`) & `jsonschema` untuk validasi ketat 4 opsi unik, kunci jawaban, transkrip audio, dan deteksi duplikasi.
- **Android Core & UI**: Kotlin `2.3.0`, Coroutines & `StateFlow`, Jetpack Compose BOM `2025.02.00`, Material 3, Type-Safe Navigation Compose, Room (`2.7.2`), DataStore Preferences, Media3 ExoPlayer (`1.5.1`), `kotlinx.collections.immutable`.
- **Verifikasi**: JUnit 5 (`:core:scoring`, `:core:model`), JUnit 4 + Robolectric + Compose UI Test + Roborazzi (`1.81.0`) untuk `:app`, `lintDebug`, R8 release minification, `tools/devsecops_scan.py`, `aapt2`, serta instrumented tests pada perangkat fisik Android (`RRCN3008VYE`).

### Kriteria Penerimaan Gherkin (Sprint 013)
- **Pengaturan Target Skor Indonesia**: Given pengguna memilih ujian TOEFL ITP Level 1 di Beranda, when pengguna memilih preset (`LPDP Afirmasi 400`, `BUMN/CPNS 475`, `LPDP Magister 500`, `LPDP Doktor 530`) atau skor kustom `310–677`, then target tersimpan lokal di DataStore dan indikator kesiapan membandingkannya hanya dengan hasil simulasi penuh 140 soal (bukan kuis mini atau placeholder).
- **Alur Belajar Mastery ke Simulasi**: Given pengguna membuka tab Materi atau Latihan, when pengguna menyelesaikan modul dwibahasa dan drill terkait lalu memulai simulasi TOEFL ITP 140 soal (`50` Listening / `35 mnt`, `40` Structure / `25 mnt`, `50` Reading / `55 mnt`), then progres penguasaan dan histori sesi tersimpan tanpa mengubah histori simulasi lama.
- **Interaksi Soal Written Expression & Audio**: Given pengguna membuka soal `ERROR_IDENTIFICATION` (bagian `Structure` Q16–40), when pengguna mengetuk frasa bergaris bawah `[A]`..`[D]` di kalimat maupun baris opsi `>=48dp`, then pilihan tersinkronkan dengan umpan balik warna halus dan haptik opsional. Given soal Listening aktif, when mode Latihan aktif maka kontrol kecepatan (`0.85x`, `1.0x`, `1.15x`, `1.25x`), seek, dan transkrip tersedia; in strict simulation replay tetap dibatasi sesuai aturan form.
- **Restorasi Sesi & Laporan Skor Non-Resmi**: Given pengguna menjawab soal, berpindah aplikasi, memutar layar, atau proses dimatikan oleh sistem, when aplikasi dibuka ulang, then jawaban, penanda ragu (`isFlagged`), bagian aktif, dan sisa waktu pulih secara deterministik. When simulasi penuh 140 soal dikumpulkan, then laporan menampilkan skor perkiraan terkalibrasi-internal (`ESTIMATE_V1`, rentang `310–677` melalui `(10 * (L + S + R) + 1) / 3`), level CEFR (`A2 343+`, `B1 433+`, `B2 543+`, `C1 620+`), selisih terhadap target pengguna, filter tinjauan termasuk `Ditandai`, dan penyangkalan bahwa hasil tersebut perkiraan latihan non-resmi ETS.

Kontrak terperinci tersedia di [spesifikasi penskoran](specs/toefl-itp-scoring.md), [skema basis pengetahuan](specs/knowledge-base-schema.md), [alur UX dan gerak](specs/ux-flow-and-motion.md), dan [spesifikasi Sprint 013](specs/013-toefl-itp-indonesia/spec.md).

## Sprint 017 — TOEFL iBT task practice and Rust scoring

[The sprint specification](specs/017-ibt-task-practice-native-scoring/spec.md) defines the task selector, native ITP estimate parity and release constraints. Reading, Speaking and Writing practice routes reuse the five existing iBT packs, and the Room v4 history remains compatible. [Acceptance evidence](specs/017-ibt-task-practice-native-scoring/acceptance.md) records outstanding educator, model, accessibility and release gates.
