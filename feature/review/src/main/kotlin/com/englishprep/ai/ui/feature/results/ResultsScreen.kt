package com.englishprep.ai.ui.feature.results

import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishprep.ai.domain.models.GradingOutcome
import com.englishprep.ai.domain.models.QuestionItem
import com.englishprep.ai.domain.models.TaskType
import com.englishprep.ai.ui.components.AppButton
import com.englishprep.ai.ui.components.ResponsiveScreenContainer
import com.englishprep.ai.ui.components.SectionHeading
import com.englishprep.ai.ui.components.tabular
import com.englishprep.ai.ui.theme.AppSpacing
import com.englishprep.ai.ui.theme.LocalSemanticStatusColors
import com.englishprep.ai.ui.theme.MotionTokens

@Composable
fun ResultsRoute(
    onBackHome: () -> Unit,
    onOpenModule: (String) -> Unit,
    onOpenRetrySession: (String) -> Unit,
    viewModel: ResultsViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    ResultsScreen(
        state = state,
        onBackHome = onBackHome,
        onOpenModule = onOpenModule,
        onRetryMistakes = { viewModel.retryMistakes(onOpenRetrySession) },
    )
}

private enum class ResultFilter(val label: String) {
    ALL("Semua"),
    WRONG("Salah"),
    SKIPPED("Dilewati"),
    FLAGGED("Ditandai"),
    CORRECT("Benar"),
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ResultsScreen(
    state: ResultsUiState,
    onBackHome: () -> Unit,
    onOpenModule: (String) -> Unit,
    onRetryMistakes: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var activeFilter by remember { mutableStateOf(ResultFilter.ALL) }
    val statusColors = LocalSemanticStatusColors.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tinjauan latihan") },
                navigationIcon = {
                    IconButton(
                        onClick = onBackHome,
                        modifier = Modifier.defaultMinSize(minWidth = AppSpacing.minTouchTarget, minHeight = AppSpacing.minTouchTarget),
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Tutup hasil")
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
        if (state.errorMessage != null) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Column(
                    modifier = Modifier.padding(AppSpacing.lg),
                    verticalArrangement = Arrangement.spacedBy(AppSpacing.md),
                ) {
                    Text(state.errorMessage)
                    AppButton("Kembali", onClick = onBackHome)
                }
            }
            return@Scaffold
        }

        val filteredRows = remember(state.rows, activeFilter) {
            state.rows.filter { row ->
                when (activeFilter) {
                    ResultFilter.ALL -> true
                    ResultFilter.WRONG -> row.outcome is GradingOutcome.Objective && !row.outcome.isCorrect && !row.outcome.isSkipped
                    ResultFilter.SKIPPED -> when (val out = row.outcome) {
                        is GradingOutcome.Objective -> out.isSkipped
                        is GradingOutcome.SubjectivePending -> row.userAnswer.isBlank() && !out.hasAudioRecording
                    }
                    ResultFilter.FLAGGED -> row.isFlagged
                    ResultFilter.CORRECT -> (row.outcome as? GradingOutcome.Objective)?.isCorrect == true
                }
            }
        }

        ResponsiveScreenContainer(maxWidth = 840.dp, modifier = Modifier.padding(padding)) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(AppSpacing.md),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.md),
            ) {
                item {
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(AppSpacing.md)) {
                            Text(
                                text = state.sessionTitle.replace(" (PRACTICE)", "").replace(" (STRICT)", ""),
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.semantics { heading() },
                            )
                            Spacer(modifier = Modifier.height(AppSpacing.xs))
                            val itpReport = state.itpScoreReport
                            val overall = state.overallEstimate
                            val scaledTotal = itpReport?.totalScaled
                            if (itpReport != null && scaledTotal != null) {
                                val scoreAnimMs = if (statusColors.reduceMotion) 0 else MotionTokens.ScreenTransitionMs
                                val displayedScaled by animateIntAsState(
                                    targetValue = scaledTotal,
                                    animationSpec = tween(durationMillis = scoreAnimMs),
                                    label = "itpScaledScoreCounter",
                                )
                                Text(
                                    text = "$displayedScaled",
                                    style = MaterialTheme.typography.headlineLarge.tabular(),
                                    color = MaterialTheme.colorScheme.primary,
                                )
                                val cefrTxt = itpReport.cefrLevel?.labelId
                                val targetLabelTxt = state.itpTargetLabel ?: "Target"
                                val deltaTxt = itpReport.targetDelta?.let { delta ->
                                    if (delta >= 0) "+$delta di atas $targetLabelTxt (${itpReport.targetScore})"
                                    else "Kurang ${-delta} poin dari $targetLabelTxt (${itpReport.targetScore})"
                                }
                                Text(
                                    text = listOfNotNull(cefrTxt, deltaTxt).joinToString(" • "),
                                    style = MaterialTheme.typography.titleSmall.tabular(),
                                    color = if (itpReport.meetsTarget) statusColors.success else MaterialTheme.colorScheme.onSurface,
                                )
                                Spacer(modifier = Modifier.height(AppSpacing.xs))
                                val rawLine = overall?.primaryEstimateLabel
                                    ?: "${itpReport.totalRawCorrect} dari ${itpReport.totalRawQuestions} benar"
                                Text(
                                    text = "$rawLine\n${itpReport.disclaimer}",
                                    style = MaterialTheme.typography.bodyMedium.tabular(),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            } else if (overall != null) {
                                Text(
                                    text = overall.primaryEstimateLabel,
                                    style = MaterialTheme.typography.headlineSmall.tabular(),
                                    color = MaterialTheme.colorScheme.primary,
                                )
                                Spacer(modifier = Modifier.height(AppSpacing.xs))
                                val answeredCount = overall.rawTotal - overall.skippedCount
                                Text(
                                    text = "Dijawab: $answeredCount/${overall.rawTotal} • Dilewati: ${overall.skippedCount}\n${overall.secondaryNote}",
                                    style = MaterialTheme.typography.bodyMedium.tabular(),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            } else {
                                Text(
                                    text = "Tinjau respons Anda dengan kriteria tiap tugas.",
                                    style = MaterialTheme.typography.titleMedium,
                                )
                            }
                            if (state.sectionSummaries.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(AppSpacing.sm))
                                state.sectionSummaries.forEach { (sec, txt) ->
                                    Text(
                                        text = "$sec: $txt",
                                        style = MaterialTheme.typography.bodyMedium.tabular(),
                                    )
                                }
                            }
                            if (state.wrongQuestionIds.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(AppSpacing.md))
                                AppButton(
                                    text = "Ulangi ${state.wrongQuestionIds.size} Soal Salah",
                                    onClick = onRetryMistakes,
                                )
                            }
                        }
                    }
                }

                item {
                    SectionHeading(text = "Pembahasan soal (${filteredRows.size}/${state.rows.size})")
                    Spacer(modifier = Modifier.height(AppSpacing.sm))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                        verticalArrangement = Arrangement.spacedBy(AppSpacing.xs),
                    ) {
                        ResultFilter.entries.forEach { f ->
                            FilterChip(
                                selected = activeFilter == f,
                                onClick = { activeFilter = f },
                                label = { Text(f.label) },
                                modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                            )
                        }
                    }
                }

                if (filteredRows.isEmpty()) {
                    item {
                        Text(
                            text = "Tidak ada butir soal pada kategori '${activeFilter.label}'.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }

                items(filteredRows, key = { it.question.id }) { row ->
                    val q = row.question
                    val objective = row.outcome as? GradingOutcome.Objective
                    val isCorrect = objective?.isCorrect == true
                    val statusMsg = when (val out = row.outcome) {
                        is GradingOutcome.Objective -> when {
                            out.isSkipped -> "Belum dijawab"
                            out.isCorrect -> "Benar"
                            else -> "Kurang tepat"
                        }
                        is GradingOutcome.SubjectivePending -> out.feedbackMessage
                    }
                    val tintColor = when {
                        isCorrect -> statusColors.success
                        objective == null || objective.isSkipped -> MaterialTheme.colorScheme.onSurfaceVariant
                        else -> MaterialTheme.colorScheme.error
                    }
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(AppSpacing.xs),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (objective != null && !objective.isSkipped) {
                                Icon(
                                    imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.ErrorOutline,
                                    contentDescription = null,
                                    tint = tintColor,
                                )
                                Spacer(modifier = Modifier.width(AppSpacing.xs))
                            }
                            Text(
                                text = statusMsg,
                                style = MaterialTheme.typography.labelLarge,
                                color = tintColor,
                                modifier = Modifier.weight(1f),
                            )
                            Text(
                                text = q.section.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Text(text = q.prompt, style = MaterialTheme.typography.bodyLarge)
                        if (row.userAnswer.isNotBlank()) {
                            Text(
                                text = "Jawaban Anda: ${q.displayAnswer(row.userAnswer)}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        if (objective != null && !objective.isCorrect) {
                            Text("Kunci jawaban: ${q.displayAnswer(q.answer.ifBlank {
                                q.acceptedAnswers.joinToString(" / ")
                            })}", style = MaterialTheme.typography.bodyMedium)
                        }
                        Text(
                            text = q.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        if (q.rubricCriteria.isNotEmpty()) {
                            Text("Kriteria penilaian", style = MaterialTheme.typography.titleSmall)
                            q.rubricCriteria.forEach { criterion ->
                                Text(criterion, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        if (!row.transcript.isNullOrBlank()) {
                            var showTranscript by remember(q.id) { mutableStateOf(false) }
                            TextButton(onClick = { showTranscript = !showTranscript }) {
                                Text(if (showTranscript) "Tutup transkrip" else "Baca transkrip")
                            }
                            if (showTranscript) Text(row.transcript, style = MaterialTheme.typography.bodyMedium)
                        }
                        if (q.rationaleSource.startsWith("ITP-MOD-") ||
                            q.rationaleSource.startsWith("IBT-MOD-") ||
                            q.rationaleSource.startsWith("IELTS-MOD-")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                            ) {
                                TextButton(
                                    onClick = { onOpenModule(q.rationaleSource) },
                                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                ) {
                                    Text("Pelajari Materi")
                                }
                            }
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                    }
                }
            }
        }
    }
}

private fun QuestionItem.displayAnswer(value: String): String {
    if (value.isBlank()) return "Belum dijawab"
    return when (taskType) {
        TaskType.CHOICE_SINGLE, TaskType.CHOICE_MULTI, TaskType.ERROR_IDENTIFICATION -> value.split("|").joinToString(", ") { key ->
            val option = key.singleOrNull()?.uppercaseChar()?.let { options.getOrNull(it - 'A') }
            if (option == null) key else "$key. $option"
        }
        TaskType.REORDER, TaskType.SENTENCE_BUILD, TaskType.MATCHING -> value.replace("|", " · ").replace("::", " → ")
        else -> value
    }
}
