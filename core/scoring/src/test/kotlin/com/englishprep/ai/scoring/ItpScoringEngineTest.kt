package com.englishprep.ai.scoring

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class ItpScoringEngineTest {

    private val engine = ItpScoringEngine()

    @Test
    fun keepsExistingEstimateWhenNativeSectionScoreIsUnavailableOrOutOfRange() {
        val listening = ItpSectionRawInput(ItpSectionType.LISTENING, 30, 20, 0)
        val structure = ItpSectionRawInput(ItpSectionType.STRUCTURE, 25, 15, 0)
        val reading = ItpSectionRawInput(ItpSectionType.READING, 35, 15, 0)
        val expected = engine.scoreFullForm(listening = listening, structure = structure, reading = reading)
        var calls = 0
        val withUnavailable = ItpScoringEngine {
            calls += 1
            if (calls == 1) null else Int.MAX_VALUE
        }
        assertEquals(expected, withUnavailable.scoreFullForm(listening = listening, structure = structure, reading = reading))
        assertEquals(3, calls)
    }

    @ParameterizedTest
    @CsvSource(
        "31, 31, 31, 310",
        "68, 68, 67, 677",
        "52, 55, 54, 537",
        "50, 50, 51, 503",
        "50, 51, 51, 507",
        "20, 20, 20, 200",
        "50, 50, 50, 500",
    )
    fun aggregateGoldenVectorsMatchEtsRounding(l: Int, s: Int, r: Int, expected: Int) {
        assertEquals(expected, ItpConversionTable.aggregateTotal(l, s, r))
    }

    @Test
    fun estimateV1SampleAndExtremesMatchSpec() {
        val report = engine.scoreFullForm(
            listening = ItpSectionRawInput(ItpSectionType.LISTENING, 30, 20, 0),
            structure = ItpSectionRawInput(ItpSectionType.STRUCTURE, 25, 15, 0),
            reading = ItpSectionRawInput(ItpSectionType.READING, 35, 15, 0),
            targetScore = 500,
        )
        assertEquals(53, report.sections.getValue(ItpSectionType.LISTENING).scaledScore)
        assertEquals(54, report.sections.getValue(ItpSectionType.STRUCTURE).scaledScore)
        assertEquals(56, report.sections.getValue(ItpSectionType.READING).scaledScore)
        assertEquals(543, report.totalScaled)
        assertEquals(CefrLevel.B2, report.cefrLevel)
        assertEquals(43, report.targetDelta)
        assertTrue(report.meetsTarget)
        assertFalse(report.officialEquivalent)

        val minReport = engine.scoreFullForm(
            listening = ItpSectionRawInput(ItpSectionType.LISTENING, 0, 50, 0),
            structure = ItpSectionRawInput(ItpSectionType.STRUCTURE, 0, 40, 0),
            reading = ItpSectionRawInput(ItpSectionType.READING, 0, 50, 0),
            targetScore = 500,
        )
        assertEquals(310, minReport.totalScaled)
        assertEquals(-190, minReport.targetDelta)
        assertFalse(minReport.meetsTarget)

        val maxReport = engine.scoreFullForm(
            listening = ItpSectionRawInput(ItpSectionType.LISTENING, 50, 0, 0),
            structure = ItpSectionRawInput(ItpSectionType.STRUCTURE, 40, 0, 0),
            reading = ItpSectionRawInput(ItpSectionType.READING, 50, 0, 0),
            targetScore = 530,
        )
        assertEquals(677, maxReport.totalScaled)
        assertEquals(CefrLevel.C1, maxReport.cefrLevel)
        assertEquals(147, maxReport.targetDelta)
    }

    @Test
    fun exhaustiveLevel1AndLevel2CombinationsAreMonotonicAndInBounds() {
        val l1L = (0..50).map {
            ItpConversionTable.estimateSectionScaled(it, 50, 31, 68)
        }
        val l1S = (0..40).map {
            ItpConversionTable.estimateSectionScaled(it, 40, 31, 68)
        }
        val l1R = (0..50).map {
            ItpConversionTable.estimateSectionScaled(it, 50, 31, 67)
        }
        assertTrue(l1L.zipWithNext().all { (a, b) -> a <= b })
        assertTrue(l1S.zipWithNext().all { (a, b) -> a <= b })
        assertTrue(l1R.zipWithNext().all { (a, b) -> a <= b })

        // Verify all 51 * 41 * 51 = 106,641 Level 1 combinations stay in 310..677
        for (l in l1L) {
            for (s in l1S) {
                for (r in l1R) {
                    val total = ItpConversionTable.aggregateTotal(l, s, r)
                    assertTrue(total in 310..677)
                }
            }
        }

        val l2L = (0..30).map { ItpConversionTable.estimateSectionScaled(it, 30, 20, 50) }
        val l2S = (0..25).map { ItpConversionTable.estimateSectionScaled(it, 25, 20, 50) }
        val l2R = (0..40).map { ItpConversionTable.estimateSectionScaled(it, 40, 20, 50) }
        // Verify all 31 * 26 * 41 = 33,046 Level 2 combinations stay in 200..500
        for (l in l2L) {
            for (s in l2S) {
                for (r in l2R) {
                    val total = ItpConversionTable.aggregateTotal(l, s, r)
                    assertTrue(total in 200..500)
                }
            }
        }
    }

    @ParameterizedTest
    @CsvSource(
        "342, BELOW_A2",
        "343, A2",
        "432, A2",
        "433, B1",
        "542, B1",
        "543, B2",
        "619, B2",
        "620, C1",
    )
    fun cefrCutoffsMatchSpecification(score: Int, expectedCefr: CefrLevel) {
        assertEquals(expectedCefr, ItpConversionTable.cefrForLevel1Score(score))
    }

    @Test
    fun partialSessionsAndRawOnlyPolicyDoNotFabricateScaledScores() {
        assertNull(
            engine.scoreSessionIfComplete(
                listening = ItpSectionRawInput(ItpSectionType.LISTENING, 4, 0, 0),
                structure = null,
                reading = ItpSectionRawInput(ItpSectionType.READING, 4, 0, 0),
            ),
        )
        val rawOnly = engine.scoreFullForm(
            mode = ItpScoringMode.RAW_ONLY,
            listening = ItpSectionRawInput(ItpSectionType.LISTENING, 30, 20, 0),
            structure = ItpSectionRawInput(ItpSectionType.STRUCTURE, 25, 15, 0),
            reading = ItpSectionRawInput(ItpSectionType.READING, 35, 15, 0),
        )
        assertNull(rawOnly.totalScaled)
        assertNull(rawOnly.cefrLevel)
    }

    @Test
    fun invalidSectionCountsAndNonMonotonicTablesAreRejected() {
        assertThrows(IllegalArgumentException::class.java) {
            engine.scoreFullForm(
                listening = ItpSectionRawInput(ItpSectionType.LISTENING, 51, 0, 0),
                structure = ItpSectionRawInput(ItpSectionType.STRUCTURE, 20, 20, 0),
                reading = ItpSectionRawInput(ItpSectionType.READING, 20, 30, 0),
            )
        }
        assertThrows(IllegalArgumentException::class.java) {
            AuthorizedFormTable(
                formId = "SYNTH-BAD",
                level = ItpLevel.LEVEL_1,
                license = "Test Fixture Only",
                sha256 = "abc123",
                listeningMap = (0..50).associateWith { if (it == 10) 30 else 31 + it / 2 },
                structureMap = (0..40).associateWith { 31 + it / 2 },
                readingMap = (0..50).associateWith { 31 + it / 2 },
            )
        }
    }
}
