# TOEFL ITP Unified Knowledge Base & Persistence Schema

## 1. JSON Seed Bundle Contract (`app/src/main/assets/toefl_itp/`)
Produced deterministically by `scripts/toefl_itp_pipeline/build_seed_bundle.py` and validated by `pydantic` models in `scripts/toefl_itp_pipeline/schemas.py`.

### Logical Entities Linked Across Mastery Bank & Test Bank
- **`SourceManifestEntry`**: `source_id`, `title`, `url`, `content_type`, `license`, `rights_status` (`APPROVED_ORIGINAL`, `APPROVED_CC_BY`, `REFERENCE_ONLY`, `EXCLUDED_RESTRICTED`), `intended_use`.
- **`SkillTopic` / `ConceptCard` / `DrillItem` (Mastery Bank)**: Mapped to `CourseModuleEntity` (`course_modules`) and `CurriculumFtsEntity` (`curriculum_fts`). Each `SkillTopic` belongs to `ExamId.ITP_L1` and `ExamSection` (`LISTENING`, `STRUCTURE`, `READING`), carries bilingual objective/theory/worked examples/mistakes, and embeds `DrillItem` exercises with 4 distinct choices, valid key, and Indonesian explanation.
- **`ExamPack` / `ExamSection` / `AudioStimulus` / `ReadingPassage` / `Question` / `Explanation` (Test Bank)**: Mapped to `ContentPackEntity`, `PassageEntity`, `MediaAssetEntity`, `QuestionEntity`, and `QuestionOptionEntity` in `EnglishPrepDatabase` (`version = 2`).
- **Validation Invariants**:
  1. Every MCQ and `ERROR_IDENTIFICATION` item has 4 distinct non-blank options, exact match for `answer` in `options`, and non-empty `explanation`.
  2. Each bundled Level 1 form contains `140` items split `50` `LISTENING` / `40` `STRUCTURE` (`15` `CHOICE_SINGLE` + `25` `ERROR_IDENTIFICATION`) / `50` `READING`.
  3. Zero duplicate item IDs and zero near-duplicate prompt stems across packs.
  4. Every `audioAssetId` resolves to an existing bundled file under `app/src/main/assets/` with recorded SHA-256.
  5. Only allowlisted licenses (`Original`, `CC BY 4.0`, `CC BY-SA 4.0`, `Public Domain`) enter the seed bundle.

## 2. Room Persistence & DataStore Extensions
- **Room Database (`EnglishPrepDatabase` v2)**: Preserves all 18 entities including `strict_audio_plays` (`MIGRATION_1_2`) and `EvaluationEntity` (`evaluations`), where full 140-item ITP submissions store:
  - `rawCorrect`, `rawTotal`
  - `scaledScore` (section scaled integer for section rows; overall estimated `310–677` string for `OVERALL` row)
  - `officialEquivalent = false`
  - `estimateMethod` (`ESTIMATE_V1 ...`)
  - Historical rows remain immutable once submitted.
- **DataStore (`UserPreferencesRepository` / `UserSettings`)**:
  - Stores `itp_target_score` (default `500`, clamped `310..677`) and `itp_target_preset` (default `"LPDP_MAGISTER_DN"`).
