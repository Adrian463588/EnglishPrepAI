# Spec 015 — Comprehensive Learning Platform, TOEFL ITP Ingestion & AI Eval

## Goal
Transform English Prep AI from a compact 3-exam study utility into a comprehensive 5-track TOEFL & IELTS learning platform covering 100% of every chapter and competency in `material_bank/TOEFLITP/`, interactive vocabulary/flashcards with spaced repetition, cross-session Mistake Notebook remediation, and a 200-case verified AI evaluation harness.

## Non-Negotiable Constraints
1. Preserve all working features, Room v1/v2 data via `MIGRATION_2_3`, deterministic `:core:scoring`, offline zero-`INTERNET` posture, and `AGENTS.md` Rule 8 (never bundle or redistribute copyrighted third-party PDFs/audio/test banks verbatim in Git or the APK).
2. Keep 5 top-level navigation tabs uncluttered; expose Vocabulary/Flashcards cleanly via `AppRoute.VocabFlashcards` from `Beranda` and `Materi`.
3. Use explicit requirement statuses only: `NOT_STARTED`, `IN_PROGRESS`, `IMPLEMENTED`, `VERIFIED`, `BLOCKED`.
