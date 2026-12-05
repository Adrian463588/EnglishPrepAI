package com.englishprep.ai.ui.feature.vocab

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishprep.ai.domain.learning.ReviewRating
import com.englishprep.ai.domain.models.VocabCategory
import com.englishprep.ai.domain.models.VocabEntry
import com.englishprep.ai.ui.components.ResponsiveScreenContainer
import com.englishprep.ai.ui.components.tabular
import com.englishprep.ai.ui.theme.AppSpacing
import java.util.Locale

@Composable
fun VocabFlashcardRoute(
    onBack: () -> Unit,
    viewModel: VocabViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var ttsReady by remember { mutableStateOf(false) }
    val tts = remember(context) {
        var engine: TextToSpeech? = null
        runCatching {
            engine = TextToSpeech(context) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    engine?.language = Locale.US
                    ttsReady = true
                }
            }
        }
        engine
    }

    DisposableEffect(tts) {
        onDispose {
            runCatching {
                tts?.stop()
                tts?.shutdown()
            }
        }
    }

    VocabFlashcardScreen(
        state = state,
        onBack = onBack,
        onSelectCategory = viewModel::selectCategory,
        onToggleFavoritesFilter = viewModel::toggleFavoritesFilter,
        onToggleFavorite = viewModel::toggleFavorite,
        onSearchChange = viewModel::updateSearch,
        onSetFlashcardMode = viewModel::setFlashcardMode,
        onRevealCard = viewModel::toggleReveal,
        onRateCard = viewModel::rateCard,
        onNextCard = viewModel::nextCard,
        onSpeak = { phrase ->
            if (ttsReady) {
                runCatching { tts?.speak(phrase, TextToSpeech.QUEUE_FLUSH, null, "vocab_${phrase.hashCode()}") }
            }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VocabFlashcardScreen(
    state: VocabUiState,
    onBack: () -> Unit,
    onSelectCategory: (VocabCategory?) -> Unit,
    onSearchChange: (String) -> Unit,
    onSetFlashcardMode: (Boolean) -> Unit,
    onRevealCard: () -> Unit,
    onRateCard: (String, ReviewRating) -> Unit,
    onNextCard: () -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier,
    onToggleFavoritesFilter: () -> Unit = {},
    onToggleFavorite: (String) -> Unit = {},
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Kosakata & Flashcards")
                        Text(
                            text = "${state.dueCount} jatuh tempo • ${state.totalCount} total",
                            style = MaterialTheme.typography.bodySmall.tabular(),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.defaultMinSize(
                            minWidth = AppSpacing.minTouchTarget,
                            minHeight = AppSpacing.minTouchTarget,
                        ),
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
            )
        },
        modifier = modifier,
    ) { padding ->
        if (state.isLoading) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        ResponsiveScreenContainer(maxWidth = 760.dp, modifier = Modifier.padding(padding)) {
            Column(modifier = Modifier.fillMaxSize()) {
                SingleChoiceSegmentedButtonRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = AppSpacing.md, vertical = AppSpacing.xs),
                ) {
                    SegmentedButton(
                        selected = !state.isFlashcardMode,
                        onClick = { onSetFlashcardMode(false) },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                        modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                    ) {
                        Text("Kamus (${state.entries.size})")
                    }
                    SegmentedButton(
                        selected = state.isFlashcardMode,
                        onClick = { onSetFlashcardMode(true) },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                        modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                    ) {
                        Text("Flashcards (${state.dueCount})")
                    }
                }

                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = { Text("Cari kata, idiom, atau arti...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = if (state.searchQuery.isNotEmpty()) {
                        {
                            IconButton(
                                onClick = { onSearchChange("") },
                                modifier = Modifier.defaultMinSize(
                                    minWidth = AppSpacing.minTouchTarget,
                                    minHeight = AppSpacing.minTouchTarget,
                                ),
                            ) {
                                Icon(Icons.Default.Close, contentDescription = "Hapus pencarian")
                            }
                        }
                    } else {
                        null
                    },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = AppSpacing.md, vertical = AppSpacing.xs),
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = AppSpacing.md, vertical = AppSpacing.xs),
                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.xs),
                ) {
                    item {
                        FilterChip(
                            selected = state.selectedCategory == null,
                            onClick = { onSelectCategory(null) },
                            label = { Text("Semua") },
                            modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                        )
                    }
                    items(VocabCategory.entries, key = { it.name }) { cat ->
                        FilterChip(
                            selected = state.selectedCategory == cat,
                            onClick = { onSelectCategory(cat) },
                            label = { Text(cat.label) },
                            modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                        )
                    }
                    item {
                        FilterChip(
                            selected = state.favoritesOnly,
                            onClick = onToggleFavoritesFilter,
                            label = { Text("Tersimpan (${state.favoriteCount})") },
                            modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                        )
                    }
                }

                if (state.entries.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize().padding(AppSpacing.lg),
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Tidak ada entri yang cocok dengan filter pencarian.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            if (state.searchQuery.isNotEmpty() || state.selectedCategory != null || state.favoritesOnly) {
                                Spacer(modifier = Modifier.height(AppSpacing.sm))
                                OutlinedButton(
                                    onClick = {
                                        onSearchChange("")
                                        onSelectCategory(null)
                                        if (state.favoritesOnly) onToggleFavoritesFilter()
                                    },
                                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                ) {
                                    Text("Reset Filter")
                                }
                            }
                        }
                    }
                } else if (state.isFlashcardMode) {
                    val card = state.entries[state.currentCardIndex.coerceIn(0, state.entries.lastIndex)]
                    val review = state.reviewsById[card.id]
                    FlashcardDeckPane(
                        entry = card,
                        positionLabel = "${state.currentCardIndex + 1} / ${state.entries.size}",
                        intervalLabel = review?.let { "Interval: ${it.intervalDays} hr" } ?: "Kartu baru",
                        isFavorite = review?.isFavorite == true,
                        revealed = state.cardRevealed,
                        onReveal = onRevealCard,
                        onSpeak = { onSpeak(card.term) },
                        onToggleFavorite = { onToggleFavorite(card.id) },
                        onRate = { rating -> onRateCard(card.id, rating) },
                        onSkip = onNextCard,
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(AppSpacing.md),
                        verticalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                    ) {
                        items(state.entries, key = { it.id }) { entry ->
                            VocabDictionaryRow(
                                entry = entry,
                                isFavorite = state.reviewsById[entry.id]?.isFavorite == true,
                                onToggleFavorite = { onToggleFavorite(entry.id) },
                                onSpeak = { onSpeak(entry.term) },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VocabDictionaryRow(
    entry: VocabEntry,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onSpeak: () -> Unit,
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.md),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.xs),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = entry.term,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.semantics { heading() },
                    )
                    Text(
                        text = "${entry.category.label} • ${entry.ipa}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
                IconButton(
                    onClick = onToggleFavorite,
                    modifier = Modifier.defaultMinSize(
                        minWidth = AppSpacing.minTouchTarget,
                        minHeight = AppSpacing.minTouchTarget,
                    ),
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                        contentDescription = if (isFavorite) "Hapus favorit ${entry.term}" else "Simpan favorit ${entry.term}",
                        tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                IconButton(
                    onClick = onSpeak,
                    modifier = Modifier.defaultMinSize(
                        minWidth = AppSpacing.minTouchTarget,
                        minHeight = AppSpacing.minTouchTarget,
                    ),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Dengarkan pelafalan ${entry.term}",
                        tint = MaterialTheme.colorScheme.primary,
                    )
                }
            }
            Text(
                text = entry.indonesian,
                style = MaterialTheme.typography.bodyLarge,
            )
            Text(
                text = entry.definition,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (entry.extraForms.isNotBlank()) {
                Text(
                    text = "Bentuk: ${entry.extraForms}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Text(
                text = "\"${entry.example}\"",
                style = MaterialTheme.typography.bodySmall,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun FlashcardDeckPane(
    entry: VocabEntry,
    positionLabel: String,
    intervalLabel: String,
    isFavorite: Boolean,
    revealed: Boolean,
    onReveal: () -> Unit,
    onSpeak: () -> Unit,
    onToggleFavorite: () -> Unit,
    onRate: (ReviewRating) -> Unit,
    onSkip: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.md),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "$positionLabel • ${entry.category.label}",
                style = MaterialTheme.typography.labelLarge.tabular(),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = intervalLabel,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
        }

        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 220.dp)
                .clickable(onClick = onReveal),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(AppSpacing.lg),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.sm),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = entry.term,
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier.weight(1f).semantics { heading() },
                    )
                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier.defaultMinSize(
                            minWidth = AppSpacing.minTouchTarget,
                            minHeight = AppSpacing.minTouchTarget,
                        ),
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                            contentDescription = if (isFavorite) "Hapus favorit ${entry.term}" else "Simpan favorit ${entry.term}",
                            tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    IconButton(
                        onClick = onSpeak,
                        modifier = Modifier.defaultMinSize(
                            minWidth = AppSpacing.minTouchTarget,
                            minHeight = AppSpacing.minTouchTarget,
                        ),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Dengarkan pelafalan ${entry.term}",
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
                Text(
                    text = entry.ipa,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
                if (!revealed) {
                    Spacer(modifier = Modifier.height(AppSpacing.md))
                    Text(
                        text = "Ketuk kartu untuk melihat arti dan contoh kalimat",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                } else {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
                    Text(
                        text = entry.indonesian,
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        text = entry.definition,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    if (entry.extraForms.isNotBlank()) {
                        Text(
                            text = "Bentuk: ${entry.extraForms}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    Text(
                        text = "\"${entry.example}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        if (!revealed) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
            ) {
                Button(
                    onClick = onReveal,
                    modifier = Modifier.weight(1f).defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                ) {
                    Text("Tampilkan Arti")
                }
                OutlinedButton(
                    onClick = onSkip,
                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                ) {
                    Text("Lewati")
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
            ) {
                OutlinedButton(
                    onClick = { onRate(ReviewRating.AGAIN) },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                    modifier = Modifier.weight(1f).defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                ) {
                    Text(ReviewRating.AGAIN.label)
                }
                OutlinedButton(
                    onClick = { onRate(ReviewRating.GOOD) },
                    modifier = Modifier.weight(1f).defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                ) {
                    Text(ReviewRating.GOOD.label)
                }
                Button(
                    onClick = { onRate(ReviewRating.EASY) },
                    modifier = Modifier.weight(1f).defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                ) {
                    Text(ReviewRating.EASY.label)
                }
            }
        }
    }
}
