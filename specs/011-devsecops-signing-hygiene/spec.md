# Spec 011: DevSecOps Signing Hygiene & Generic Password Remediation

- **Status**: Approved for Implementation (`2026-11-26`)
- **Authoritative Sources**: `AGENTS.md`, `specs/005-devsecops-r8-hardening/spec.md`, `specs/010-devsecops-ci-hardening-release/spec.md`
- **Triggering Incident**: Internal Secret Monitoring / GitGuardian Alert `#40142167` (`Generic Password`, High severity, commit `0442d5a`, `app/build.gradle.kts` line 54 `keyPassword = keyPass`, `Validity: No checker`).

## 1. Incident Assessment & Root Cause
1. **Verified Impact Audit**: Inspection of `0442d5a:app/build.gradle.kts` and full commit history (`git log --all --stat -- "*.jks" "*.keystore" "*.p12" "*keystore.properties" "*local.properties"`) confirms **zero real passwords, private keys, or keystore binaries** were ever committed. Line 54 assigned a local Kotlin variable `keyPass` loaded from an untracked, `.gitignore`d `keystore.properties` file.
2. **Static Scanner Trigger**: Lexical generic-password detectors flag assignments of the form `keyPassword = <short_identifier>` (`keyPass`) or plaintext credential variables in build scripts because they do not resolve the indirect property binding statically.
3. **Architecture Gap**: `app/build.gradle.kts` only read release signing credentials from local `keystore.properties` (lacking CI environment-variable precedence `ANDROID_KEYSTORE_*`), duplicated `keystoreProps` / `gradleProperty` / `getenv` fallback logic for `expectedReleaseSha256`, and `android-devsecops.yml` lacked an explicit generic-password literal/bare-identifier scanner for Gradle, Kotlin, YAML, and script files.

## 2. Requirements
1. **`FR-SEC-01` (Root-Cause Signing Refactor)**:
   - Extract a single shared helper `resolveConfigValue(...)` in `app/build.gradle.kts` with priority order: CI environment variable -> Gradle property -> untracked `keystore.properties`.
   - Support environment-first release signing (`ANDROID_KEYSTORE_PATH`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, `ANDROID_KEY_PASSWORD`) cleanly without bare `*Pass` identifier assignments in `signingConfigs`, and validate `resolvedFile.isFile`.
   - Ensure release builds remain unsigned if complete signing inputs are unavailable (never falling back to `debug.keystore`).
2. **`FR-SEC-02` (Scanner Policy Without Blind Spots)**:
   - Add `.gitguardian.yml` (`version: 2`, `secret.show_secrets: false`) without disabling the `Generic Password` detector or excluding `app/build.gradle.kts`.
   - Clean up placeholder password tokens in `README.md` (`YOUR_STORE_PASSWORD` -> env var / descriptive documentation).
3. **`FR-SEC-03` (Unified Offline DevSecOps Scanner & CI Gate)**:
   - Extract shared deterministic scanner `tools/devsecops_scan.py` checking tracked files for high-confidence provider secrets, bearer headers, private key blocks, hardcoded literal or bare-identifier password assignments (`storePassword`/`keyPassword`), untracked signing artifacts, manifest hardening (`0` `INTERNET`, `allowBackup=false`, `usesCleartextTraffic=false`), R8 settings, and ML/PDF git hygiene.
   - Invoke `python tools/devsecops_scan.py` directly from `.github/workflows/android-devsecops.yml` and local verification so CI and local checks stay strictly DRY.
4. **`FR-SEC-04` (Transparent Historical Incident Closure)**:
   - Document verified blast-radius proof (`0` real credentials in git history, no destructive history rewrite breaking release tags `v1.0.0`..`v1.2.0`) and clear instruction for closing historical dashboard incident `#40142167` as False Positive after pushing HEAD fix.
