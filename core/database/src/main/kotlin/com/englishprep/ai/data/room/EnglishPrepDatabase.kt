package com.englishprep.ai.data.room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        ExamProfileEntity::class,
        CourseModuleEntity::class,
        CurriculumFtsEntity::class,
        ContentPackEntity::class,
        PassageEntity::class,
        MediaAssetEntity::class,
        QuestionEntity::class,
        QuestionOptionEntity::class,
        ExamSessionEntity::class,
        StrictAudioPlayEntity::class,
        UserAnswerEntity::class,
        EvaluationEntity::class,
        StudyProgressEntity::class,
        ChatThreadEntity::class,
        ChatMessageEntity::class,
        ModelInstallEntity::class,
        SpeechRecordingEntity::class,
        ImportJobEntity::class,
        VocabReviewEntity::class,
    ],
    version = 4,
    exportSchema = true,
)
abstract class EnglishPrepDatabase : RoomDatabase() {
    abstract fun catalogDao(): CatalogDao
    abstract fun sessionDao(): SessionDao
    abstract fun chatAndModelDao(): ChatAndModelDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS strict_audio_plays (
                        sessionId TEXT NOT NULL,
                        assetId TEXT NOT NULL,
                        PRIMARY KEY (sessionId, assetId),
                        FOREIGN KEY (sessionId) REFERENCES exam_sessions(id) ON UPDATE NO ACTION ON DELETE CASCADE
                    )
                    """.trimIndent(),
                )
            }
        }

        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS vocab_reviews (
                        entryId TEXT NOT NULL,
                        intervalDays INTEGER NOT NULL,
                        easeFactor REAL NOT NULL,
                        repetitions INTEGER NOT NULL,
                        lapses INTEGER NOT NULL,
                        lastReviewedAt INTEGER NOT NULL,
                        nextReviewAt INTEGER NOT NULL,
                        PRIMARY KEY (entryId)
                    )
                    """.trimIndent(),
                )
            }
        }

        val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE vocab_reviews ADD COLUMN isFavorite INTEGER NOT NULL DEFAULT 0",
                )
            }
        }
    }
}
