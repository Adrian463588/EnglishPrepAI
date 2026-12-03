# TOEFL ITP Scoring Specification (`:core:scoring`)

Reference specification: ETS TOEFL ITP Test Content & Scoring (`https://www.ets.org/toefl/itp/scoring.html`). Official scores and institutional score reports are issued exclusively by ETS/authorized test centers; this module produces deterministic practice evaluation only.

## 1. Test Structure, Timing & Bounds

### Level 1 (Core Offline Simulation)
- **Section 1 — Listening Comprehension**: `50` items, `35:00` (`2100s`), scaled bounds `31..68`.
- **Section 2 — Structure & Written Expression**: `40` items (`15` Sentence Completion + `25` Error Identification), `25:00` (`1500s`), scaled bounds `31..68`.
- **Section 3 — Reading Comprehension**: `50` items (`5` passages), `55:00` (`3300s`), scaled bounds `31..67`.
- **Total Level 1**: `140` items, `115` minutes, total scaled range `310..677`.

### Level 2 (Contract Reserved for Future P1 Content)
- **Listening**: `30` items, `22:00`, scaled `20..50`.
- **Structure**: `25` items, `17:00`, scaled `20..50`.
- **Reading**: `40` items, `31:00`, scaled `20..50`.
- **Total Level 2**: `95` items, `70` minutes, total scaled range `200..500`.

## 2. Deterministic Integer Formulas
- **Invariant Check**: For every section `n > 0`, `rawCorrect in 0..n`, and `correct + wrong + unanswered == n`. Any out-of-range raw count, invalid option, or missing section throws/rejects full-score computation.
- **No Extrapolation**: Partial forms or section mini-quizzes never produce a `310..677` total scaled score (`totalScaled = null`).
- **Section Score Modes**:
  1. `RAW_ONLY`: Exact raw counts (`rawCorrect / rawTotal`) and percentages only; `totalScaled = null`.
  2. `AUTHORIZED_FORM_TABLE`: Looks up each raw count in an authorized form table (`0..n` complete keys, monotonic non-decreasing, within section scaled bounds, non-blank license & SHA-256 checksum).
  3. `ESTIMATE_V1` (Default internal linear practice baseline when no licensed ETS form table is attached):
     $$\text{scaled} = \text{lo} + \left\lfloor \frac{2 \times \text{raw} \times (\text{hi} - \text{lo}) + n}{2n} \right\rfloor$$
     using pure integer division (half-up rounding). Labeled explicitly in UI as non-official practice estimate (`ESTIMATE_V1`).
- **Total Score Aggregation (ETS Integer Thirds Rounding)**:
  $$\text{totalScaled} = \left\lfloor \frac{10 \times (S_L + S_S + S_R) + 1}{3} \right\rfloor$$
  Enforces `L1 min (31, 31, 31) -> 310` and `L1 max (68, 68, 67) -> 677`.

## 3. CEFR Alignment & Indonesian Target Benchmarks
- **CEFR Cutoffs**:
  - `< 343`: `Below A2`
  - `343..432`: `A2`
  - `433..542`: `B1`
  - `543..619`: `B2`
  - `620..677`: `C1`
- **Indonesian Target Presets**:
  - `LPDP_AFIRMASI`: `400`
  - `BUMN_CPNS`: `475`
  - `LPDP_MAGISTER_DN`: `500`
  - `LPDP_DOKTOR_DN`: `530`
  - `CUSTOM`: user-defined integer within `310..677`.
- **Target Gap**: `targetDelta = totalScaled - targetScore`.

## 4. Golden Verification Vectors
| Case | Input | Expected Result |
|---|---|---|
| L1 min | Scaled `(31, 31, 31)` | `310`, `Below A2` |
| L1 max | Scaled `(68, 68, 67)` | `677`, `C1` |
| L1 sample | Scaled `(52, 55, 54)` | `537`, `B1` |
| Round down third | Scaled `(50, 50, 51)` | `503`, `B1` |
| Round up third | Scaled `(50, 51, 51)` | `507`, `B1` |
| L2 min / max | Scaled `(20, 20, 20)` / `(50, 50, 50)` | `200` / `500` |
| Estimate V1 sample | Raw `(30/50, 25/40, 35/50)` | Scaled `(53, 54, 56)` -> `543`, `B2` |
| Partial session | Listening missing | `totalScaled = null` |
| Raw-only mode | `RAW_ONLY` | `totalScaled = null` |
| Invalid input | Raw `51` in Listening (`max 50`) | `IllegalArgumentException` |
