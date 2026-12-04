package com.englishprep.ai.ui.feature.vocab

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishprep.ai.data.room.VocabReviewEntity
import com.englishprep.ai.domain.learning.ReviewRating
import com.englishprep.ai.domain.models.VocabCategory
import com.englishprep.ai.domain.models.VocabEntry
import com.englishprep.ai.domain.repositories.ExamCatalogRepository
import com.englishprep.ai.domain.repositories.SessionProgressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.persistentMapOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.collections.immutable.toImmutableMap
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@Immutable
data class VocabUiState(
    val isLoading: Boolean = true,
    val selectedCategory: VocabCategory? = null,
    val favoritesOnly: Boolean = false,
    val favoriteCount: Int = 0,
    val searchQuery: String = "",
    val isFlashcardMode: Boolean = false,
    val entries: ImmutableList<VocabEntry> = persistentListOf(),
    val reviewsById: ImmutableMap<String, VocabReviewEntity> = persistentMapOf(),
    val currentCardIndex: Int = 0,
    val cardRevealed: Boolean = false,
    val dueCount: Int = 0,
    val totalCount: Int = 0,
)

@HiltViewModel
class VocabViewModel @Inject constructor(
    private val catalogRepository: ExamCatalogRepository,
    private val sessionRepository: SessionProgressRepository,
) : ViewModel() {

    private val allEntriesFlow = MutableStateFlow<List<VocabEntry>>(emptyList())
    private val selectedCategoryFlow = MutableStateFlow<VocabCategory?>(null)
    private val favoritesOnlyFlow = MutableStateFlow(false)
    private val searchQueryFlow = MutableStateFlow("")
    private val isFlashcardModeFlow = MutableStateFlow(false)
    private val cardIndexFlow = MutableStateFlow(0)
    private val cardRevealedFlow = MutableStateFlow(false)

    init {
        viewModelScope.launch {
            allEntriesFlow.value = catalogRepository.loadVocabBank()
        }
    }

    val uiState: StateFlow<VocabUiState> = combine(
        allEntriesFlow,
        sessionRepository.observeVocabReviews(),
        combine(selectedCategoryFlow, favoritesOnlyFlow, searchQueryFlow, ::Triple),
        combine(isFlashcardModeFlow, cardIndexFlow, cardRevealedFlow, ::Triple),
    ) { allEntries, reviews, (category, favOnly, query), (flashcardMode, cardIdx, revealed) ->
        val reviewMap = reviews.associateBy { it.entryId }
        val now = System.currentTimeMillis()
        val trimmed = query.trim().lowercase()
        val favoriteCount = reviews.count { it.isFavorite }

        val filtered = allEntries.filter { entry ->
            val matchesCat = category == null || entry.category == category
            val matchesFav = !favOnly || (reviewMap[entry.id]?.isFavorite == true)
            val matchesQ = trimmed.isBlank() ||
                entry.term.lowercase().contains(trimmed) ||
                entry.indonesian.lowercase().contains(trimmed) ||
                entry.definition.lowercase().contains(trimmed)
            matchesCat && matchesFav && matchesQ
        }

        val ordered = if (flashcardMode) {
            filtered.sortedWith(
                compareBy<VocabEntry>(
                    { (reviewMap[it.id]?.nextReviewAt ?: 0L) > now },
                    { reviewMap[it.id]?.nextReviewAt ?: 0L },
                ),
            )
        } else {
            filtered
        }
        val dueCount = filtered.count { (reviewMap[it.id]?.nextReviewAt ?: 0L) <= now }
        val safeIdx = if (ordered.isEmpty()) 0 else cardIdx.coerceIn(0, ordered.lastIndex)

        VocabUiState(
            isLoading = allEntries.isEmpty(),
            selectedCategory = category,
            favoritesOnly = favOnly,
            favoriteCount = favoriteCount,
            searchQuery = query,
            isFlashcardMode = flashcardMode,
            entries = ordered.toImmutableList(),
            reviewsById = reviewMap.toImmutableMap(),
            currentCardIndex = safeIdx,
            cardRevealed = revealed,
            dueCount = dueCount,
            totalCount = allEntries.size,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = VocabUiState(),
    )

    fun selectCategory(category: VocabCategory?) {
        selectedCategoryFlow.value = category
        cardIndexFlow.value = 0
        cardRevealedFlow.value = false
    }

    fun toggleFavoritesFilter() {
        favoritesOnlyFlow.value = !favoritesOnlyFlow.value
        cardIndexFlow.value = 0
        cardRevealedFlow.value = false
    }

    fun toggleFavorite(entryId: String) {
        viewModelScope.launch {
            sessionRepository.toggleVocabFavorite(entryId)
        }
    }

    fun updateSearch(query: String) {
        searchQueryFlow.value = query
        cardIndexFlow.value = 0
        cardRevealedFlow.value = false
    }

    fun setFlashcardMode(enabled: Boolean) {
        isFlashcardModeFlow.value = enabled
        cardIndexFlow.value = 0
        cardRevealedFlow.value = false
    }

    fun toggleReveal() {
        cardRevealedFlow.value = !cardRevealedFlow.value
    }

    fun nextCard() {
        val total = uiState.value.entries.size
        if (total > 0) {
            cardIndexFlow.value = (cardIndexFlow.value + 1) % total
            cardRevealedFlow.value = false
        }
    }

    fun rateCard(entryId: String, rating: ReviewRating) {
        viewModelScope.launch {
            sessionRepository.recordVocabReview(entryId, rating)
            cardRevealedFlow.value = false
            val total = uiState.value.entries.size
            if (total > 1) {
                cardIndexFlow.value = (cardIndexFlow.value + 1) % total
            }
        }
    }
}
