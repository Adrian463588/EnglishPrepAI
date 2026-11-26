# Tasks: DevSecOps Signing Hygiene (`specs/011-devsecops-signing-hygiene/tasks.md`)

- [x] **SEC-01**: Audit historical commit `0442d5a`, `.gitignore`, signing history, and `Secret Scanning` alerts (`gh api`).
- [x] **SEC-02**: Refactor `app/build.gradle.kts` with shared `resolveReleaseConfig` + `loadReleaseSigningValues` supporting env vars -> Gradle properties -> `keystore.properties` (`resolvedFile.isFile`, zero `storePass`/`keyPass` bare assignments).
- [x] **SEC-03**: Extract `tools/devsecops_scan.py` with provider secret patterns + Gradle/Kotlin/YAML hardcoded/bare-identifier password detection + manifest/R8/ML checks, and wire into `.github/workflows/android-devsecops.yml`.
- [x] **SEC-04**: Add safe `.gitguardian.yml` (`secret.show_secrets: false`, zero blind ignores), clean `README.md` signing docs, add domain security test in `SecurityHardeningTest.kt`, and update `CHANGELOG.md` / QA docs.
- [x] **SEC-05**: Run local `tools/devsecops_scan.py`, `testDebugUnitTest` (`48/48`), `lintDebug` (`0` errors), `assembleRelease`, and `aapt2` verification on fix branch.
- [ ] **SEC-06**: Commit on `fix/011-devsecops-signing-hygiene`, merge `--no-ff` into `main`, push `origin main`, and confirm GitHub Actions CI passes green.
