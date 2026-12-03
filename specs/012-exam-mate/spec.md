# 012 — Exam Mate

The product requirements and Gherkin acceptance are in [PRD](../../PRD.md#sprint-012--exam-mate). Use EX-01, EX-03–10 as the sprint traceability keys. Represent the three active editions as stable IDs with versioned section rules. Index supplemental materials separately from full forms and preserve existing session identifiers.

## Ingestion contract

QuALITY v1.0.1 uses one JSONL row per article and four choices per question. Select complete nonfiction articles and individual question IDs through a local review manifest. Require visible source attribution, original answer label, independent explanation, target exam, and a content fingerprint. Filter before materializing a pack. Published output must use the existing Room pack contract, and must use `SAMPLE` status. The local starter draft can be validated during staging.

## Timing and diagnostic contracts

Use section timing only for forms whose item order and quotas match the selected fixed-form blueprint. Keep the compatible whole-form deadline for existing attempts and forms without a matching blueprint. Require a deliberate section transition or timeout. For subjective tasks, retain handwritten/dictated answers and private audio locally through existing adapters, with separate descriptive review.
