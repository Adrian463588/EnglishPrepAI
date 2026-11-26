# Acceptance Criteria (`specs/011-devsecops-signing-hygiene/acceptance.md`)

All checks remain `[ ]` until observed passing after the final code edit:

- [x] **AC-01 (Blast Radius & History Audit)**: Confirmed zero keystores, `.properties` credential files, or real passwords ever committed in Git history (`0442d5a` verified false positive `keyPass = keystoreProps.getProperty("keyPassword")`).
- [x] **AC-02 (Build & Signing Refactor)**: `app/build.gradle.kts` resolves release signing via environment variables (`ANDROID_KEYSTORE_*`), Gradle properties, or untracked `keystore.properties` using shared helpers with zero bare `storePass`/`keyPass` variable assignments, and compiles R8 `assembleRelease` cleanly without signing debug keys onto release APKs.
- [x] **AC-03 (Unified DevSecOps Gate)**: `python tools/devsecops_scan.py` passes with 0 alerts locally and inside `.github/workflows/android-devsecops.yml`, detecting any future hardcoded password assignments in `.gradle`, `.kts`, `.kt`, `.py`, or `.yml`.
- [x] **AC-04 (Test, Lint & Binary Gate)**: `.\gradlew.bat testDebugUnitTest lintDebug assembleRelease --console=plain` passes (`48/48` tests green, `0` skipped, `0` lint errors) and `aapt2` verifies `0` `INTERNET` and `0` `application-debuggable` on release APK.
- [ ] **AC-05 (Git Merge & CI Push)**: Pending branch commit, merge into `main`, push to `origin main`, and GitHub Actions `Android DevSecOps Gate` pass.
