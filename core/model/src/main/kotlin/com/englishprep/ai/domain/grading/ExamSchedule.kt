package com.englishprep.ai.domain.grading

import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ExamSection

data class SectionWindow(val questions: IntRange, val startMs: Long, val endMs: Long)

/** Local fixed-form schedule. ETS iBT adaptive routing is outside this schedule. */
object ExamSchedule {
    const val SESSION_POLICY = "v2-section-timing"

    fun forForm(examId: ExamId, sections: List<ExamSection>): List<SectionWindow>? {
        val rules = when (examId) {
            ExamId.ITP_L1 -> listOf(
                Rule(ExamSection.LISTENING, 50, 35),
                Rule(ExamSection.STRUCTURE, 40, 25),
                Rule(ExamSection.READING, 50, 55),
            )
            ExamId.ITP_L2 -> listOf(
                Rule(ExamSection.LISTENING, 30, 22),
                Rule(ExamSection.STRUCTURE, 25, 17),
                Rule(ExamSection.READING, 40, 31),
            )
            ExamId.IBT_2026 -> listOf(
                Rule(ExamSection.READING, 50, 30),
                Rule(ExamSection.LISTENING, 47, 29),
                Rule(ExamSection.WRITING, 12, 23),
                Rule(ExamSection.SPEAKING, 11, 8),
            )
            ExamId.IELTS_ACADEMIC, ExamId.IELTS_GENERAL -> listOf(
                Rule(ExamSection.LISTENING, 40, 30),
                Rule(ExamSection.READING, 40, 60),
                Rule(ExamSection.WRITING, 2, 60),
                Rule(ExamSection.SPEAKING, 3, 14),
            )
        }
        var offset = 0
        var elapsed = 0L
        val windows = rules.map { (section, count, minutes) ->
            val endIndex = offset + count
            if (endIndex > sections.size || sections.subList(offset, endIndex).any { it != section }) return null
            val endMs = elapsed + minutes * 60_000L
            SectionWindow(offset until endIndex, elapsed, endMs).also {
                offset = endIndex
                elapsed = endMs
            }
        }
        return windows.takeIf { offset == sections.size }
    }

    fun restoreElapsed(checkpointMs: Long, savedAtMs: Long, nowMs: Long): Long =
        checkpointMs + (nowMs - savedAtMs).coerceAtLeast(0L)

    private data class Rule(val section: ExamSection, val count: Int, val minutes: Int)
}
