# Spec 014 — Modern Academic Editorial Design, Textbook Reader & Intent-Aware AI Tutor

## 1. Audited Baseline Findings (from Real SM-G988B Screenshots)
1. **Profile & Settings**: Long vertical list of `PreferenceRow` items without clear group cards, buried tutor/model status, and insufficiently isolated destructive actions.
2. **Learning Material Reader (`ModuleDetailScreen`)**: Looks like compact plain-text notes without visual separation between objectives, rules, examples, mistakes, and drills; no quick section jump bar or typography settings (`Aa`); TopAppBar section title (`"Structure & Written ..."`) truncates alongside bookmark and `"Tanya tutor"` actions.
3. **AI Tutor (`ChatScreen`)**: Conversational greetings like `"halo"` trigger `searchLocalCurriculum` and dump unrelated FTS grammar paragraphs (`[ITP-MOD-09] ...`) clipped mid-character (`"... C"`), display raw module IDs as citations (`Sumber: ITP-MOD-09`), lack an explicit search-mode vs. Gemma 4 banner, and lack copy/regenerate/open-source controls.

## 2. Requirements
- **UI-01 (Academic Editorial Color & Type Scale)**: Adopt validated Academic Teal tokens (`#146C5B` / `#F8F9F6` / `#FFFFFF` / `#182321` Light; `#83D5BC` / `#111614` / `#1A221F` / `#242E2A` / `#E9F1ED` Dark), WCAG AA contrast, semantic typography (`26sp` screen heading, `20sp` section, `18sp/29sp` reader body, `13sp` supporting), and Serif/Sans + `16/18/20sp` reading controls.
- **UI-02 (Interactive Textbook Reader)**: Non-truncated short section TopBar title (`"Structure"`), `Aa` reader settings bottom sheet, chapter eyebrow metadata, section jump chips (`LazyRow`), left-accented Objectives block, numbered grammar steps, framed Worked Examples, warning callout for Common Mistakes, and human-readable reference attribution.
- **UI-03 (Intent-Aware Contextual AI Tutor)**: Classify greetings, gratitude, follow-ups, and study queries deterministically in `GroundedTutorPromptBuilder`; skip FTS search on greetings/thanks; pass up to 6 conversation turns to Gemma 4 LiteRT-LM (`maxNumTokens = 2048`, GPU-first with CPU fallback); truncate offline snippets cleanly at sentence boundaries; display human module titles instead of raw IDs; render honest local-search banner + `"Kelola Model"` CTA when Gemma 4 weights are not installed; add Copy, Regenerate, and clickable citation links to modules.
- **UI-04 (Grouped Profile & Model Manager)**: Separate `ProfileScreen` into distinct editorial cards: (1) **AI Tutor & Model Lokal** (with real device RAM readout & 1-tap `ModelManager`), (2) **Preferensi Belajar**, (3) **Konten & Cadangan Offline**, and (4) **Zona Berbahaya**.

## 3. Honest Boundaries & Open External Gates
- Real `.litertlm` Gemma 4 E2B IT (~2.6 GB) on-device latency/tokens-per-second benchmarking requires external user SAF import of licensed weights on an >=8 GB RAM Android device.
- Multi-sprint curriculum expansion (toward 260 full textbook chapters + IELTS General Training) and 250-case human-reviewed LLM golden evaluations remain separate content/evaluation gates beyond Sprint 014.
