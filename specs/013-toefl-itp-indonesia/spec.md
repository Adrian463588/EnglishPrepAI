# Spec 013 — TOEFL ITP Indonesia Unification

## Goal
Unify TOEFL ITP Level 1 mastery lessons, 140-item timed simulations, reproducible offline data pipeline, deterministic ETS-calibrated scoring (`310–677`), and distraction-free Jetpack Compose UX around Indonesian scholarship/career targets (`LPDP`, `BUMN`, `CPNS`) while preserving TOEFL iBT 2026, IELTS Academic, Room v2 migrations, and DevSecOps hardening.

## Requirements
- **ITP-01 (Specs & Governance)**: Align `PRD.md` and `specs/{toefl-itp-scoring,knowledge-base-schema,ux-flow-and-motion}.md` before code changes.
- **ITP-02 (Reproducible Pipeline)**: Implement `scripts/toefl_itp_pipeline/` (`pydantic` schemas, `crawl_sources.py` manifest, `pymupdf` OER PDF extractor, deterministic seed bundler, unit tests).
- **ITP-03 (Deterministic `:core:scoring`)**: Pure Kotlin JVM scoring module supporting Level 1/2 bounds, integer thirds aggregation, `RAW_ONLY`, `AUTHORIZED_FORM_TABLE`, `ESTIMATE_V1`, CEFR cutoffs, Indonesian target gaps, and exhaustive JUnit 5 verification.
- **ITP-04 (Goal Hub, Written Expression & Score Report UI)**: Target preset/custom sheet (`310–677`), readiness gauge driven strictly by real full 140-item scores, interactive inline `[A]..[D]` Written Expression underlines, `0.85x–1.25x` audio speeds, unofficial ITP Score Report card, `Ditandai` review filter, haptic/reduced-motion micro-interactions, and zero jargon.
- **ITP-05 (Verification)**: JUnit 5 (`:core:scoring:test`, `:core:model:test`), Python `unittest`, Compose UI + Roborazzi tests, Lint, Debug & R8 Release APK checks (`aapt2`), `devsecops_scan.py`, and connected Android testing on `RRCN3008VYE`.
