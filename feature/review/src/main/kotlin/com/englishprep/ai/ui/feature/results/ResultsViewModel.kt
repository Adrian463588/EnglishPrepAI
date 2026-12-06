package com.englishprep.ai.ui.feature.results

import androidx.lifecycle.SavedStateHandle
import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishprep.ai.data.datastore.UserPreferencesRepository
import com.englishprep.ai.data.room.SessionDao
import com.englishprep.ai.domain.grading.ExamScoreEstimator
import com.englishprep.ai.domain.grading.QuizGradingEngine
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ExamSection
import com.englishprep.ai.domain.models.GradingOutcome
import com.englishprep.ai.domain.models.QuestionItem
import com.englishprep.ai.domain.models.ScoreEstimate
import com.englishprep.ai.domain.repositories.ExamCatalogRepository
import com.englishprep.ai.domain.repositories.SessionProgressRepository
import com.englishprep.ai.scoring.IndonesianTargetPreset
import com.englishprep.ai.scoring.ItpScoreReport
import com.englishprep.ai.scoring.ItpScoringEngine
import com.englishprep.ai.scoring.ItpSectionRawInput
import com.englishprep.ai.scoring.ItpSectionType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class QuestionReviewRow(
    val question: QuestionItem,
    val userAnswer: String,
    val outcome: GradingOutcome,
    val transcript: String? = null,
    val isFlagged: Boolean = false,
)

@Immutable
data class ResultsUiState(
    val isLoading: Boolean = true,
    val sessionTitle: String = "",
    val examId: ExamId = ExamId.ITP_L1,
    val overallEstimate: ScoreEstimate? = null,
    val itpScoreReport: ItpScoreReport? = null,
    val itpTargetLabel: String? = null,
    val sectionSummaries: List<Pair<String, String>> = emptyList(),
    val rows: List<QuestionReviewRow> = emptyList(),
    val wrongQuestionIds: List<String> = emptyList(),
    val errorMessage: String? = null,
)

