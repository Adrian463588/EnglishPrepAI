package com.englishprep.ai.ui.feature.samples

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishprep.ai.domain.models.SampleBankEntry
import com.englishprep.ai.domain.models.SampleCategory
import com.englishprep.ai.ui.components.ResponsiveScreenContainer
import com.englishprep.ai.ui.components.tabular
import com.englishprep.ai.ui.theme.AppSpacing
import kotlinx.coroutines.delay
import java.util.Locale

@Composable
fun SampleBankRoute(
    onBack: () -> Unit,
    onAskTutor: (String) -> Unit,
    viewModel: SampleBankViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var ttsReady by remember { mutableStateOf(false) }
    val tts = remember(context) {
        var engine: TextToSpeech? = null
        runCatching {
            engine = TextToSpeech(context) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    engine?.language = Locale.UK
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

    SampleBankScreen(
        state = state,
        onBack = onBack,
        onSelectCategory = viewModel::selectCategory,
        onSearchChange = viewModel::updateSearch,
        onToggleExpanded = viewModel::toggleExpanded,
        onAskTutor = onAskTutor,
        onSpeak = { phrase ->
            if (ttsReady) {
                runCatching { tts?.speak(phrase, TextToSpeech.QUEUE_FLUSH, null, "smp_${phrase.hashCode()}") }
            }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SampleBankScreen(
    state: SampleBankUiState,
    onBack: () -> Unit,
    onSelectCategory: (SampleCategory?) -> Unit,
    onSearchChange: (String) -> Unit,
    onToggleExpanded: (String) -> Unit,
    onAskTutor: (String) -> Unit,
    onSpeak: (String) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Sampel Esai & Speaking")
                        Text(
                            text = "${state.entries.size} dari ${state.totalCount} contoh Band 8+",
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
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = { Text("Cari topik esai, ide, atau cue card...") },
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
                    items(SampleCategory.entries, key = { it.name }) { cat ->
                        FilterChip(
                            selected = state.selectedCategory == cat,
                            onClick = { onSelectCategory(cat) },
                            label = { Text(cat.label) },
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
                                text = "Tidak ada sampel yang cocok dengan pencarian.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            if (state.searchQuery.isNotEmpty() || state.selectedCategory != null) {
                                Spacer(modifier = Modifier.height(AppSpacing.sm))
                                OutlinedButton(
                                    onClick = {
                                        onSearchChange("")
                                        onSelectCategory(null)
                                    },
                                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                ) {
                                    Text("Reset Filter")
                                }
                            }
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(AppSpacing.md),
                        verticalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                    ) {
                        items(state.entries, key = { it.id }) { entry ->
                            SampleBankCard(
                                entry = entry,
                                expanded = state.expandedEntryId == entry.id,
                                onToggleExpand = { onToggleExpanded(entry.id) },
                                onAskTutor = { onAskTutor("SAMPLE-${entry.id}") },
                                onSpeak = { onSpeak(entry.modelAnswer) },
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SampleBankCard(
    entry: SampleBankEntry,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    onAskTutor: () -> Unit,
    onSpeak: () -> Unit,
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(AppSpacing.md)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = AppSpacing.minTouchTarget)
                    .clickable(onClick = onToggleExpand),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${entry.category.label} • ${entry.bandTarget}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Text(
                        text = entry.title,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.semantics { heading() },
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = if (expanded) "Tutup detail" else "Buka detail",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Spacer(modifier = Modifier.height(AppSpacing.xs))
            Text(
                text = entry.prompt,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            if (expanded) {
                Spacer(modifier = Modifier.height(AppSpacing.sm))
                if (entry.bullets.isNotEmpty()) {
                    Text(
                        text = "Poin Panduan",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    entry.bullets.forEach { bullet ->
                        Text(
                            text = "• $bullet",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                    Spacer(modifier = Modifier.height(AppSpacing.sm))
                }

                if (entry.category == SampleCategory.SPEAKING_CUE_CARD && entry.speakSeconds > 0) {
                    CueCardPracticeTimer(
                        prepSeconds = entry.prepSeconds.coerceAtLeast(60),
                        speakSeconds = entry.speakSeconds,
                    )
                    Spacer(modifier = Modifier.height(AppSpacing.sm))
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                Spacer(modifier = Modifier.height(AppSpacing.sm))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Contoh Jawaban (${entry.bandTarget})",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    IconButton(
                        onClick = onSpeak,
                        modifier = Modifier.defaultMinSize(
                            minWidth = AppSpacing.minTouchTarget,
                            minHeight = AppSpacing.minTouchTarget,
                        ),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Dengarkan model jawaban",
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
                Text(
                    text = entry.modelAnswer,
                    style = MaterialTheme.typography.bodyLarge,
                )

                Spacer(modifier = Modifier.height(AppSpacing.sm))
                Text(
                    text = "Catatan Penguji: ${entry.examinerNotes}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                if (entry.keyVocabulary.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(AppSpacing.sm))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(AppSpacing.xs),
                        verticalArrangement = Arrangement.spacedBy(AppSpacing.xs),
                    ) {
                        entry.keyVocabulary.forEach { kw ->
                            AssistChip(
                                onClick = {},
                                label = { Text(kw) },
                            )
                        }
                    }
                }

                if (entry.followUpQuestions.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(AppSpacing.sm))
                    Text(
                        text = "Lanjutan Part 3 (Diskusi)",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    entry.followUpQuestions.forEachIndexed { idx, q ->
                        Text(
                            text = "${idx + 1}. $q",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(AppSpacing.xs))
                TextButton(
                    onClick = onAskTutor,
                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                ) {
                    Icon(Icons.AutoMirrored.Filled.Chat, contentDescription = null)
                    Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                    Text("Bahas Sampel Ini di Tutor")
                }
            }
        }
    }
}

@Composable
private fun CueCardPracticeTimer(
    prepSeconds: Int,
    speakSeconds: Int,
) {
    var phaseIsPrep by remember { mutableStateOf(true) }
    var remainingSeconds by remember(prepSeconds, speakSeconds) { mutableIntStateOf(prepSeconds) }
    var running by remember { mutableStateOf(false) }

    LaunchedEffect(running, phaseIsPrep) {
        while (running && remainingSeconds > 0) {
            delay(1_000L)
            remainingSeconds -= 1
            if (remainingSeconds == 0 && phaseIsPrep) {
                phaseIsPrep = false
                remainingSeconds = speakSeconds
            } else if (remainingSeconds == 0) {
                running = false
            }
        }
    }

    val mins = remainingSeconds / 60
    val secs = remainingSeconds % 60
    Surface(
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.sm),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.xs),
        ) {
            Text(
                text = if (phaseIsPrep) {
                    "Timer Persiapan (1 mnt) • %02d:%02d".format(mins, secs)
                } else {
                    "Timer Bicara Part 2 (2 mnt) • %02d:%02d".format(mins, secs)
                },
                style = MaterialTheme.typography.titleSmall.tabular(),
                color = MaterialTheme.colorScheme.primary,
            )
            Button(
                onClick = { running = !running },
                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = AppSpacing.minTouchTarget),
            ) {
                Text(if (running) "Jeda" else "Mulai Timer")
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.xs),
            ) {
                OutlinedButton(
                    onClick = {
                        running = false
                        phaseIsPrep = false
                        remainingSeconds = speakSeconds
                    },
                    modifier = Modifier.weight(1f).defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                ) {
                    Text("Langsung 2:00")
                }
                OutlinedButton(
                    onClick = {
                        running = false
                        phaseIsPrep = true
                        remainingSeconds = prepSeconds
                    },
                    modifier = Modifier.weight(1f).defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                ) {
                    Text("Reset")
                }
            }
        }
    }
}
