# TOEFL ITP Indonesia — UX Flow & Motion Specification

## 1. Core Learner Journey
`Goal & Readiness Hub (Beranda)` -> `Target Preset Sheet (310–677)` -> `Mastery Bank (Materi)` / `Test Bank (Latihan & Simulasi)` -> `Distraction-Free Exam Runner (Listening / Written Expression / Reading)` -> `Unofficial Score Report & Diagnostic Review (Hasil)` -> `Retry Mistakes / Target Progress (Progres)`

## 2. Screen Specifications
- **Goal & Readiness Hub (`HomeScreen`)**:
  - When `selectedExam == ITP_L1`, renders an editorial **Target & Kesiapan** summary below the primary hero card showing target preset/score (e.g. `LPDP Magister — 500`), animated readiness ring comparing latest full 140-item simulation score vs target (or honest empty note `"Belum ada simulasi penuh (140 soal)"`), and a `>=48dp` `"Ubah target"` action opening a `ModalBottomSheet` with LPDP Afirmasi (`400`), BUMN/CPNS (`475`), LPDP Magister (`500`), LPDP Doktor (`530`), and custom slider (`310–677`).
  - Existing iBT 2026 & IELTS Academic views remain clean and untouched.
- **Exam Engine (`ExamScreen`)**:
  - *Listening*: Practice mode allows `0.85x`, `1.0x`, `1.15x`, `1.25x` speed selection, seek, replay, and optional transcript toggle. Strict simulation preserves single replay limit and hides transcripts until review.
  - *Written Expression (Q16–40)*: `InteractiveErrorSentence` parses inline `[A]`..`[D]` tokens in the sentence prompt as underlined clickable spans (`AnnotatedString` + `LinkAnnotation.Clickable`) that highlight on selection and sync bidirectionally with the 4 `>=48dp` radio rows below.
  - *Reading*: Expandable bottom sheet passage reader on compact widths and side-by-side split pane on `>=840dp` expanded screens with tabular `tnum` timer.
- **Unofficial Score Report (`ResultsScreen`)**:
  - For completed 140-item TOEFL ITP sessions, renders an editorial **Skor Perkiraan TOEFL ITP** card showing animated integer total (`310–677`), exact raw count (`X dari 140 benar`), CEFR level pill, Indonesian target gap (`+delta` / `Kurang delta poin`), section scaled scores (`31–68`), and explicit non-official disclaimer (`"Perkiraan latihan non-resmi • Bukan skor resmi ETS"`).
  - Filter chips include `Semua`, `Salah`, `Dilewati`, `Ditandai`, `Benar`.

## 3. Motion, Accessibility & Anti-Slop Rules
- **Motion Timing**: Selection color transitions `150ms` (`MotionTokens.quick`), navigation/visibility `180–250ms`; score/readiness animations check `LocalReduceMotion.current` and snap immediately when enabled.
- **Haptics**: Subtle `HapticFeedbackType.TextHandleMove` / `LongPress` on option selection when enabled in settings.
- **Strict Jargon Ban**: Zero AI/developer jargon (`LLM`, `FTS`, `OER`, `READY`, `Neural`, `Prompt`, `Token`, `Generated`, `JSON`) on learner-facing UI. Minimum `48dp` interactive targets and `>=4.5:1` contrast.
