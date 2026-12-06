package com.englishprep.ai.ui.feature.practice

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishprep.ai.data.datastore.UserPreferencesRepository
import com.englishprep.ai.data.room.AssetSeeder
import com.englishprep.ai.domain.models.ContentPackSummary
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ExamMode
import com.englishprep.ai.domain.models.ExamSection
import com.englishprep.ai.domain.models.IbtPracticeTask
import com.englishprep.ai.domain.repositories.AiAndImportRepository
import com.englishprep.ai.domain.repositories.ExamCatalogRepository
import com.englishprep.ai.domain.repositories.SessionProgressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@Immutable
data class PracticeUiState(
    val isLoading: Boolean = true,
    val selectedExam: ExamId = ExamId.ITP_L1,
    val selectedSection: ExamSection? = null,
    val packs: ImmutableList<ContentPackSummary> = persistentListOf(),
    val statusMessage: String? = null,
    val errorMessage: String? = null,
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class PracticeViewModel @Inject constructor(
    private val preferences: UserPreferencesRepository,
    private val catalogRepository: ExamCatalogRepository,
    private val sessionRepository: SessionProgressRepository,
    private val aiAndImportRepository: AiAndImportRepository,
    private val assetSeeder: AssetSeeder,
) : ViewModel() {

    private val feedback = MutableStateFlow<Pair<String?, String?>>(null to null)
    private val selectedSectionFlow = MutableStateFlow<ExamSection?>(null)

    val uiState: StateFlow<PracticeUiState> = preferences.settingsFlow.flatMapLatest { settings ->
        selectedSectionFlow.value = null
        combine(
            catalogRepository.observePacks(settings.selectedExam),
            selectedSectionFlow,
            feedback,
        ) { packs, sectionFilter, (status, err) ->
            PracticeUiState(
                isLoading = false,
                selectedExam = settings.selectedExam,
                selectedSection = sectionFilter,
                packs = packs.toPersistentList(),
                statusMessage = status,
                errorMessage = err,
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = PracticeUiState(),
    )

    fun selectSection(section: ExamSection?) {
        selectedSectionFlow.value = section
    }

    fun startSectionPractice(
        pack: ContentPackSummary,
        section: ExamSection,
        onOpenSession: (String) -> Unit,
        task: IbtPracticeTask? = null,
    ) {
        if (task != null && (pack.examId != ExamId.IBT_2026 || task.section != section)) return
        val label = task?.label ?: section.label
        viewModelScope.launch {
            try {
                val bundle = catalogRepository.loadPackBundle(pack.packId)
                val ids = bundle?.questions.orEmpty()
                    .filter { it.section == section && (task == null || task.matches(it)) }
                    .map { it.id }
                if (ids.isEmpty()) {
                    feedback.value = null to "Paket ini belum memiliki latihan $label. Pilih paket atau jenis soal lain."
                    return@launch
                }
                val session = sessionRepository.createMistakeRetrySession(
                    examId = pack.examId,
                    questionIds = ids,
                    title = "${pack.title} • $label (${ids.size} soal)",
                )
                onOpenSession(session.id)
            } catch (error: CancellationException) {
                throw error
            } catch (_: Exception) {
                feedback.value = null to "Latihan belum dapat dibuka. Coba lagi."
            }
        }
    }

    fun startPack(pack: ContentPackSummary, mode: ExamMode, onOpenSession: (String) -> Unit) {
        if (pack.isSupplementalReading && mode != ExamMode.PRACTICE) return
        viewModelScope.launch {
            val session = sessionRepository.createOrResumePackSession(
                examId = pack.examId,
                packId = pack.packId,
                title = pack.title,
                mode = mode,
                durationMinutes = pack.durationMinutes,
            )
            onOpenSession(session.id)
        }
    }

    fun importPackSaf(uriString: String) {
        viewModelScope.launch {
            feedback.value = "Memvalidasi paket soal..." to null
            aiAndImportRepository.importStudyPackViaSaf(uriString)
                .onSuccess { packTitle ->
                    feedback.value = "Paket '$packTitle' berhasil diimpor offline." to null
                }
                .onFailure { err ->
                    feedback.value = null to (err.message ?: "Impor paket gagal.")
                }
        }
    }

    fun clearMessage() {
        feedback.value = null to null
    }

    fun retryBundledContent() {
        viewModelScope.launch {
            feedback.value = "Membuka paket soal…" to null
            try {
                assetSeeder.seedIfNeeded()
                feedback.value = null to null
            } catch (cancel: CancellationException) {
                throw cancel
            } catch (_: Exception) {
                feedback.value = null to "Paket soal belum dapat dibuka. Coba lagi."
            }
        }
    }
}
