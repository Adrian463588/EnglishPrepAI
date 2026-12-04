# Plan 014 — Academic Editorial Overhaul, Textbook Reader & Intent-Aware AI Tutor

1. **Design System**: Update `Color.kt`, `Theme.kt`, `Tokens.kt`, and `Type.kt` with the Academic Teal Light/Dark palettes and reader typography helpers (`readerBodyStyle`).
2. **AI Tutor & LiteRT-LM**: Harden `LiteRtLmGemma4Engine` (`maxNumTokens = 2048`, GPU-first + CPU fallback), add `TutorIntent` classification + sentence-boundary truncation + multi-turn history to `GroundedTutorPromptBuilder`, map human module titles and intent routing in `ChatViewModel`, and upgrade `ChatScreen` (honest banner + `"Kelola Model"`, human clickable citations, Copy, Regenerate).
3. **Reader & Profile**: Upgrade `ModuleDetailScreen` (`Structure` short TopBar, `Aa` bottom sheet, jump chips, editorial textbook blocks) and group `ProfileScreen` + `ModelManagerScreen` cleanly with real RAM diagnostics and an isolated `"Zona Berbahaya"`.
4. **Verification**: Extend `RagPromptSanitizerTest`, `UiAndAccessibilityTest`, and `ExamMateScreenshotTest` (4 new baselines); record & inspect Roborazzi PNGs; run full Python/Gradle/Lint/R8/`aapt2`/`devsecops_scan.py` + live `SM-G988B` walkthrough.
