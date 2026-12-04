package com.englishprep.ai

import androidx.room.testing.MigrationTestHelper
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.englishprep.ai.data.room.EnglishPrepDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ExamMateMigrationTest {
    @get:Rule val migration = MigrationTestHelper(
        InstrumentationRegistry.getInstrumentation(),
        EnglishPrepDatabase::class.java,
    )

    @Test fun upgradesSavedAttemptWithStrictAudioHistory() {
        val fileName = "exam-mate-migration.db"
        InstrumentationRegistry.getInstrumentation().targetContext.deleteDatabase(fileName)
        migration.createDatabase(fileName, 1).use { database ->
            database.execSQL(
                """
                INSERT INTO exam_sessions (id, examId, packId, mode, title, startAt, deadlineAt,
                lastSavedAt, state, elapsedMonotonicCheckpointMs, currentQuestionIndex, scorePolicyVersion)
                VALUES ('attempt', 'ITP_L1', 'ITP-L1-01', 'STRICT', 'ITP practice', 100, 1000,
                200, 'ACTIVE', 100, 1, 'v1.0-non-official')
                """.trimIndent(),
            )
        }
        migration.runMigrationsAndValidate(fileName, 2, true, EnglishPrepDatabase.MIGRATION_1_2).use { database ->
            database.query("SELECT currentQuestionIndex FROM exam_sessions WHERE id = 'attempt'").use {
                assertTrue(it.moveToFirst())
                assertEquals(1, it.getInt(0))
            }
            database.execSQL("INSERT INTO strict_audio_plays VALUES ('attempt', 'recording')")
            database.execSQL("INSERT OR IGNORE INTO strict_audio_plays VALUES ('attempt', 'recording')")
            database.query("SELECT COUNT(*) FROM strict_audio_plays").use {
                assertTrue(it.moveToFirst())
                assertEquals(1, it.getInt(0))
            }
        }
    }

    @Test
    fun upgradesDatabaseFromV1ToV3WithVocabReviewsAndPreservesSessions() {
        val fileName = "exam-mate-migration-v3.db"
        InstrumentationRegistry.getInstrumentation().targetContext.deleteDatabase(fileName)
        migration.createDatabase(fileName, 1).use { database ->
            database.execSQL(
                """
                INSERT INTO exam_sessions (id, examId, packId, mode, title, startAt, deadlineAt,
                lastSavedAt, state, elapsedMonotonicCheckpointMs, currentQuestionIndex, scorePolicyVersion)
                VALUES ('attempt-v3', 'ITP_L1', 'ITP-L1-01', 'PRACTICE', 'ITP practice', 100, 1000,
                200, 'SUBMITTED', 100, 5, 'v1.0-non-official')
                """.trimIndent(),
            )
        }
        migration.runMigrationsAndValidate(
            fileName,
            3,
            true,
            EnglishPrepDatabase.MIGRATION_1_2,
            EnglishPrepDatabase.MIGRATION_2_3,
        ).use { database ->
            database.query("SELECT currentQuestionIndex FROM exam_sessions WHERE id = 'attempt-v3'").use {
                assertTrue(it.moveToFirst())
                assertEquals(5, it.getInt(0))
            }
            database.execSQL(
                """
                INSERT INTO vocab_reviews (entryId, intervalDays, easeFactor, repetitions, lapses, lastReviewedAt, nextReviewAt)
                VALUES ('VOCAB-001', 6, 2.5, 2, 0, 1000, 519400000)
                """.trimIndent(),
            )
            database.query("SELECT intervalDays, repetitions FROM vocab_reviews WHERE entryId = 'VOCAB-001'").use {
                assertTrue(it.moveToFirst())
                assertEquals(6, it.getInt(0))
                assertEquals(2, it.getInt(1))
            }
        }
    }

    @Test
    fun upgradesDatabaseFromV1ToV4AddingFavoriteColumnAndPreservingSessions() {
        val fileName = "exam-mate-migration-v4.db"
        InstrumentationRegistry.getInstrumentation().targetContext.deleteDatabase(fileName)
        migration.createDatabase(fileName, 1).use { database ->
            database.execSQL(
                """
                INSERT INTO exam_sessions (id, examId, packId, mode, title, startAt, deadlineAt,
                lastSavedAt, state, elapsedMonotonicCheckpointMs, currentQuestionIndex, scorePolicyVersion)
                VALUES ('attempt-v4', 'IELTS_GENERAL', 'IELTS-G-02', 'PRACTICE', 'IELTS GT 2', 100, 1000,
                200, 'SUBMITTED', 100, 10, 'v1.0-non-official')
                """.trimIndent(),
            )
        }
        migration.runMigrationsAndValidate(
            fileName,
            4,
            true,
            EnglishPrepDatabase.MIGRATION_1_2,
            EnglishPrepDatabase.MIGRATION_2_3,
            EnglishPrepDatabase.MIGRATION_3_4,
        ).use { database ->
            database.query("SELECT currentQuestionIndex FROM exam_sessions WHERE id = 'attempt-v4'").use {
                assertTrue(it.moveToFirst())
                assertEquals(10, it.getInt(0))
            }
            database.execSQL(
                """
                INSERT INTO vocab_reviews (entryId, intervalDays, easeFactor, repetitions, lapses, lastReviewedAt, nextReviewAt)
                VALUES ('VOC-001', 1, 2.5, 1, 0, 1000, 87400000)
                """.trimIndent(),
            )
            database.query("SELECT isFavorite FROM vocab_reviews WHERE entryId = 'VOC-001'").use {
                assertTrue(it.moveToFirst())
                assertEquals(0, it.getInt(0))
            }
            database.execSQL("UPDATE vocab_reviews SET isFavorite = 1 WHERE entryId = 'VOC-001'")
            database.query("SELECT isFavorite FROM vocab_reviews WHERE entryId = 'VOC-001'").use {
                assertTrue(it.moveToFirst())
                assertEquals(1, it.getInt(0))
            }
        }
    }
}
