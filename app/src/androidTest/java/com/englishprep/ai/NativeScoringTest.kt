package com.englishprep.ai

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.englishprep.ai.data.scoring.NativeItpSectionScorer
import com.englishprep.ai.exam.SectionScoreRequest
import com.englishprep.ai.scoring.ItpConversionTable
import com.englishprep.ai.scoring.ItpLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NativeScoringTest {
    @Test
    fun packagedRustMatchesKotlinForBothLevelsAndRejectsInvalidInput() {
        val native = NativeItpSectionScorer()
        for (level in ItpLevel.entries) {
            val sections = listOf(
                level.listeningCount to level.listeningRange,
                level.structureCount to level.structureRange,
                level.readingCount to level.readingRange,
            )
            for ((size, range) in sections) {
                for (raw in 0..size) {
                    val request = SectionScoreRequest(raw, size, range.first, range.last)
                    assertEquals(ItpConversionTable.estimateSectionScaled(raw, size, range.first, range.last), native.estimate(request))
                }
            }
        }
        assertNull(native.estimate(SectionScoreRequest(51, 50, 31, 68)))
    }
}
