package com.englishprep.ai.ui.feature.samples

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishprep.ai.domain.models.SampleBankEntry
import com.englishprep.ai.domain.models.SampleCategory
import com.englishprep.ai.domain.repositories.ExamCatalogRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@Immutable
data class SampleBankUiState(
    val isLoading: Boolean = true,
    val selectedCategory: SampleCategory? = null,
    val searchQuery: String = "",
    val entries: ImmutableList<SampleBankEntry> = persistentListOf(),
    val expandedEntryId: String? = null,
    val totalCount: Int = 0,
)

@HiltViewModel
class SampleBankViewModel @Inject constructor(
    private val catalogRepository: ExamCatalogRepository,
) : ViewModel() {

    private val allEntriesFlow = MutableStateFlow<List<SampleBankEntry>>(emptyList())
    private val selectedCategoryFlow = MutableStateFlow<SampleCategory?>(null)
    private val searchQueryFlow = MutableStateFlow("")
    private val expandedEntryIdFlow = MutableStateFlow<String?>(null)

    init {
        viewModelScope.launch {
            allEntriesFlow.value = catalogRepository.loadSampleBank()
        }
    }

    val uiState: StateFlow<SampleBankUiState> = combine(
        allEntriesFlow,
        selectedCategoryFlow,
        searchQueryFlow,
        expandedEntryIdFlow,
    ) { allEntries, category, query, expandedId ->
        val trimmed = query.trim().lowercase()
        val filtered = allEntries.filter { entry ->
            val catMatch = category == null || entry.category == category
            val qMatch = trimmed.isBlank() ||
                entry.title.lowercase().contains(trimmed) ||
                entry.prompt.lowercase().contains(trimmed) ||
                entry.modelAnswer.lowercase().contains(trimmed) ||
                entry.keyVocabulary.any { it.lowercase().contains(trimmed) }
            catMatch && qMatch
        }
        SampleBankUiState(
            isLoading = allEntries.isEmpty(),
            selectedCategory = category,
            searchQuery = query,
            entries = filtered.toImmutableList(),
            expandedEntryId = expandedId,
            totalCount = allEntries.size,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = SampleBankUiState(),
    )

    fun selectCategory(category: SampleCategory?) {
        selectedCategoryFlow.value = category
    }

    fun updateSearch(query: String) {
        searchQueryFlow.value = query
    }

    fun toggleExpanded(entryId: String) {
        expandedEntryIdFlow.value = if (expandedEntryIdFlow.value == entryId) null else entryId
    }
}
