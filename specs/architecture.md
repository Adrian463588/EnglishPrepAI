# Exam Mate architecture

The app retains its application ID, Room database name, pack/question IDs, type-safe routes, and Hilt composition root. Gradle libraries use the existing package and class names where possible. Move sources once and keep their behavior covered by the existing app test suite.

| Library | Ownership and dependencies |
|---|---|
| `:core:model` | Pure models, engine interfaces, grading and security primitives. Kotlin serialization, coroutines and injection annotations only. |
| `:core:database` | Room entities, DAOs, migrations and asset seeder. Depends on model. Exports Room schemas. |
| `:core:data` | Repository contracts and implementations, preferences, offline tutor and import adapters. Depends on database and model. |
| `:core:media` | Media3, local speech playback, recording and transcription. Depends on model. |
| `:core:designsystem` | Material 3 theme and reusable Compose UI. Depends on model. |
| `:feature:home`, `:feature:exam`, `:feature:review` | Route/ViewModel and state-rendering screens. Depend on core libraries only. |
| `:app` | Navigation, Hilt bindings and remaining routes. Owns bundled assets and feature assembly. |

Existing attempt IDs and persisted exam IDs remain readable. Asset seed packs map to the existing Room exam profile → pack → passage/audio → question → options tree. Writing and speaking rubric criteria live with response schema. The offline ingestion script consumes pinned local data, validates source selection, and produces deterministic pack manifests with SHA-256 hashes. Source IDs encode the original item identity. Seeded supplemental packs use distinct immutable IDs and practice-only status. Room migration 1 → 2 adds a per-attempt audio history table. Course, progress and answer data use the existing database.

Runner state is loading → active → submitting → submitted, with recoverable load or save failure. Practice permits navigation and immediate checks. Fixed-form timing uses monotonic time in process and a persisted checkpoint with a wall-time fallback on restart. A manual section transition forfeits unused time in that section. Strict sessions lock earlier sections once advanced. Persisted answers remain authoritative on restoration. Session checkpoint updates affect active records only. Submission writes final status and evaluations transactionally. Objective grading is pure Kotlin. An incomplete response or missing recording is separate from objective wrong answers.
