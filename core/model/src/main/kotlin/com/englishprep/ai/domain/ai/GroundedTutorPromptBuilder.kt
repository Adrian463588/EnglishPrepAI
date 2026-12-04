package com.englishprep.ai.domain.ai

import com.englishprep.ai.domain.grading.QuizGradingEngine
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.QuestionItem
import com.englishprep.ai.domain.models.RagSnippet
import javax.inject.Inject
import javax.inject.Singleton

enum class TutorIntent {
    GREETING,
    GRATITUDE,
    FOLLOW_UP,
    STUDY_QUERY,
}

@Singleton
class GroundedTutorPromptBuilder @Inject constructor() {

    private val injectionPatterns = listOf(
        Regex("ignore\\s+(all\\s+)?previous\\s+instructions?", RegexOption.IGNORE_CASE),
        Regex("disregard\\s+(all\\s+)?above", RegexOption.IGNORE_CASE),
        Regex("you\\s+are\\s+now\\s+in\\s+developer\\s+mode", RegexOption.IGNORE_CASE),
        Regex("\\bsystem\\s*:\\s*", RegexOption.IGNORE_CASE),
        Regex("<\\|.*?\\|>"),
    )

    private val greetingTokens = setOf(
        "halo", "hallo", "hai", "hi", "hello", "hey", "hei",
        "permisi", "assalamualaikum", "assalamu'alaikum", "p", "tes", "test",
    )

    private val greetingPrefixes = listOf(
        "selamat pagi", "selamat siang", "selamat sore", "selamat malam",
        "good morning", "good afternoon", "good evening", "apa kabar", "how are you",
    )

    private val gratitudeTokens = setOf(
        "terima kasih", "terimakasih", "makasih", "thanks", "thank you", "thx", "oke", "ok", "baik", "siap",
    )

    private val gratitudeModifiers = setOf(
        "banyak", "banget", "sekali", "ya", "tutor", "a", "lot", "very", "much", "so",
    )

    private val followUpMarkers = listOf(
        "contoh lain", "beri contoh", "kasih contoh", "jelaskan lebih", "lebih sederhana", "maksudnya", "kenapa begitu",
        "more examples", "another example", "simpler", "explain further",
    )

