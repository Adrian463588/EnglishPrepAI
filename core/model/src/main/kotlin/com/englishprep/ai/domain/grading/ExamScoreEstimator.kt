package com.englishprep.ai.domain.grading

import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ScoreEstimate
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.roundToInt

/**
 * Computes deterministic raw objective accuracy metrics without fabricating
 * uncalibrated scaled scores (310-677, 1-6/0-120, or official IELTS bands).
 */
@Singleton
class ExamScoreEstimator @Inject constructor() {

    fun estimate(
        examId: ExamId,
        rawCorrect: Int,
        rawTotal: Int,
        skippedCount: Int = 0,
    ): ScoreEstimate {
        val total = rawTotal.coerceAtLeast(0)
        val correct = rawCorrect.coerceIn(0, total)
        val skipped = skippedCount.coerceIn(0, total - correct)
        val ratio = correct.toFloat() / total.coerceAtLeast(1)
        val pct = (ratio * 100f).roundToInt()

        val primaryLabel = "$correct dari $total benar ($pct%)"
        val note = when (examId) {
            ExamId.ITP_L1 -> "Hasil latihan TOEFL ITP. Skala resmi ETS 310–677."
            ExamId.ITP_L2 -> "Hasil latihan TOEFL ITP Level 2. Skala resmi ETS 200–500."
            ExamId.IBT_2026 -> "Hasil latihan tetap TOEFL iBT 2026. Nilai ujian adaptif dilaporkan pada skala 1–6."
            ExamId.IELTS_ACADEMIC -> "Hasil latihan IELTS Academic. Tinjau Writing dan Speaking dengan kriteria tiap tugas."
            ExamId.IELTS_GENERAL -> "Hasil latihan IELTS General Training. Tinjau kesesuaian register surat/esai dan Speaking."
        }

        return ScoreEstimate(
            examId = examId,
            rawCorrect = correct,
            rawTotal = total,
            skippedCount = skipped,
            accuracyPercent = pct,
            primaryEstimateLabel = primaryLabel,
            secondaryNote = note,
            officialEquivalent = false,
            policyVersion = POLICY_VERSION,
        )
    }

    companion object {
        const val POLICY_VERSION = "v2.0-raw-deterministic"
    }
}