@HiltViewModel
class ResultsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val sessionDao: SessionDao,
    private val preferences: UserPreferencesRepository,
    private val catalogRepository: ExamCatalogRepository,
    private val sessionRepository: SessionProgressRepository,
    private val gradingEngine: QuizGradingEngine,
    private val scoreEstimator: ExamScoreEstimator,
    private val itpScoringEngine: ItpScoringEngine,
) : ViewModel() {

    private val sessionId: String = checkNotNull(savedStateHandle["sessionId"])
    private val _uiState = MutableStateFlow(ResultsUiState())
    val uiState: StateFlow<ResultsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val session = sessionRepository.getSession(sessionId)
            if (session == null) {
                _uiState.update { it.copy(isLoading = false, errorMessage = "Hasil sesi tidak ditemukan.") }
                return@launch
            }
            val packRef = session.packId.orEmpty()
            val bundle = if (packRef.startsWith("RETRY:")) {
                catalogRepository.loadQuestionsByIds(packRef.removePrefix("RETRY:").split(",").filter { it.isNotBlank() })
            } else {
                catalogRepository.loadPackBundle(packRef)
            }
            if (bundle == null) {
                _uiState.update { it.copy(isLoading = false, errorMessage = "Data paket soal tidak ditemukan.") }
                return@launch
            }
            val answers = sessionRepository.observeAnswers(sessionId).first().associateBy { it.questionId }
            val rows = mutableListOf<QuestionReviewRow>()
            val wrongIds = mutableListOf<String>()
            var objCorrect = 0
            var objTotal = 0
            var objSkipped = 0
            val itpRawBySection = mutableMapOf<ExamSection, Triple<Int, Int, Int>>()

            bundle.questions.forEach { q ->
                val answerEntity = answers[q.id]
                val ansText = answerEntity?.answerJson.orEmpty()
                val rec = sessionRepository.getLatestRecordingTranscript(sessionId, q.id)
                val outcome = gradingEngine.grade(q, ansText, hasAudioRecording = rec != null)
                if (outcome is GradingOutcome.Objective) {
                    objTotal++
                    if (outcome.isSkipped) objSkipped++
                    if (outcome.isCorrect) objCorrect++ else if (!outcome.isSkipped) wrongIds.add(q.id)

                    val prev = itpRawBySection[q.section] ?: Triple(0, 0, 0)
                    itpRawBySection[q.section] = Triple(
                        prev.first + if (outcome.isCorrect) 1 else 0,
                        prev.second + if (!outcome.isCorrect && !outcome.isSkipped) 1 else 0,
                        prev.third + if (outcome.isSkipped) 1 else 0,
                    )
                }
                rows += QuestionReviewRow(
                    question = q,
                    userAnswer = ansText,
                    outcome = outcome,
                    transcript = q.audioAssetId?.let { bundle.assets[it]?.caption },
                    isFlagged = answerEntity?.isFlagged == true,
                )
            }

            val examId = ExamId.valueOf(session.examId)
            val evals = sessionDao.getEvaluationsForSession(sessionId)
            val overall = if (objTotal > 0) scoreEstimator.estimate(examId, objCorrect, objTotal, objSkipped) else null
            val settings = preferences.settingsFlow.first()
            val itpLevel = when (examId) {
                ExamId.ITP_L1 -> com.englishprep.ai.scoring.ItpLevel.LEVEL_1
                ExamId.ITP_L2 -> com.englishprep.ai.scoring.ItpLevel.LEVEL_2
                else -> null
            }
            val itpReport = if (itpLevel != null) {
                fun toRawInput(sec: ExamSection, itpType: ItpSectionType): ItpSectionRawInput? {
                    val t = itpRawBySection[sec] ?: return null
                    if (t.first + t.second + t.third <= 0) return null
                    return ItpSectionRawInput(itpType, t.first, t.second, t.third)
                }
                withContext(Dispatchers.Default) {
                    itpScoringEngine.scoreSessionIfComplete(
                        listening = toRawInput(ExamSection.LISTENING, ItpSectionType.LISTENING),
                        structure = toRawInput(ExamSection.STRUCTURE, ItpSectionType.STRUCTURE),
                        reading = toRawInput(ExamSection.READING, ItpSectionType.READING),
                        targetScore = settings.itpTargetScore,
                        level = itpLevel,
                    )
                }
            } else null
            val itpPresetLabel = if (itpReport != null) {
                IndonesianTargetPreset.fromKeyOrDefault(settings.itpTargetPreset).label
            } else null

            val sections = evals.filter { it.section != "OVERALL" }.map {
                val secEnum = ExamSection.entries.firstOrNull { s -> s.name == it.section }
                val secName = when {
                    secEnum == ExamSection.STRUCTURE -> "Structure"
                    secEnum != null -> secEnum.label
                    else -> it.section
                }
                val pct = if (it.rawTotal > 0) (it.rawCorrect * 100f / it.rawTotal).toInt() else null
                val itpSecScaled = when (secEnum) {
                    ExamSection.LISTENING -> itpReport?.sections?.get(ItpSectionType.LISTENING)?.scaledScore
                    ExamSection.STRUCTURE -> itpReport?.sections?.get(ItpSectionType.STRUCTURE)?.scaledScore
                    ExamSection.READING -> itpReport?.sections?.get(ItpSectionType.READING)?.scaledScore
                    else -> null
                }
                val ratio = when {
                    itpSecScaled != null -> "${it.rawCorrect}/${it.rawTotal} ($pct%) • Skala $itpSecScaled"
                    it.rawTotal > 0 && pct != null -> "${it.rawCorrect}/${it.rawTotal} ($pct%)"
                    else -> "Tugas subyektif"
                }
                secName to ratio
            }

            _uiState.update {
                it.copy(
                    isLoading = false,
                    sessionTitle = session.title,
                    examId = examId,
                    overallEstimate = overall,
                    itpScoreReport = itpReport,
                    itpTargetLabel = itpPresetLabel,
                    sectionSummaries = sections,
                    rows = rows,
                    wrongQuestionIds = wrongIds,
                )
            }
        }
    }

    fun retryMistakes(onOpenSession: (String) -> Unit) {
        val st = _uiState.value
        if (st.wrongQuestionIds.isEmpty()) return
        viewModelScope.launch {
            val session = sessionRepository.createMistakeRetrySession(
                examId = st.examId,
                questionIds = st.wrongQuestionIds,
                title = "Ulangi Kesalahan • ${st.examId.title}",
            )
            onOpenSession(session.id)
        }
    }
}
