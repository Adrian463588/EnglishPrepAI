# BMAD Review: DevSecOps Signing Hygiene & Alert #40142167 (`docs/reviews/bmad-devsecops-signing.md`)

- **Trigger**: Secret monitoring incident `#40142167` (`Generic Password`, High, commit `0442d5a`, `app/build.gradle.kts:54`).

## Product & Security Analyst
- Audited `0442d5a` and full commit history: no real password, key material, or `keystore.properties` ever entered Git (`git log --all` confirmed empty). `keyPass` was an internal Kotlin variable reading `keystoreProps.getProperty("keyPassword")` on developer machines only.
- Decision: Do **not** rewrite public `main` git history (would invalidate existing release tags `v1.0.0`..`v1.2.0` and checksums for a verified non-secret identifier); instead fix `HEAD`, upgrade CI guardrails, and guide dashboard closure (`Ignore > False positive`) for `#40142167`.

## Software Architect
- Eliminated duplicate property/env resolution logic between `expectedReleaseSha256` and `signingConfigs` by extracting shared Gradle helpers (`resolveReleaseConfig`, `loadReleaseSigningValues`) with explicit priority: CI environment variables (`ANDROID_KEYSTORE_*`) -> Gradle properties -> local `keystore.properties`.
- Eliminated bare `storePass`/`keyPass` identifier assignments and switched existence check from `exists()` to `isFile` for strict path safety.

## DevSecOps Engineer
- Kept `.gitguardian.yml` free of detector disabling (`Generic Password` stays active on source/build files) while setting `secret.show_secrets: false` to prevent credential echoes in CI logs.
- Extracted `tools/devsecops_scan.py` so the exact same scanner runs in local QA and `.github/workflows/android-devsecops.yml`, including regression detection for bare/literal Gradle signing password assignments.

## QA Engineer
- Verify zero regressions across `SecurityHardeningTest`, `UiAndAccessibilityTest`, `lintDebug`, R8 `assembleRelease` (`aapt2`), README dash/signature checks, branch merge into `main`, and live GitHub Actions workflow execution.
