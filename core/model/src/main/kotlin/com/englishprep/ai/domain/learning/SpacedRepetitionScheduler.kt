package com.englishprep.ai.domain.learning

import kotlin.math.max
import kotlin.math.roundToInt

enum class ReviewRating(val qualityScore: Int, val label: String) {
    AGAIN(qualityScore = 1, label = "Ulangi"),
    GOOD(qualityScore = 4, label = "Ingat"),
    EASY(qualityScore = 5, label = "Mudah"),
}

data class ReviewCardState(
    val entryId: String,
    val intervalDays: Int = 0,
    val easeFactor: Double = 2.5,
    val repetitions: Int = 0,
    val lapses: Int = 0,
    val lastReviewedAt: Long = 0L,
    val nextReviewAt: Long = 0L,
)

/**
 * Pure deterministic SM-2 spaced-repetition scheduler for offline vocabulary flashcards.
 */
object SpacedRepetitionScheduler {
    private const val DAY_MS = 86_400_000L
    private const val MIN_EASE = 1.3

    fun scheduleNext(
        state: ReviewCardState,
        rating: ReviewRating,
        nowMs: Long,
    ): ReviewCardState {
        val q = rating.qualityScore
        val updatedEase = max(
            MIN_EASE,
            state.easeFactor + (0.1 - (5 - q) * (0.08 + (5 - q) * 0.02)),
        )
        return if (q < 3) {
            state.copy(
                intervalDays = 1,
                easeFactor = updatedEase,
                repetitions = 0,
                lapses = state.lapses + 1,
                lastReviewedAt = nowMs,
                nextReviewAt = nowMs + DAY_MS,
            )
        } else {
            val nextReps = state.repetitions + 1
            val nextInterval = when (nextReps) {
                1 -> if (rating == ReviewRating.EASY) 4 else 1
                2 -> if (rating == ReviewRating.EASY) 7 else 6
                else -> {
                    val bonus = if (rating == ReviewRating.EASY) 1.3 else 1.0
                    max(1, (state.intervalDays * updatedEase * bonus).roundToInt())
                }
            }
            state.copy(
                intervalDays = nextInterval,
                easeFactor = updatedEase,
                repetitions = nextReps,
                lastReviewedAt = nowMs,
                nextReviewAt = nowMs + nextInterval * DAY_MS,
            )
        }
    }
}
