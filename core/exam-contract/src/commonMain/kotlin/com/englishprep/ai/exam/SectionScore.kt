package com.englishprep.ai.exam

data class SectionScoreRequest(
    val rawCorrect: Int,
    val sectionSize: Int,
    val minScaled: Int,
    val maxScaled: Int,
)

fun interface SectionScoringPort {
    /** A null result leaves the section estimate to the Kotlin scorer. */
    fun estimate(request: SectionScoreRequest): Int?
}
