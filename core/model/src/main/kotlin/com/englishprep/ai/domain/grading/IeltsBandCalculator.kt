package com.englishprep.ai.domain.grading

import kotlin.math.floor

/**
 * Pure deterministic IELTS 40-item raw-to-band conversion and 4-skill official half-band rounding.
 */
object IeltsBandCalculator {

    fun roundOfficialBand(rawAverage: Double): Double {
        val clamped = rawAverage.coerceIn(0.0, 9.0)
        // Official IELTS rounding rounds .25 up to .5 and .75 up to the next whole band (half-up, not banker's round).
        return (floor(clamped * 2.0 + 0.5 + 1e-9) / 2.0).coerceIn(0.0, 9.0)
    }

    fun overallBand(
        listening: Double,
        reading: Double,
        writing: Double,
        speaking: Double,
    ): Double {
        val avg = (
            listening.coerceIn(0.0, 9.0) +
                reading.coerceIn(0.0, 9.0) +
                writing.coerceIn(0.0, 9.0) +
                speaking.coerceIn(0.0, 9.0)
            ) / 4.0
        return roundOfficialBand(avg)
    }

    fun listeningRawToBand(correct: Int): Double = when (correct.coerceIn(0, 40)) {
        in 39..40 -> 9.0
        in 37..38 -> 8.5
        in 35..36 -> 8.0
        in 32..34 -> 7.5
        in 30..31 -> 7.0
        in 26..29 -> 6.5
        in 23..25 -> 6.0
        in 18..22 -> 5.5
        in 16..17 -> 5.0
        in 13..15 -> 4.5
        in 10..12 -> 4.0
        in 8..9 -> 3.5
        in 6..7 -> 3.0
        in 4..5 -> 2.5
        in 2..3 -> 2.0
        1 -> 1.0
        else -> 0.0
    }

    fun academicReadingRawToBand(correct: Int): Double = when (correct.coerceIn(0, 40)) {
        in 39..40 -> 9.0
        in 37..38 -> 8.5
        in 35..36 -> 8.0
        in 33..34 -> 7.5
        in 30..32 -> 7.0
        in 27..29 -> 6.5
        in 23..26 -> 6.0
        in 19..22 -> 5.5
        in 15..18 -> 5.0
        in 13..14 -> 4.5
        in 10..12 -> 4.0
        in 8..9 -> 3.5
        in 6..7 -> 3.0
        in 4..5 -> 2.5
        in 2..3 -> 2.0
        1 -> 1.0
        else -> 0.0
    }

    fun generalReadingRawToBand(correct: Int): Double = when (correct.coerceIn(0, 40)) {
        40 -> 9.0
        39 -> 8.5
        in 37..38 -> 8.0
        36 -> 7.5
        in 34..35 -> 7.0
        in 32..33 -> 6.5
        in 30..31 -> 6.0
        in 27..29 -> 5.5
        in 23..26 -> 5.0
        in 19..22 -> 4.5
        in 15..18 -> 4.0
        in 12..14 -> 3.5
        in 9..11 -> 3.0
        in 6..8 -> 2.5
        in 4..5 -> 2.0
        in 1..3 -> 1.0
        else -> 0.0
    }
}
