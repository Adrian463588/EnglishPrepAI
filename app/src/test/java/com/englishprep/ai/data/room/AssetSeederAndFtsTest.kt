package com.englishprep.ai.data.room

import android.app.Application
import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.englishprep.ai.data.repository.ExamCatalogRepositoryImpl
import com.englishprep.ai.domain.grading.PackIntegrityValidator
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.PackStatus
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.time.Duration.Companion.minutes
import kotlinx.serialization.json.Json
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(application = Application::class)
class AssetSeederAndFtsTest {

    private lateinit var db: EnglishPrepDatabase
    private lateinit var seeder: AssetSeeder
    private lateinit var catalogRepo: ExamCatalogRepositoryImpl

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }
        db = Room.inMemoryDatabaseBuilder(context, EnglishPrepDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        seeder = AssetSeeder(context, db.catalogDao(), json)
        catalogRepo = ExamCatalogRepositoryImpl(db.catalogDao(), json, context)
    }

    @After
    fun teardown() {
        db.close()
    }

    @Test
    fun `seeds all 5 exams 70 modules 18 full ready packs vocab bank and FTS index offline`() = runTest(timeout = 3.minutes) {
        seeder.seedIfNeeded()

        assertEquals(5, ExamId.entries.size)
        val expectedModuleCounts = mapOf(
            ExamId.ITP_L1 to 36,
            ExamId.ITP_L2 to 6,
            ExamId.IBT_2026 to 10,
            ExamId.IELTS_ACADEMIC to 16,
            ExamId.IELTS_GENERAL to 14,
        )
        val expectedReadyPackCount = mapOf(
            ExamId.ITP_L1 to 6,
            ExamId.ITP_L2 to 1,
            ExamId.IBT_2026 to 5,
            ExamId.IELTS_ACADEMIC to 5,
            ExamId.IELTS_GENERAL to 2,
        )
        val expectedPackSize = mapOf(
            ExamId.ITP_L1 to 140,
            ExamId.ITP_L2 to 95,
            ExamId.IBT_2026 to 120,
            ExamId.IELTS_ACADEMIC to 85,
            ExamId.IELTS_GENERAL to 85,
        )
        var totalModules = 0
        var totalReadyPacks = 0
        var totalQuestions = 0
        for (exam in ExamId.entries) {
            val modules = catalogRepo.observeModules(exam).first()
            val packs = catalogRepo.observePacks(exam).first()
            assertEquals("Unexpected modules for $exam", expectedModuleCounts.getValue(exam), modules.size)
            totalModules += modules.size

            val supplemental = packs.filter { it.isSupplementalReading }
            if (exam in setOf(ExamId.ITP_L1, ExamId.IBT_2026, ExamId.IELTS_ACADEMIC)) {
                assertEquals(1, supplemental.size)
                assertEquals(PackStatus.SAMPLE, supplemental.single().status)
                val readingQuestions = catalogRepo.loadPackBundle(supplemental.single().packId)!!.questions
                assertEquals(4, readingQuestions.size)
                assertTrue(readingQuestions.all { it.answer in it.options })
                assertTrue(supplemental.single().provenance.contains("CC BY 4.0"))
            }

            val readyPacks = packs.filterNot { it.isSupplementalReading }
            assertEquals("Unexpected READY packs for $exam", expectedReadyPackCount.getValue(exam), readyPacks.size)
            totalReadyPacks += readyPacks.size
            val expectedCount = expectedPackSize.getValue(exam)
            readyPacks.forEach { pack ->
                assertEquals(PackStatus.READY, pack.status)
                assertEquals(expectedCount, pack.availableCount)
                val bundle = catalogRepo.loadPackBundle(pack.packId)!!
                assertEquals(expectedCount, bundle.questions.size)
                totalQuestions += bundle.questions.size
                val issues = PackIntegrityValidator.validateBundle(bundle)
                assertTrue("Pack ${pack.packId} failed validation: $issues", issues.isEmpty())
            }
        }
        assertEquals(82, totalModules)
        assertEquals(19, totalReadyPacks)
        assertEquals(2130, totalQuestions)

        val vocabBank = catalogRepo.loadVocabBank()
        assertTrue("Expected at least 260 vocab entries, got ${vocabBank.size}", vocabBank.size >= 260)
        assertTrue(vocabBank.any { it.category == com.englishprep.ai.domain.models.VocabCategory.SLANG })
        val vocabHits = catalogRepo.searchLocalCurriculum(ExamId.ITP_L1, "midnight oil", limit = 5)
        assertTrue("FTS should index vocab bank entries like 'midnight oil'", vocabHits.isNotEmpty())

        val sampleBank = catalogRepo.loadSampleBank()
        assertTrue("Expected at least 54 sample bank entries, got ${sampleBank.size}", sampleBank.size >= 54)
        val sampleHits = catalogRepo.searchLocalCurriculum(null, "light rail transit", limit = 5)
        assertTrue("FTS should index sample bank entries", sampleHits.isNotEmpty())

        val badPack = catalogRepo.loadPackBundle("ITP-L1-01")!!
        val brokenBundle = badPack.copy(
            pack = badPack.pack.copy(status = PackStatus.READY),
            questions = badPack.questions + badPack.questions.first(),
        )
        val detected = PackIntegrityValidator.validateBundle(brokenBundle)
        assertTrue("Validator must catch duplicate IDs and false READY status", detected.isNotEmpty())

        val materialEntries = catalogRepo.getMaterialBankEntries(ExamId.ITP_L1)
        assertTrue("Expected offline OER & public reference material bank entries", materialEntries.isNotEmpty())

        val ragHits = catalogRepo.searchLocalCurriculum(ExamId.ITP_L1, "gerunds infinitives subject", limit = 5)
        assertTrue("FTS search should find offline curriculum/OER material bank hits", ragHits.isNotEmpty())

        val indonesianQueryHits = catalogRepo.searchLocalCurriculum(
            ExamId.IELTS_ACADEMIC,
            "Jelaskan konsep utama modul listening distractor",
            limit = 3,
        )
        assertTrue("FTS search should skip stopwords and find IELTS listening hits", indonesianQueryHits.isNotEmpty())

        // Simulate legacy 12-item SAMPLE DB install and confirm non-destructive full upgrade on next seed
        val downgraded = db.catalogDao().getPack("ITP-L1-01")!!.copy(availableCount = 12, status = PackStatus.SAMPLE.name)
        db.catalogDao().upsertPack(downgraded)
        seeder.seedIfNeeded()
        val upgradedPack = db.catalogDao().getPack("ITP-L1-01")!!
        assertEquals(140, upgradedPack.availableCount)
        assertEquals(PackStatus.READY.name, upgradedPack.status)
    }
}
