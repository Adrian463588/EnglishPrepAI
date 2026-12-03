package com.englishprep.ai.scoring

enum class ItpLevel(
    val listeningCount: Int,
    val structureCount: Int,
    val readingCount: Int,
    val listeningRange: IntRange,
    val structureRange: IntRange,
    val readingRange: IntRange,
    val totalRange: IntRange,
) {
    LEVEL_1(
        listeningCount = 50,
        structureCount = 40,
        readingCount = 50,
        listeningRange = 31..68,
        structureRange = 31..68,
        readingRange = 31..67,
        totalRange = 310..677,
    ),
    LEVEL_2(
        listeningCount = 30,
        structureCount = 25,
        readingCount = 40,
        listeningRange = 20..50,
        structureRange = 20..50,
        readingRange = 20..50,
        totalRange = 200..500,
    ),
}

enum class ItpScoringMode(val policyId: String) {
    RAW_ONLY("RAW_ONLY"),
    AUTHORIZED_FORM_TABLE("AUTHORIZED_FORM_TABLE"),
    ESTIMATE_V1("ESTIMATE_V1"),
}

enum class ItpSectionType(val label: String) {
    LISTENING("Listening Comprehension"),
    STRUCTURE("Structure & Written Expression"),
    READING("Reading Comprehension"),
}

enum class CefrLevel(val code: String, val labelId: String, val minLevel1Score: Int) {
    BELOW_A2("Below A2", "Dasar Awal (Di bawah A2)", 310),
    A2("A2", "CEFR A2", 343),
    B1("B1", "CEFR B1", 433),
    B2("B2", "CEFR B2", 543),
    C1("C1", "CEFR C1", 620),
}

enum class IndonesianTargetPreset(val defaultScore: Int, val label: String) {
    LPDP_AFIRMASI(400, "LPDP Afirmasi"),
    BUMN_CPNS(475, "BUMN / CPNS"),
    LPDP_MAGISTER_DN(500, "LPDP Magister DN"),
    LPDP_DOKTOR_DN(530, "LPDP Doktor DN"),
    CUSTOM(500, "Target Kustom");

    companion object {
        fun fromKeyOrDefault(key: String?): IndonesianTargetPreset =
            entries.firstOrNull { it.name == key } ?: LPDP_MAGISTER_DN
    }
}

data class ItpSectionRawInput(
    val section: ItpSectionType,
    val correct: Int,
    val wrong: Int,
    val unanswered: Int,
) {
    val total: Int get() = correct + wrong + unanswered

    init {
        require(correct >= 0 && wrong >= 0 && unanswered >= 0) {
            "Section $section counts must be non-negative: $correct/$wrong/$unanswered"
        }
        require(total > 0) {
            "Section $section must have total > 0"
        }
    }
}

data class AuthorizedFormTable(
    val formId: String,
    val level: ItpLevel,
    val license: String,
    val sha256: String,
    val listeningMap: Map<Int, Int>,
    val structureMap: Map<Int, Int>,
    val readingMap: Map<Int, Int>,
) {
    init {
        require(formId.isNotBlank() && license.isNotBlank() && sha256.isNotBlank()) {
            "AuthorizedFormTable requires provenance metadata (formId, license, sha256)"
        }
        validateSectionMap("Listening", level.listeningCount, level.listeningRange, listeningMap)
        validateSectionMap("Structure", level.structureCount, level.structureRange, structureMap)
        validateSectionMap("Reading", level.readingCount, level.readingRange, readingMap)
    }

    private fun validateSectionMap(
        name: String,
        maxRaw: Int,
        scaledRange: IntRange,
        map: Map<Int, Int>,
    ) {
        val expectedKeys = (0..maxRaw).toSet()
        require(map.keys == expectedKeys) {
            "$name conversion table must contain all raw keys 0..$maxRaw"
        }
        var previous = Int.MIN_VALUE
        for (raw in 0..maxRaw) {
            val scaled = map.getValue(raw)
            require(scaled in scaledRange) {
                "$name scaled score $scaled for raw=$raw outside bounds $scaledRange"
            }
            require(scaled >= previous) {
                "$name conversion table is not monotonic at raw=$raw ($scaled < $previous)"
            }
            previous = scaled
        }
    }
}

data class ItpSectionScore(
    val section: ItpSectionType,
    val rawCorrect: Int,
    val rawTotal: Int,
    val unanswered: Int,
    val scaledScore: Int?,
) {
    val accuracyPercent: Int
        get() = ((rawCorrect * 100.0) / rawTotal).toInt()
}

data class ItpScoreReport(
    val level: ItpLevel,
    val mode: ItpScoringMode,
    val sections: Map<ItpSectionType, ItpSectionScore>,
    val totalRawCorrect: Int,
    val totalRawQuestions: Int,
    val totalScaled: Int?,
    val cefrLevel: CefrLevel?,
    val targetScore: Int,
    val targetDelta: Int?,
    val methodVersion: String,
    val disclaimer: String,
    val officialEquivalent: Boolean = false,
) {
    val meetsTarget: Boolean get() = targetDelta != null && targetDelta >= 0
}
