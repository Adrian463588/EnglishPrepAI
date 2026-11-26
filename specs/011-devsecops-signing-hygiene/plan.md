# Plan: DevSecOps Signing Hygiene & Scanner Remediation (`specs/011-devsecops-signing-hygiene/plan.md`)

1. **Gradle Release Signing Refactor (`app/build.gradle.kts`)**:
   - Extract shared helper `resolveReleaseConfig(props, propertyName, envVarName)` and `loadReleaseSigningValues(props)` returning non-blank config values dynamically from `providers.environmentVariable(...)`, `providers.gradleProperty(...)`, and `Properties`.
   - Reuse `resolveReleaseConfig(...)` for both `expectedReleaseSha256` and `signingConfigs` (`storeFile`, `storePassword`, `keyAlias`, `keyPassword`), eliminating local variables `storePass` and `keyPass` and checking `resolvedFile.isFile`.
2. **Scanner Hygiene & Policy (`tools/devsecops_scan.py`, `.gitguardian.yml`, `.github/workflows/android-devsecops.yml`)**:
   - Create `tools/devsecops_scan.py` unifying secret-leak checks, generic hardcoded/bare-identifier signing password checks, `gradlew` `100755` check, manifest/R8 flags, and ML/material bank checks.
   - Add `.gitguardian.yml` (`version: 2`, `secret.show_secrets: false`) keeping full source scanning intact.
   - Update `.github/workflows/android-devsecops.yml` to run `python3 tools/devsecops_scan.py`.
3. **Domain Security Test & Docs (`SecurityHardeningTest.kt`, `README.md`, `CHANGELOG.md`, `docs/VERIFICATION_CHECKLIST.md`, `docs/qa/EPIC_STATUS.md`)**:
   - Add test coverage in `SecurityHardeningTest.kt` verifying empty/unconfigured release SHA-256 posture handling.
   - Update `README.md` signing section to document environment-first DevSecOps injection cleanly without dummy `=YOUR_..._PASSWORD` literals, while preserving `Dibuat oleh Adrian Syah Abidin` and dash rules.
4. **Verification, Git Merge & CI Confirmation**:
   - Run `python tools/devsecops_scan.py`, `.\gradlew.bat testDebugUnitTest lintDebug assembleRelease --console=plain`, and `aapt2` APK verification on branch `fix/011-devsecops-signing-hygiene`.
   - Commit on `fix/011-devsecops-signing-hygiene`, merge `--no-ff` into `main`, delete temporary branch, push `origin main`, and watch `Android DevSecOps Gate` pass green.
