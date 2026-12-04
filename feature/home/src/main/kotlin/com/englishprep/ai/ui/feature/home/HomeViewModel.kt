package com.englishprep.ai.ui.feature.home

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.Immutable
import androidx.lifecycle.viewModelScope
import com.englishprep.ai.data.datastore.UserPreferencesRepository
import com.englishprep.ai.domain.engines.LlmModelState
import com.englishprep.ai.domain.engines.LocalLlmEngine
import com.englishprep.ai.domain.models.ContentPackSummary
import com.englishprep.ai.domain.models.CourseModuleItem
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ExamMode
import com.englishprep.ai.domain.repositories.ExamCatalogRepository
import com.englishprep.ai.domain.repositories.SessionProgressRepository
import com.englishprep.ai.scoring.IndonesianTargetPreset
import com.englishprep.ai.scoring.ItpConversionTable
import com.englishprep.ai.scoring.ItpLevel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@Immutable
data class HomeUiState(
    val isLoading: Boolean = true,
    val selectedExam: ExamId = ExamId.ITP_L1,
    val activeSessionId: String? = null,
    val activeSessionTitle: String? = null,
    val activeSessionAnsweredCount: Int = 0,
    val activeSessionTotalCount: Int = 0,
    val recommendedModule: CourseModuleItem? = null,
    val recommendedPack: ContentPackSummary? = null,
    val averageAccuracyPercent: Int? = null,
    val completedSessionCount: Int = 0,
    val llmState: LlmModelState = LlmModelState.Unloaded,
    val showExamSwitcher: Boolean = false,
    val itpTargetPreset: String = IndonesianTargetPreset.LPDP_MAGISTER_DN.name,
    val itpTargetScore: Int = IndonesianTargetPreset.LPDP_MAGISTER_DN.defaultScore,
    val itpTargetPresetLabel: String = IndonesianTargetPreset.LPDP_MAGISTER_DN.label,
    val latestItpFullScore: Int? = null,
    val latestItpCefrLabel: String? = null,
    val showTargetSheet: Boolean = false,
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val preferences: UserPreferencesRepository,
    private val catalogRepository: ExamCatalogRepository,
    private val sessionRepository: SessionProgressRepository,
    private val llmEngine: LocalLlmEngine,
) : ViewModel() {

    private val showSwitcher = MutableStateFlow(false)
    private val showTargetSheet = MutableStateFlow(false)

    private val coreDataFlow = combine(
        preferences.settingsFlow,
        sessionRepository.observeLatestActiveSession(),
        llmEngine.state,
    ) { settings, activeSession, llmState ->
        Triple(settings, activeSession, llmState)
    }.flatMapLatest { (settings, activeSession, llmState) ->
        val examId = settings.selectedExam
        val matchingActive = activeSession?.takeIf { it.examId == examId.name }
        val activeAnswersFlow = if (matchingActive != null) {
            sessionRepository.observeAnswers(matchingActive.id)
        } else {
            flowOf(emptyList())
        }
        combine(
            catalogRepository.observeModules(examId),
            catalogRepository.observePacks(examId),
            sessionRepository.observeSessions(examId),
            sessionRepository.observeEvaluations(examId),
            combine(sessionRepository.observeStudyProgress(examId), activeAnswersFlow, ::Pair),
        ) { modules, packs, sessions, evaluations, (progressList, activeAnswers) ->
            val completedSessions = sessions.filter { it.state == "SUBMITTED" }
            val totalCorrect = evaluations.sumOf { it.rawCorrect }
            val totalQuestions = evaluations.sumOf { it.rawTotal }
            val avgAccuracy = if (totalQuestions > 0) ((totalCorrect * 100f) / totalQuestions).toInt() else null

            val progressByMod = progressList.associateBy { it.moduleId }
            val nextModule = modules.firstOrNull { (progressByMod[it.id]?.masteryEstimate ?: 0f) < 0.8f }
                ?: modules.firstOrNull()
            val nextPack = packs.firstOrNull()
            val activePackTotal = matchingActive?.packId?.let { pid ->
                packs.firstOrNull { it.packId == pid }?.availableCount
            } ?: 0
            val answeredCount = activeAnswers.count { it.answerJson.isNotBlank() }

            val itpLevel = when (examId) {
                ExamId.ITP_L1 -> ItpLevel.LEVEL_1
                ExamId.ITP_L2 -> ItpLevel.LEVEL_2
                else -> null
            }
            val latestFullItpEval = if (itpLevel != null) {
                evaluations.filter {
                    it.section == "OVERALL" &&
                        it.rawTotal == itpLevel.listeningCount + itpLevel.structureCount + itpLevel.readingCount &&
                        it.scaledScore?.toIntOrNull() != null
                }.maxByOrNull { it.createdAt }
            } else null
            val latestFullItpScore = latestFullItpEval?.scaledScore?.toIntOrNull()
            val targetPreset = IndonesianTargetPreset.fromKeyOrDefault(settings.itpTargetPreset)

            HomeUiState(
                isLoading = false,
                selectedExam = examId,
                activeSessionId = matchingActive?.id,
                activeSessionTitle = matchingActive?.title,
                activeSessionAnsweredCount = answeredCount,
                activeSessionTotalCount = activePackTotal,
                recommendedModule = nextModule,
                recommendedPack = nextPack,
                averageAccuracyPercent = avgAccuracy,
                completedSessionCount = completedSessions.size,
                llmState = llmState,
                itpTargetPreset = targetPreset.name,
                itpTargetScore = settings.itpTargetScore,
                itpTargetPresetLabel = targetPreset.label,
                latestItpFullScore = latestFullItpScore,
                latestItpCefrLabel = latestFullItpScore?.let {
                    if (itpLevel == ItpLevel.LEVEL_2) "Skala ITP Level 2" else ItpConversionTable.cefrForLevel1Score(it).labelId
                },
            )
        }
    }

    val uiState: StateFlow<HomeUiState> = combine(
        coreDataFlow,
        showSwitcher,
        showTargetSheet,
    ) { core, switcherOpen, targetOpen ->
        core.copy(showExamSwitcher = switcherOpen, showTargetSheet = targetOpen)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = HomeUiState(),
    )

    fun setSwitcherVisible(visible: Boolean) {
        showSwitcher.value = visible
    }

    fun setTargetSheetVisible(visible: Boolean) {
        showTargetSheet.value = visible
    }

    fun selectItpTarget(presetKey: String, score: Int) {
        viewModelScope.launch {
            preferences.setItpTarget(presetKey, score)
            showTargetSheet.value = false
        }
    }

    fun selectExam(examId: ExamId) {
        viewModelScope.launch {
            preferences.setSelectedExam(examId)
            showSwitcher.value = false
        }
    }

    fun startPrimaryAction(onOpenSession: (String) -> Unit) {
        val current = uiState.value
        val activeId = current.activeSessionId
        if (activeId != null) {
            onOpenSession(activeId)
            return
        }
        val pack = current.recommendedPack ?: return
        viewModelScope.launch {
            val session = sessionRepository.createOrResumePackSession(
                examId = current.selectedExam,
                packId = pack.packId,
                title = pack.title,
                mode = ExamMode.PRACTICE,
                durationMinutes = pack.durationMinutes,
            )
            onOpenSession(session.id)
        }
    }
}
