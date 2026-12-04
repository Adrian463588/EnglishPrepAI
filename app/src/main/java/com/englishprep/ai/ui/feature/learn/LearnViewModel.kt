package com.englishprep.ai.ui.feature.learn

import androidx.compose.runtime.Immutable
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishprep.ai.data.datastore.UserPreferencesRepository
import com.englishprep.ai.domain.engines.AudioPlaybackState
import com.englishprep.ai.domain.engines.AudioPlayer
import com.englishprep.ai.domain.grading.QuizGradingEngine
import com.englishprep.ai.domain.models.AudioSource
import com.englishprep.ai.domain.models.CourseModuleItem
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ExamSection
import com.englishprep.ai.domain.models.MaterialBankEntry
import com.englishprep.ai.domain.repositories.ExamCatalogRepository
import com.englishprep.ai.domain.repositories.SessionProgressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.ImmutableSet
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.persistentMapOf
import kotlinx.collections.immutable.persistentSetOf
import kotlinx.collections.immutable.toPersistentList
import kotlinx.collections.immutable.toPersistentMap
import kotlinx.collections.immutable.toPersistentSet
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@Immutable
data class LearnUiState(
    val isLoading: Boolean = true,
    val selectedExam: ExamId = ExamId.ITP_L1,
    val selectedSection: ExamSection? = null,
    val searchQuery: String = "",
    val bookmarkedOnly: Boolean = false,
    val materialBankOnly: Boolean = false,
    val bookmarkedIds: ImmutableSet<String> = persistentSetOf(),
    val lastReadModuleId: String? = null,
    val modules: ImmutableList<CourseModuleItem> = persistentListOf(),
    val masteryByModuleId: ImmutableMap<String, Int> = persistentMapOf(),
    val materialBankEntries: ImmutableList<MaterialBankEntry> = persistentListOf(),
    val expandedMaterialId: String? = null,
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class LearnViewModel @Inject constructor(
    private val preferences: UserPreferencesRepository,
    private val catalogRepository: ExamCatalogRepository,
    private val sessionRepository: SessionProgressRepository,
) : ViewModel() {

    private val sectionFilter = MutableStateFlow<ExamSection?>(null)
    private val searchQueryFilter = MutableStateFlow("")
    private val bookmarkFilter = MutableStateFlow(false)
    private val materialBankFilter = MutableStateFlow(false)
    private val expandedMaterialId = MutableStateFlow<String?>(null)

    val uiState: StateFlow<LearnUiState> = preferences.settingsFlow.flatMapLatest { settings ->
        combine(
            catalogRepository.observeModules(settings.selectedExam),
            sessionRepository.observeStudyProgress(settings.selectedExam),
            flow { emit(catalogRepository.getMaterialBankEntries(settings.selectedExam)) },
            combine(sectionFilter, searchQueryFilter, ::Pair),
            combine(bookmarkFilter, materialBankFilter, expandedMaterialId, ::Triple),
        ) { modules, progress, materials, (filter, query), (onlyBookmarked, onlyMaterialBank, expandedId) ->
            val trimmed = query.trim().lowercase()
            val filtered = modules.filter { mod ->
                val matchesSection = filter == null || mod.section == filter
                val matchesBookmark = !onlyBookmarked || mod.id in settings.bookmarkedModuleIds
                val matchesSearch = trimmed.isBlank() ||
                    mod.title.lowercase().contains(trimmed) ||
                    mod.objective.lowercase().contains(trimmed)
                matchesSection && matchesBookmark && matchesSearch
            }
            val filteredMaterials = materials.filter { entry ->
                (filter == null || entry.skill == "ALL" || entry.skill == filter.name) &&
                    (trimmed.isBlank() || entry.chapterTitle.lowercase().contains(trimmed) || entry.excerpt.lowercase().contains(trimmed))
            }
            val masteryMap = progress.associate { it.moduleId to (it.masteryEstimate * 100f).toInt() }
            LearnUiState(
                isLoading = false,
                selectedExam = settings.selectedExam,
                selectedSection = filter,
                searchQuery = query,
                bookmarkedOnly = onlyBookmarked,
                materialBankOnly = onlyMaterialBank,
                bookmarkedIds = settings.bookmarkedModuleIds.toPersistentSet(),
                lastReadModuleId = settings.lastReadModuleId,
                modules = filtered.toPersistentList(),
                masteryByModuleId = masteryMap.toPersistentMap(),
                materialBankEntries = filteredMaterials.toPersistentList(),
                expandedMaterialId = expandedId,
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = LearnUiState(),
    )

    fun selectSection(section: ExamSection?) {
        bookmarkFilter.value = false
        materialBankFilter.value = false
        sectionFilter.value = section
    }

    fun toggleBookmarkFilter() {
        materialBankFilter.value = false
        bookmarkFilter.value = !bookmarkFilter.value
    }

    fun selectMaterialBank() {
        bookmarkFilter.value = false
        sectionFilter.value = null
        materialBankFilter.value = !materialBankFilter.value
    }

    fun toggleMaterialExpanded(id: String) {
        expandedMaterialId.update { current -> if (current == id) null else id }
    }

    fun updateSearch(query: String) {
        searchQueryFilter.value = query
    }
}

@Immutable
data class ModuleDetailUiState(
    val isLoading: Boolean = true,
    val module: CourseModuleItem? = null,
    val isBookmarked: Boolean = false,
    val drillAnswers: ImmutableMap<String, String> = persistentMapOf(),
    val drillChecked: ImmutableMap<String, Boolean> = persistentMapOf(),
    val drillSavedMessage: String? = null,
    val audioState: AudioPlaybackState = AudioPlaybackState(),
)

@HiltViewModel
class ModuleDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val preferences: UserPreferencesRepository,
    private val catalogRepository: ExamCatalogRepository,
    private val sessionRepository: SessionProgressRepository,
    private val audioPlayer: AudioPlayer,
) : ViewModel() {

    private val moduleId: String = checkNotNull(savedStateHandle["moduleId"])
    private val _uiState = MutableStateFlow(ModuleDetailUiState())
    val uiState: StateFlow<ModuleDetailUiState> = combine(
        _uiState,
        audioPlayer.state,
        preferences.settingsFlow,
    ) { state, audio, settings ->
        state.copy(
            audioState = audio,
            isBookmarked = moduleId in settings.bookmarkedModuleIds,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = ModuleDetailUiState(),
    )

    init {
        viewModelScope.launch {
            preferences.setLastReadModule(moduleId)
            val module = catalogRepository.getModule(moduleId)
            _uiState.update { it.copy(isLoading = false, module = module) }
            module?.audioAssetPath?.let { relPath ->
                audioPlayer.prepare(
                    source = AudioSource.BundledAsset(relPath),
                    title = "Contoh Audio • ${module.id}",
                    maxReplays = null,
                )
            }
        }
    }

    fun toggleBookmark() {
        viewModelScope.launch {
            preferences.toggleModuleBookmark(moduleId)
        }
    }

    fun answerDrill(questionId: String, value: String) {
        _uiState.update { state ->
            state.copy(
                drillAnswers = (state.drillAnswers + (questionId to value)).toPersistentMap(),
                drillSavedMessage = null,
            )
        }
    }

    fun checkDrill(questionId: String, expectedAnswer: String, acceptedVariants: List<String>) {
        val current = QuizGradingEngine.normalizeText(_uiState.value.drillAnswers[questionId].orEmpty())
        val candidates = (acceptedVariants + expectedAnswer).map(QuizGradingEngine::normalizeText)
        val ok = current.isNotEmpty() && candidates.any { it == current }
        _uiState.update { state ->
            val updatedChecks = (state.drillChecked + (questionId to ok)).toPersistentMap()
            state.copy(drillChecked = updatedChecks)
        }
        val mod = _uiState.value.module ?: return
        val checks = _uiState.value.drillChecked
        if (checks.size == mod.drills.size) {
            val correctCount = checks.values.count { it }
            viewModelScope.launch {
                sessionRepository.recordModuleDrill(
                    examId = mod.examId,
                    moduleId = mod.id,
                    attempts = mod.drills.size,
                    correct = correctCount,
                )
                _uiState.update {
                    it.copy(drillSavedMessage = "Progres latihan tersimpan ($correctCount/${mod.drills.size} benar).")
                }
            }
        }
    }

    fun toggleAudio() = audioPlayer.togglePlayPause()
    fun replayAudio() = audioPlayer.replay()
    fun seekAudio(posMs: Long) = audioPlayer.seekTo(posMs)
    fun setAudioSpeed(speed: Float) = audioPlayer.setSpeed(speed)

    override fun onCleared() {
        audioPlayer.stop()
        super.onCleared()
    }
}
