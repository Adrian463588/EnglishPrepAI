package com.englishprep.ai.domain.learning

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class SpacedRepetitionSchedulerTest {

    private val baseTimeMs = 1_700_000_000_000L
    private val dayMs = 86_400_000L

    @Test
    fun `GOOD rating progresses intervals from 1d to 6d then scales by easeFactor`() {
        val initial = ReviewCardState(entryId = "VOCAB-001")
        val first = SpacedRepetitionScheduler.scheduleNext(initial, ReviewRating.GOOD, baseTimeMs)
        assertEquals(1, first.repetitions)
        assertEquals(1, first.intervalDays)
        assertEquals(baseTimeMs + dayMs, first.nextReviewAt)

        val second = SpacedRepetitionScheduler.scheduleNext(first, ReviewRating.GOOD, baseTimeMs + dayMs)
        assertEquals(2, second.repetitions)
        assertEquals(6, second.intervalDays)

        val third = SpacedRepetitionScheduler.scheduleNext(second, ReviewRating.GOOD, baseTimeMs + 7 * dayMs)
        assertEquals(3, third.repetitions)
        assertTrue(third.intervalDays >= 14)
    }

    @Test
    fun `EASY rating accelerates initial and subsequent intervals with 1_3x bonus`() {
        val initial = ReviewCardState(entryId = "VOCAB-002")
        val first = SpacedRepetitionScheduler.scheduleNext(initial, ReviewRating.EASY, baseTimeMs)
        assertEquals(4, first.intervalDays)
        assertEquals(1, first.repetitions)

        val second = SpacedRepetitionScheduler.scheduleNext(first, ReviewRating.EASY, baseTimeMs + 4 * dayMs)
        assertEquals(7, second.intervalDays)
        assertEquals(2, second.repetitions)

        val third = SpacedRepetitionScheduler.scheduleNext(second, ReviewRating.EASY, baseTimeMs + 11 * dayMs)
        assertEquals(3, third.repetitions)
        assertTrue(third.intervalDays >= 20)
    }

    @Test
    fun `AGAIN rating resets repetitions increments lapses and clamps easeFactor at 1_3`() {
        var state = ReviewCardState(
            entryId = "VOCAB-003",
            intervalDays = 12,
            easeFactor = 1.6,
            repetitions = 4,
            lapses = 0,
        )
        repeat(8) { idx ->
            state = SpacedRepetitionScheduler.scheduleNext(state, ReviewRating.AGAIN, baseTimeMs + idx * dayMs)
            assertEquals(0, state.repetitions)
            assertEquals(1, state.intervalDays)
            assertEquals(idx + 1, state.lapses)
            assertTrue(state.easeFactor >= 1.3)
        }
        assertEquals(1.3, state.easeFactor, 1e-6)
    }
}
