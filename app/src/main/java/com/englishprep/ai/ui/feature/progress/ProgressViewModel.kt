package com.englishprep.ai.ui.feature.progress

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishprep.ai.data.datastore.UserPreferencesRepository
import com.englishprep.ai.data.room.ExamSessionEntity
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ExamSection
import com.englishprep.ai.domain.models.MistakeRecordItem
import com.englishprep.ai.domain.repositories.ExamCatalogRepository
import com.englishprep.ai.domain.repositories.SessionProgressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@Immutable
data class SectionAccuracyRow(
    val section: String,
    val correct: Int,
    val total: Int,
    val percent: Int,
)

@Immutable
data class WeakModuleRow(
    val moduleId: String,
    val moduleTitle: String,
    val correct: Int,
    val attempts: Int,
    val percent: Int,
)

@Immutable
data class ProgressUiState(
    val isLoading: Boolean = true,
    val selectedExam: ExamId = ExamId.ITP_L1,
    val overallAccuracyPercent: Int? = null,
    val sectionRows: ImmutableList<SectionAccuracyRow> = persistentListOf(),
    val recentTrendPercents: ImmutableList<Int> = persistentListOf(),
    val recentSessions: ImmutableList<ExamSessionEntity> = persistentListOf(),
    val weakModules: ImmutableList<WeakModuleRow> = persistentListOf(),
    val mistakeItems: ImmutableList<MistakeRecordItem> = persistentListOf(),
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class ProgressViewModel @Inject constructor(
    private val preferences: UserPreferencesRepository,
    private val catalogRepository: ExamCatalogRepository,
    private val sessionRepository: SessionProgressRepository,
) : ViewModel() {

    val uiState: StateFlow<ProgressUiState> = preferences.settingsFlow.flatMapLatest { settings ->
        val exam = settings.selectedExam
        combine(
            catalogRepository.observeModules(exam),
            sessionRepository.observeSessions(exam),
            sessionRepository.observeEvaluations(exam),
            sessionRepository.observeStudyProgress(exam),
        ) { modules, sessions, evals, studyProgress ->
            val modulesById = modules.associateBy { it.id }
            val submitted = sessions.filter { it.state == "SUBMITTED" }
            val sectionGroups = evals.filter { it.section != "OVERALL" && it.rawTotal > 0 }
                .groupBy { it.section }
                .map { (sec, list) ->
                    val secEnum = ExamSection.entries.firstOrNull { it.name == sec }
                    val secLabel = when {
                        secEnum == ExamSection.STRUCTURE -> "Structure"
                        secEnum != null -> secEnum.label
                        else -> sec
                    }
                    val c = list.sumOf { it.rawCorrect }
                    val t = list.sumOf { it.rawTotal }
                    val pct = if (t > 0) (c * 100f / t).toInt() else 0
                    SectionAccuracyRow(secLabel, c, t, pct)
                }

            val overallEvals = evals.filter { it.section == "OVERALL" && it.rawTotal > 0 }
            val overallPct = if (overallEvals.isNotEmpty()) {
                val c = overallEvals.sumOf { it.rawCorrect }
                val t = overallEvals.sumOf { it.rawTotal }
                if (t > 0) (c * 100f / t).toInt() else null
            } else null

            val trend = overallEvals
                .sortedBy { it.createdAt }
                .takeLast(8)
                .map { if (it.rawTotal > 0) (it.rawCorrect * 100f / it.rawTotal).toInt() else 0 }

            val weakMods = studyProgress
                .filter { it.masteryEstimate < 0.8f }
                .sortedBy { it.masteryEstimate }
                .map { prog ->
                    WeakModuleRow(
                        moduleId = prog.moduleId,
                        moduleTitle = modulesById[prog.moduleId]?.title ?: prog.moduleId,
                        correct = prog.correct,
                        attempts = prog.attempts,
                        percent = (prog.masteryEstimate * 100).toInt(),
                    )
                }

            val wrongIds = sessionRepository.getRecentWrongQuestionIds(exam, 8)
            val mistakeBundle = if (wrongIds.isNotEmpty()) catalogRepository.loadQuestionsByIds(wrongIds) else null
            val mistakeItems = mistakeBundle?.questions.orEmpty().map { q ->
                MistakeRecordItem(
                    questionId = q.id,
                    prompt = q.prompt,
                    sectionLabel = q.section.label,
                    examId = exam,
                    moduleId = q.moduleId,
                )
            }

            ProgressUiState(
                isLoading = false,
                selectedExam = exam,
                overallAccuracyPercent = overallPct,
                sectionRows = sectionGroups.toPersistentList(),
                recentTrendPercents = trend.toPersistentList(),
                recentSessions = submitted.take(10).toPersistentList(),
                weakModules = weakMods.toPersistentList(),
                mistakeItems = mistakeItems.toPersistentList(),
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = ProgressUiState(),
    )

    fun retryMistakes(onOpenSession: (String) -> Unit) {
        val current = uiState.value
        val ids = current.mistakeItems.map { it.questionId }
        if (ids.isEmpty()) return
        viewModelScope.launch {
            val session = sessionRepository.createMistakeRetrySession(
                examId = current.selectedExam,
                questionIds = ids,
                title = "Ulangi Kesalahan • ${current.selectedExam.title}",
            )
            onOpenSession(session.id)
        }
    }
}
