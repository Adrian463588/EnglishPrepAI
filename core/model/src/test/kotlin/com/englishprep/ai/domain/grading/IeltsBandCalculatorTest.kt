package com.englishprep.ai.domain.grading

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class IeltsBandCalculatorTest {

    @Test
    fun `roundOfficialBand applies IELTS half-band rounding rules`() {
        assertEquals(6.5, IeltsBandCalculator.roundOfficialBand(6.25))
        assertEquals(7.0, IeltsBandCalculator.roundOfficialBand(6.75))
        assertEquals(6.0, IeltsBandCalculator.roundOfficialBand(6.125))
        assertEquals(9.0, IeltsBandCalculator.roundOfficialBand(8.875))
    }

    @Test
    fun `overallBand rounds four-skill average accurately`() {
        // (6.5 + 6.5 + 6.0 + 7.0) = 26.0 / 4 = 6.5
        assertEquals(6.5, IeltsBandCalculator.overallBand(6.5, 6.5, 6.0, 7.0))
        // (7.0 + 7.5 + 6.5 + 6.0) = 27.0 / 4 = 6.75 -> 7.0
        assertEquals(7.0, IeltsBandCalculator.overallBand(7.0, 7.5, 6.5, 6.0))
        // (6.0 + 6.5 + 6.0 + 6.5) = 25.0 / 4 = 6.25 -> 6.5
        assertEquals(6.5, IeltsBandCalculator.overallBand(6.0, 6.5, 6.0, 6.5))
    }

    @Test
    fun `raw40 tables map listening academic and general reading boundaries cleanly`() {
        assertEquals(9.0, IeltsBandCalculator.listeningRawToBand(39))
        assertEquals(7.0, IeltsBandCalculator.listeningRawToBand(30))
        assertEquals(7.0, IeltsBandCalculator.academicReadingRawToBand(30))
        assertEquals(6.0, IeltsBandCalculator.academicReadingRawToBand(23))
        assertEquals(7.0, IeltsBandCalculator.generalReadingRawToBand(34))
        assertEquals(5.0, IeltsBandCalculator.generalReadingRawToBand(23))
        assertEquals(0.0, IeltsBandCalculator.listeningRawToBand(0))
    }
}
