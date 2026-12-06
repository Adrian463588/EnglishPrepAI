# Sprint 017 — TOEFL iBT task practice and native scoring

Continuation from main at 9dceab6. The existing 600-item iBT bank and Exam Mate screen already support the eight Reading, Speaking and Writing formats. Sprint 017 makes those tasks directly selectable from a section without duplicating sessions, questions or media.

- **017-1 / EN02–EN04, EN07.** Given a TOEFL iBT section, when the learner selects a task type, a pack starts an offline practice session containing that type's existing questions in pack order. Whole-section, whole-pack and strict paths remain available. A pack without qualifying items shows an actionable error.
- **017-2 / EN08, EN13–EN14.** Given a complete ITP form, the Android scorer passes each bounded section estimate to native Rust through a versioned integer contract. Values match ESTIMATE_V1 exactly for both levels. An unavailable ABI or rejected response falls back to the existing Kotlin calculation. RAW_ONLY and authorized-table paths use their existing rules.
- **017-3 / EN10, EN15–EN16.** Keep the existing academic editorial theme. A plainly labelled task selector sits between section navigation and pack rows. Touch targets are at least 48dp, long task labels can wrap and selecting an option is keyboard and screen-reader discoverable.
- **017-4 / EN17.** Repair the existing CI's Python dependency setup. Ship only after the mandatory acceptance record confirms educator and rights review, on-device model and accessibility coverage, and valid production signing.

The attachments provide requirements and reference metadata. Original app content and source code are the implementation baseline. The three third-party listings and screenshots support task taxonomy and version identification. They do not grant permission for static inspection or content redistribution.
