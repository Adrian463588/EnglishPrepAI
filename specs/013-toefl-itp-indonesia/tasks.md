# Tasks 013 — TOEFL ITP Indonesia

- [x] Gate 0: Overhaul `PRD.md` and write `specs/toefl-itp-scoring.md`, `specs/knowledge-base-schema.md`, `specs/ux-flow-and-motion.md`, and `specs/013-toefl-itp-indonesia/*`.
- [x] Checkpoint 2: Build and test `scripts/toefl_itp_pipeline/` (`sources_manifest.json`, `pymupdf` OER extractor, `pydantic` validation, deterministic `app/src/main/assets/toefl_itp/` seed bundle).
- [x] Checkpoint 3: Create `:core:scoring` JVM module, pass exhaustive JUnit 5 scoring tests, persist ITP target in DataStore, and wire full 140-item scoring in `ExamViewModel`.
- [x] Checkpoint 4: Implement Goal & Readiness Hub, inline tappable `[A]..[D]` Written Expression, `1.15x` audio option, ITP Score Report + `Ditandai` filter, Compose UI tests, and Roborazzi snapshot checks.
- [x] Checkpoint 5: Run full Python/Gradle/Lint/R8/`aapt2`/DevSecOps/connected Android (`SM-G988B`) verification suite, update acceptance docs/README/CHANGELOG, and commit locally.
- [ ] External / Content Release Gates (`BLOCKED_EXTERNAL`): Expand bundled 5 Level 1 forms (700 items) to 10 disjoint reviewed forms + 1,600 mastery items, add licensed ETS conversion tables, add P1 Level 2 content (3x95 items), complete independent human educator psychometric review, and execute standalone physical Switch Access audit.
