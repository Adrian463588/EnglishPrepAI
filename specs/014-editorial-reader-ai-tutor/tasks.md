# Tasks 014 — Academic Editorial Overhaul, Textbook Reader & Intent-Aware AI Tutor

- [x] Step 1: Author `specs/014-editorial-reader-ai-tutor/*` and update `Color.kt`, `Theme.kt`, `Tokens.kt`, `Type.kt`.
- [x] Step 2: Harden `LiteRtLmGemma4Engine`, implement `TutorIntent` + sentence truncation + multi-turn prompts in `GroundedTutorPromptBuilder`, upgrade `ChatViewModel` & `ChatScreen`.
- [x] Step 3: Upgrade `ModuleDetailScreen` interactive textbook reader (`Aa` settings, jump chips, editorial rule/example/warning blocks) and group `ProfileScreen` & `ModelManagerScreen` with real RAM diagnostics.
- [x] Step 4: Pass `RagPromptSanitizerTest`, `UiAndAccessibilityTest`, and 14 Roborazzi baselines (`:app:verifyRoborazziDebug`).
- [x] Step 5: Pass full Python/Gradle/Lint/R8/`aapt2`/DevSecOps/`SM-G988B` verification suite, update acceptance/changelog/README, and commit locally.
- [ ] External Gate (`BLOCKED_EXTERNAL`): Real 2.6 GB `gemma-4-E2B-it.litertlm` SAF benchmark and 250-case human-evaluated AI dataset + 260-chapter/IELTS General Training expansion.