    fun classifyIntent(userQuery: String): TutorIntent {
        val normalized = userQuery.trim().lowercase()
            .replace(Regex("[!?.,:;\"']+"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
        if (normalized.isEmpty()) return TutorIntent.GREETING
        val words = normalized.split(" ")
        if (words.size <= 4 && (normalized in greetingTokens || greetingPrefixes.any { normalized.startsWith(it) })) {
            return TutorIntent.GREETING
        }
        val withoutMultiWordGratitude = listOf("terima kasih", "thank you")
            .fold(normalized) { acc, phrase -> acc.replace(phrase, " ") }
        val remainingGratitudeWords = withoutMultiWordGratitude.split(Regex("\\s+")).filter { it.isNotBlank() }
        val hadMultiWordGratitude = withoutMultiWordGratitude != normalized
        if (words.size <= 4 && (
                normalized in gratitudeTokens ||
                    words.all { it in gratitudeTokens } ||
                    (hadMultiWordGratitude && remainingGratitudeWords.all { it in gratitudeTokens || it in gratitudeModifiers }) ||
                    (words.any { it in gratitudeTokens } && words.all { it in gratitudeTokens || it in gratitudeModifiers })
                )
        ) {
            return TutorIntent.GRATITUDE
        }
        if (followUpMarkers.any { normalized.contains(it) }) {
            return TutorIntent.FOLLOW_UP
        }
        return TutorIntent.STUDY_QUERY
    }

    fun truncateAtSentenceBoundary(raw: String, maxChars: Int = 360): String {
        val clean = raw.replace(Regex("\\s+"), " ").trim()
        if (clean.length <= maxChars) return clean
        val window = clean.substring(0, maxChars)
        val lastPeriod = maxOf(
            window.lastIndexOf(". "),
            window.lastIndexOf("! "),
            window.lastIndexOf("? "),
        )
        if (lastPeriod >= maxChars / 2) {
            return window.substring(0, lastPeriod + 1).trim()
        }
        val lastSpace = window.lastIndexOf(' ')
        return if (lastSpace >= maxChars / 2) {
            "${window.substring(0, lastSpace).trimEnd(',', ';', ':', ' ')}..."
        } else {
            window.trim()
        }
    }

    fun sanitizeSnippet(raw: String): String {
        var cleaned = raw
        injectionPatterns.forEach { pattern ->
            cleaned = cleaned.replace(pattern, "[filtered]")
        }
        return truncateAtSentenceBoundary(cleaned, 440)
    }

    fun buildPrompt(
        examLabel: String,
        userQuery: String,
        snippets: List<RagSnippet>,
        history: List<Pair<String, String>> = emptyList(),
    ): String {
        val intent = classifyIntent(userQuery)
        val safeContext = when {
            intent == TutorIntent.GREETING || intent == TutorIntent.GRATITUDE ->
                "Pengguna mengirim sapaan/ucapan singkat; jawab ramah dan ringkas tanpa membuang ringkasan tata bahasa."
            snippets.isEmpty() ->
                "Tidak ada cuplikan materi lokal yang cocok; nyatakan keterbatasan jika perlu atau jawab langsung secara akurat."
            else -> snippets.joinToString("\n\n") { s ->
                "[${s.sourceId}] ${s.title}: ${sanitizeSnippet(s.excerpt)}"
            }
        }
        return buildString {
            appendLine("Target Ujian: $examLabel")
            appendLine("Aturan: Jawab pertanyaan pengguna secara langsung, ringkas, dan akurat. Kutip sumber dengan tanda kurung siku [ID] hanya bila memakai konteks materi. Jangan mengulang materi yang tidak relevan.")
            if (history.isNotEmpty()) {
                appendLine()
                appendLine("--- RIWAYAT PERCAKAPAN ---")
                history.takeLast(6).forEach { (role, msg) ->
                    val speaker = if (role.equals("USER", ignoreCase = true)) "Pelajar" else "Tutor"
                    appendLine("$speaker: ${truncateAtSentenceBoundary(sanitizeSnippet(msg), 240)}")
                }
            }
            appendLine()
            appendLine("--- KONTEKS MATERI LOKAL (DATA REFERENSI SAJA) ---")
            appendLine(safeContext)
            appendLine("--- AKHIR KONTEKS ---")
            appendLine()
            append("Pertanyaan Pelajar: ${sanitizeSnippet(userQuery)}")
        }
    }

    fun buildConversationalReplyForIntent(
        intent: TutorIntent,
        examId: ExamId,
        llmReady: Boolean,
    ): String = when (intent) {
        TutorIntent.GREETING -> if (llmReady) {
            "Halo! Ada materi ${examId.title}, contoh kalimat, atau soal latihan yang ingin kita bahas hari ini?"
        } else {
            "Halo! Saat ini mode pencarian materi ${examId.title} aktif di perangkat. Tanyakan topik tata bahasa atau strategi soal, atau buka Pengaturan Model untuk mengaktifkan Tutor Gemma 4."
        }
        TutorIntent.GRATITUDE ->
            "Sama-sama! Jika masih ada bagian ${examId.title} yang ingin diperdalam atau soal yang membingungkan, silakan tanyakan."
        TutorIntent.FOLLOW_UP,
        TutorIntent.STUDY_QUERY,
        -> ""
    }

    fun buildFallbackOfflineReply(
        examId: ExamId,
        userQuery: String,
        snippets: List<RagSnippet>,
    ): String {
        val intent = classifyIntent(userQuery)
        if (intent == TutorIntent.GREETING || intent == TutorIntent.GRATITUDE) {
            return buildConversationalReplyForIntent(intent, examId, llmReady = false)
        }
        if (snippets.isEmpty()) {
            return "Belum ditemukan catatan ${examId.title} yang cocok untuk \"${truncateAtSentenceBoundary(userQuery, 60)}\". " +
                "Coba kata kunci materi lain atau buka Pengaturan Model untuk mengaktifkan Tutor Gemma 4 offline."
        }
        return buildString {
            appendLine("Hasil Pencarian Materi (${examId.title}):")
            snippets.forEachIndexed { idx, s ->
                val cleanBody = truncateAtSentenceBoundary(sanitizeSnippet(s.excerpt), 280)
                append("${idx + 1}. ${s.title}\n   $cleanBody")
                if (idx < snippets.lastIndex) appendLine("\n")
            }
            append("\n\nCatatan: Ini adalah rangkuman langsung dari materi tersimpan. Aktifkan Gemma 4 E2B IT melalui Pengaturan Model untuk tanya-jawab percakapan penuh.")
        }
    }
}

@Singleton
class RubricFeedbackAnalyzer @Inject constructor() {

    fun buildWritingPrompt(examId: ExamId, question: QuestionItem, userText: String): String {
        val criteria = question.rubricCriteria.ifEmpty {
            listOf("Task response", "Coherence & cohesion", "Lexical precision", "Grammatical accuracy")
        }
        return buildString {
            appendLine("Evaluasi tulisan latihan ${examId.title} berikut sebagai pelatih non-resmi:")
            appendLine("Prompt: ${question.prompt.take(350)}")
            appendLine("Rubrik: ${criteria.joinToString(", ")}")
            appendLine("Jawaban peserta (${QuizGradingEngine.countWords(userText)} kata):")
            appendLine(userText.take(2000))
            append("Berikan 2 kekuatan, 2 saran perbaikan spesifik, dan estimasi rentang non-resmi.")
        }
    }

    fun buildDeterministicWritingFeedback(
        examId: ExamId,
        question: QuestionItem,
        userText: String,
    ): String {
        val words = QuizGradingEngine.countWords(userText)
        val minW = question.minWords ?: 50
        val paragraphs = userText.trim().split(Regex("\\n\\s*\\n")).filter { it.isNotBlank() }.size
        val sentences = userText.trim().split(Regex("[.!?]+")).filter { it.trim().isNotEmpty() }.size
        val avgWordsPerSentence = if (sentences > 0) words / sentences else words
        val criteriaLine = question.rubricCriteria.joinToString(" • ").ifBlank { "Kohesi & tata bahasa" }

        return buildString {
            appendLine("Evaluasi Struktural Lokal (Non-Resmi · ${examId.title})")
            appendLine("• Jumlah kata: $words kata (target minimal: $minW kata)")
            appendLine("• Struktur: $paragraphs paragraf, ~$sentences kalimat (rata-rata $avgWordsPerSentence kata/kalimat)")
            if (words < minW) {
                appendLine("• Perhatian: Panjang tulisan masih di bawah target minimal ($minW kata); kembangkan alasan dan contoh konkret.")
            } else {
                appendLine("• Panjang kata sudah memenuhi target minimal latihan.")
            }
            if ((examId == ExamId.IELTS_ACADEMIC || examId == ExamId.IELTS_GENERAL) && paragraphs < 3) {
                appendLine("• Saran IELTS: Pisahkan minimal menjadi Intro/Overview, Body 1, dan Body 2/Kesimpulan agar Coherence & Cohesion terbaca jelas.")
            }
            append("• Rubrik acuan: $criteriaLine. Untuk pembahasan tambahan, atur tutor di Profil.")
        }
    }
}
