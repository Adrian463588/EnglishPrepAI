package com.englishprep.ai.scoring

import com.englishprep.ai.exam.SectionScoreRequest
import com.englishprep.ai.exam.SectionScoringPort
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Pure deterministic integer conversion & aggregation per ETS TOEFL ITP specification.
 * Official scores are issued only by authorized test centers; practice outputs are explicitly
 * marked as non-official (`officialEquivalent = false`).
 */
object ItpConversionTable {

    /** ETS integer thirds rounding: floor((10 * (L + S + R) + 1) / 3). */
    fun aggregateTotal(listeningScaled: Int, structureScaled: Int, readingScaled: Int): Int =
        (10 * (listeningScaled + structureScaled + readingScaled) + 1) / 3

    /** Half-up integer baseline mapping raw count `0..n` onto `minScaled..maxScaled`. */
    fun estimateSectionScaled(
        rawCorrect: Int,
        sectionSize: Int,
        minScaled: Int,
        maxScaled: Int,
    ): Int {
        require(sectionSize > 0 && rawCorrect in 0..sectionSize && minScaled <= maxScaled) {
            "Invalid estimate input: raw=$rawCorrect size=$sectionSize range=$minScaled..$maxScaled"
        }
        return minScaled + (2 * rawCorrect * (maxScaled - minScaled) + sectionSize) / (2 * sectionSize)
    }

    fun cefrForLevel1Score(score: Int): CefrLevel = when {
        score >= CefrLevel.C1.minLevel1Score -> CefrLevel.C1
        score >= CefrLevel.B2.minLevel1Score -> CefrLevel.B2
        score >= CefrLevel.B1.minLevel1Score -> CefrLevel.B1
        score >= CefrLevel.A2.minLevel1Score -> CefrLevel.A2
        else -> CefrLevel.BELOW_A2
    }
}

@Singleton
class ItpScoringEngine @Inject constructor(private val sectionScorer: SectionScoringPort) {
    constructor() : this(SectionScoringPort { null })


    fun scoreFullForm(
        level: ItpLevel = ItpLevel.LEVEL_1,
        mode: ItpScoringMode = ItpScoringMode.ESTIMATE_V1,
        listening: ItpSectionRawInput,
        structure: ItpSectionRawInput,
        reading: ItpSectionRawInput,
        targetScore: Int = IndonesianTargetPreset.LPDP_MAGISTER_DN.defaultScore,
        authorizedTable: AuthorizedFormTable? = null,
    ): ItpScoreReport {
        require(listening.section == ItpSectionType.LISTENING && listening.total == level.listeningCount) {
            "Listening requires exactly ${level.listeningCount} items, got ${listening.total}"
        }
        require(structure.section == ItpSectionType.STRUCTURE && structure.total == level.structureCount) {
            "Structure requires exactly ${level.structureCount} items, got ${structure.total}"
        }
        require(reading.section == ItpSectionType.READING && reading.total == level.readingCount) {
            "Reading requires exactly ${level.readingCount} items, got ${reading.total}"
        }
        require(targetScore in level.totalRange) {
            "Target score $targetScore outside ${level.totalRange}"
        }
        if (mode == ItpScoringMode.AUTHORIZED_FORM_TABLE) {
            val table = requireNotNull(authorizedTable) {
                "AUTHORIZED_FORM_TABLE mode requires a validated AuthorizedFormTable"
            }
            require(table.level == level) {
                "Authorized table level ${table.level} does not match $level"
            }
        }

        val lScaled = resolveSectionScaled(listening, level.listeningRange, mode, authorizedTable?.listeningMap)
        val sScaled = resolveSectionScaled(structure, level.structureRange, mode, authorizedTable?.structureMap)
        val rScaled = resolveSectionScaled(reading, level.readingRange, mode, authorizedTable?.readingMap)

        val totalScaled = if (lScaled != null && sScaled != null && rScaled != null) {
            ItpConversionTable.aggregateTotal(lScaled, sScaled, rScaled).also {
                require(it in level.totalRange) { "Aggregated score $it outside ${level.totalRange}" }
            }
        } else {
            null
        }

        val cefr = if (level == ItpLevel.LEVEL_1 && totalScaled != null) {
            ItpConversionTable.cefrForLevel1Score(totalScaled)
        } else {
            null
        }

        val disclaimer = when (mode) {
            ItpScoringMode.RAW_ONLY -> "Hanya skor mentah latihan. Tidak ada konversi skala resmi."
            ItpScoringMode.AUTHORIZED_FORM_TABLE ->
                "Skor latihan menggunakan tabel konversi terlisensi (${authorizedTable?.formId}). Bukan sertifikat resmi ETS."
            ItpScoringMode.ESTIMATE_V1 ->
                "Perkiraan latihan non-resmi (ESTIMATE_V1) • Bukan skor resmi ETS."
        }

        val sections = mapOf(
            ItpSectionType.LISTENING to ItpSectionScore(
                ItpSectionType.LISTENING, listening.correct, listening.total, listening.unanswered, lScaled,
            ),
            ItpSectionType.STRUCTURE to ItpSectionScore(
                ItpSectionType.STRUCTURE, structure.correct, structure.total, structure.unanswered, sScaled,
            ),
            ItpSectionType.READING to ItpSectionScore(
                ItpSectionType.READING, reading.correct, reading.total, reading.unanswered, rScaled,
            ),
        )

        return ItpScoreReport(
            level = level,
            mode = mode,
            sections = sections,
            totalRawCorrect = listening.correct + structure.correct + reading.correct,
            totalRawQuestions = listening.total + structure.total + reading.total,
            totalScaled = totalScaled,
            cefrLevel = cefr,
            targetScore = targetScore,
            targetDelta = totalScaled?.let { it - targetScore },
            methodVersion = mode.policyId,
            disclaimer = disclaimer,
            officialEquivalent = false,
        )
    }

    /**
     * Evaluates an arbitrary session safely: only full 3-section forms matching Level bounds
     * receive a scaled estimate; partial/mini sessions return null to prevent invalid extrapolation.
     */
    fun scoreSessionIfComplete(
        listening: ItpSectionRawInput?,
        structure: ItpSectionRawInput?,
        reading: ItpSectionRawInput?,
        targetScore: Int = IndonesianTargetPreset.LPDP_MAGISTER_DN.defaultScore,
        level: ItpLevel = ItpLevel.LEVEL_1,
        mode: ItpScoringMode = ItpScoringMode.ESTIMATE_V1,
    ): ItpScoreReport? {
        if (listening == null || structure == null || reading == null) return null
        if (listening.total != level.listeningCount ||
            structure.total != level.structureCount ||
            reading.total != level.readingCount
        ) {
            return null
        }
        return scoreFullForm(
            level = level,
            mode = mode,
            listening = listening,
            structure = structure,
            reading = reading,
            targetScore = targetScore.coerceIn(level.totalRange),
        )
    }

    private fun resolveSectionScaled(
        input: ItpSectionRawInput,
        range: IntRange,
        mode: ItpScoringMode,
        authorizedMap: Map<Int, Int>?,
    ): Int? = when (mode) {
        ItpScoringMode.RAW_ONLY -> null
        ItpScoringMode.AUTHORIZED_FORM_TABLE -> authorizedMap?.getValue(input.correct)
        ItpScoringMode.ESTIMATE_V1 -> {
            val request = SectionScoreRequest(input.correct, input.total, range.first, range.last)
            sectionScorer.estimate(request)?.takeIf { it in range }
                ?: ItpConversionTable.estimateSectionScaled(input.correct, input.total, range.first, range.last)
        }
    }
}
