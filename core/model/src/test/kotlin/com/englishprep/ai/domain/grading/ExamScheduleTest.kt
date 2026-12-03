package com.englishprep.ai.domain.grading

import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ExamSection
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class ExamScheduleTest {
    @Test fun itpUsesFixedSectionBoundariesOnlyForOrderedFullForms() {
        val sections = List(50) { ExamSection.LISTENING } +
            List(40) { ExamSection.STRUCTURE } + List(50) { ExamSection.READING }
        val windows = ExamSchedule.forForm(ExamId.ITP_L1, sections)!!
        assertEquals(35 * 60_000L, windows[0].endMs)
        assertEquals(50..89, windows[1].questions)
        assertEquals(60 * 60_000L, windows[2].startMs)
        assertEquals(115 * 60_000L, windows[2].endMs)
        assertNull(ExamSchedule.forForm(ExamId.ITP_L1, sections.dropLast(1)))
        assertNull(ExamSchedule.forForm(ExamId.ITP_L1, sections.reversed()))
    }

    @Test fun timerUsesCheckpointAndHandlesClockChangesOnRestore() {
        assertEquals(14_000L, ExamSchedule.restoreElapsed(10_000, 5_000, 9_000))
        assertEquals(10_000L, ExamSchedule.restoreElapsed(10_000, 5_000, 4_000))
    }
}
