# Release Acceptance — Sprint 015

**Overall Gate Status:** `VERIFIED`

| Gate Check | Evidence | Status |
|---|---|---|
| TOEFLITP File Inventory & Copyright Hygiene | `tools/ingest_toeflitp_bank.py` (`14` files inventoried) + `.gitignore` exclusion + `devsecops_scan.py` | VERIFIED |
| Curriculum, Packs & Vocab Assets | `tools/generate_assets.py` (`70` modules, `18` READY packs / `2,045` Qs, `219` vocab entries, `452` WAVs) + `unittest` `12/12` | VERIFIED |
| Domain & AI Verification | `:core:scoring:test` `19/19`, `:core:model:test` `5/5`, `:app:testDebugUnitTest` `79/79` (`TutorEvaluationSuiteTest` 200 cases) | VERIFIED |
| Visual & Accessibility Verification | `:app:verifyRoborazziDebug` (Light/Dark `vocab_flashcard` & `home` inspected) + `UiAndAccessibilityTest` (`>=48dp` targets) | VERIFIED |
| Lint & R8 Release APK | `:app:lintDebug` (`0` errors, `82` warnings), `assembleDebug` (`209.61 MB`), `assembleRelease` (`189.74 MB`), `aapt2` (`0` `INTERNET`) | VERIFIED |
| Physical Device QA (`SM-G988B`, `RRCN3008VYE`) | `:app:connectedDebugAndroidTest` `6/6` (v1->v3 migration) + `mobile-mcp` walkthrough + `0` `logcat` crashes | VERIFIED |
