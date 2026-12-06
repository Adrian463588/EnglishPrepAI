# Acceptance record

Initial branch baseline 9dceab6. Sprint 016 records working IELTS learning, sample bank, Room v4 migration and seven device tests. Sprint 015 records vocabulary review and bounded tutor evaluation. Sprint 013 still lists independent educator review, the expanded ITP L1/L2 bank, licensed conversion tables and Switch Access. Sprint 014 still lists the real Gemma benchmark and independent evaluation. Carry these forward as open gates.

Reference evidence: learner-supplied App Details and official listings identify TOEFL Reading 4.0 (28), TOEFL Speaking Pro 4.3 (28), and TOEFL Writing 4.2 (26). ETS confirms the format taxonomy. Static inspection and full runtime parity require separate authorization and evidence.

Production signing: the remote Actions repository reported zero signing secrets. The last main check, GitHub run 47508978808, failed before the Android build because PyMuPDF was missing. A draft PR and an isolated debug candidate may be used to verify implementation while production qualification remains open.

## Verified in the development worktree

| Area | Evidence |
|---|---|
| Android bundled iBT | Five 120-item packs cover the eight targeted formats. Each has 20 Complete the Words, 15 Daily Life, 15 academic passage, 10 sentence building, 1 email, 1 discussion, 7 repeat, and 4 interview items. The other 47 per pack are Listening. |
| Rust and KMP | Windows Cargo format and Clippy passed. Two Rust tests passed. The KMP JVM target built, and the existing scoring suite passed 20 tests, including rejection fallback. Both Android native libraries have 16 KB-aligned ELF segments. |
| Content and hygiene | The clean Python CI environment passed 15 tests and skipped one confidential fixture. The fixture passed separately in the original worktree. The tracked-file DevSecOps scan passed. |
| Handset | Android 13, Galaxy S20 Ultra, isolated QA package replace-install from 1.2.0 to build version 1.5.0 (6). AndroidJUnitRunner passed 11 tests. Coverage includes all three targeted practice sections, three previous reading journeys, Room upgrades, and 241 native/Kotlin score comparisons. The QA APK has zero INTERNET permissions. |
| Visual evidence | Compare [published QA baseline](../../docs/screenshots/sprint-017/practice-v120.png), [task selector open](../../docs/screenshots/sprint-017/task-menu.png), and [selected task practice](../../docs/screenshots/sprint-017/task-practice.png). The compact FigCraft layouts are in [the editable design](../../design/IbtTaskPractice.figcraft). |

## Android regression and build artifacts

- Gradle passed 8 model, 20 scoring and 88 app JVM/Robolectric tests. The app suite includes task coverage across the actual assets and the long writing task option at 200% text. Roborazzi verification passed. Android Lint reported 0 errors and 83 warnings.
- Both APKs contain the Rust arm64-v8a and x86_64 libraries. The release artifact is non-debuggable, has no INTERNET permission, and produced an obfuscation map. The existing R8 reports Kotlin metadata compatibility warnings. Android's AGP release notes identify the newer bundled R8 supporting Kotlin 2.3. [Android Gradle Plugin 8.13 release notes](https://developer.android.com/build/releases/agp-8-13-0-release-notes)
- QA debug APK, 222,014,557 bytes, SHA-256 109A92EAF10433722069D700F982B5942DC3B67C4402DE3FEAAC1EBDFCD4970B.
- Unsigned R8 APK, 201,189,919 bytes, SHA-256 D74AA0D4FFE131277F44A30C809E40ED909EEE4EFDC8A927BA5ABA3CC4402588. Device regression used the isolated debug APK.
- Device snapshots also include [light mode](../../docs/screenshots/sprint-017/task-practice-light.png). Full TalkBack, Switch Access, tablet and comparative performance checks remain open.

## Release blockers

- A production signing identity and the four GitHub Actions signing secrets are absent from the remote release setup.
- Independent educator and provenance reviews, licensed ITP conversion tables, and the remaining ITP expansion targets stay open from earlier sprints. The [original authoring samples](content-review-draft.md) await review outside bundled assets.
- The isolated handset installation has no target Gemma model. The held-out on-device benchmark, memory and latency measurements, human feedback evaluation, and full accessibility/performance matrix remain open.
- Full third-party parity requires trusted distribution and separate authorization. One handset reference showed a mod-store prompt. See the [reference evidence](reference-evidence.md).
- Source application version remains 1.5.0 (code 6) while the production gates stay open. A minor release follows those gates. The latest GitHub release is [v1.2.0](https://github.com/Adrian463588/EnglishPrepAI/releases/tag/v1.2.0).
