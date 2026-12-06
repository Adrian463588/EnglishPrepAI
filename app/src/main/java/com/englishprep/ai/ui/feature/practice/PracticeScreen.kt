package com.englishprep.ai.ui.feature.practice

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishprep.ai.R
import com.englishprep.ai.domain.models.ContentPackSummary
import com.englishprep.ai.domain.models.IbtPracticeTask
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ExamMode
import com.englishprep.ai.domain.models.ExamSection
import com.englishprep.ai.ui.components.AppButton
import com.englishprep.ai.ui.components.InlineFeedback
import com.englishprep.ai.ui.components.PackageRow
import com.englishprep.ai.ui.components.ResponsiveScreenContainer
import com.englishprep.ai.ui.components.rememberIsExpandedWidth
import com.englishprep.ai.ui.theme.AppSpacing

@Composable
fun PracticeRoute(
    onOpenSession: (String) -> Unit,
    viewModel: PracticeViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val packLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
    ) { uri: Uri? ->
        uri?.let { viewModel.importPackSaf(it.toString()) }
    }

    PracticeScreen(
        state = state,
        onStartPractice = { pack -> viewModel.startPack(pack, ExamMode.PRACTICE, onOpenSession) },
        onStartStrict = { pack -> viewModel.startPack(pack, ExamMode.STRICT, onOpenSession) },
        onImportPack = { packLauncher.launch(arrayOf("application/json", "application/zip")) },
        onDismissMessage = viewModel::clearMessage,
        onRetry = viewModel::retryBundledContent,
        onSelectSection = viewModel::selectSection,
        onStartSectionPractice = { pack, sec -> viewModel.startSectionPractice(pack, sec, onOpenSession) },
        onStartTaskPractice = { pack, task -> viewModel.startSectionPractice(pack, task.section, onOpenSession, task) },
    )
}

@Composable
fun PracticeScreen(
    state: PracticeUiState,
    onStartPractice: (com.englishprep.ai.domain.models.ContentPackSummary) -> Unit,
    onStartStrict: (com.englishprep.ai.domain.models.ContentPackSummary) -> Unit,
    onImportPack: () -> Unit = {},
    onDismissMessage: () -> Unit,
    modifier: Modifier = Modifier,
    onRetry: () -> Unit = onImportPack,
    onSelectSection: (ExamSection?) -> Unit = {},
    onStartSectionPractice: (ContentPackSummary, ExamSection) -> Unit = { _, _ -> },
    onStartTaskPractice: (ContentPackSummary, IbtPracticeTask) -> Unit = { _, _ -> },
) {
    if (state.isLoading) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val isExpanded = rememberIsExpandedWidth()
    val pairedPacks = remember(state.packs) { state.packs.chunked(2) }
    val tasks = remember(state.selectedExam, state.selectedSection) {
        if (state.selectedExam == ExamId.IBT_2026) {
            IbtPracticeTask.entries.filter { it.section == state.selectedSection }
        } else {
            emptyList()
        }
    }
    var selectedTask by rememberSaveable(state.selectedExam, state.selectedSection) {
        mutableStateOf<IbtPracticeTask?>(null)
    }

    ResponsiveScreenContainer(maxWidth = if (isExpanded) 1040.dp else 720.dp, modifier = modifier) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().testTag("practice-packs"),
            contentPadding = PaddingValues(AppSpacing.md),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.md),
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Tryout ${state.selectedExam.title}",
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier
                            .weight(1f)
                            .semantics { heading() },
                    )
                }
                Spacer(modifier = Modifier.height(AppSpacing.xs))
                Text(
                    text = "Latihan memberi pembahasan langsung. Simulasi mengikuti batas waktu dan pemutaran.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(AppSpacing.sm))
                val sections = when (state.selectedExam) {
                    ExamId.ITP_L1, ExamId.ITP_L2 -> listOf(ExamSection.LISTENING, ExamSection.STRUCTURE, ExamSection.READING)
                    ExamId.IBT_2026, ExamId.IELTS_ACADEMIC, ExamId.IELTS_GENERAL -> listOf(
                        ExamSection.LISTENING,
                        ExamSection.READING,
                        ExamSection.WRITING,
                        ExamSection.SPEAKING,
                    )
                }
                LazyRow(
                    modifier = Modifier.testTag("practice-sections"),
                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.xs),
                ) {
                    item {
                        FilterChip(
                            selected = state.selectedSection == null,
                            onClick = { onSelectSection(null) },
                            label = { Text("Paket Penuh") },
                            modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                        )
                    }
                    items(sections, key = { it.name }) { sec ->
                        val label = if (sec == ExamSection.STRUCTURE) "Structure" else sec.label
                        FilterChip(
                            selected = state.selectedSection == sec,
                            onClick = { onSelectSection(sec) },
                            label = { Text(label) },
                            modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                        )
                    }
                }
            }

            if (tasks.isNotEmpty()) {
                item {
                    IbtTaskSelector(tasks = tasks, selected = selectedTask, onSelect = { selectedTask = it })
                    HorizontalDivider(Modifier.padding(top = AppSpacing.md))
                }
            }

            if (state.statusMessage != null || state.errorMessage != null) {
                item {
                    InlineFeedback(
                        visible = true,
                        isSuccess = state.errorMessage == null,
                        title = if (state.errorMessage == null) "Informasi" else "Tidak dapat dilanjutkan",
                        body = state.errorMessage ?: state.statusMessage.orEmpty(),
                        actionLabel = "Tutup",
                        onAction = onDismissMessage,
                    )
                }
            }

            if (state.packs.isEmpty()) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
                        Text("Belum ada paket soal untuk ujian ini.")
                        AppButton("Muat paket bawaan", onClick = onRetry)
                        AppButton("Pilih paket dari perangkat", onClick = onImportPack, outlined = true)
                    }
                }
            }

            val activeSection = state.selectedSection
            if (activeSection != null) {
                items(state.packs.filter { !it.isSupplementalReading }, key = { "sec_${it.packId}" }) { pack ->
                    val shortTitle = pack.title.substringBefore(" —")
                    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.xs)) {
                        Text(text = pack.title, style = MaterialTheme.typography.titleSmall)
                        Text(
                            text = pack.theme,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        AppButton(
                            text = if (selectedTask == null) {
                                "Latihan ${if (activeSection == ExamSection.STRUCTURE) "Structure" else activeSection.label} • $shortTitle"
                            } else {
                                stringResource(R.string.practice_start_ibt_task)
                            },
                            onClick = {
                                val task = selectedTask
                                if (task == null) onStartSectionPractice(pack, activeSection)
                                else onStartTaskPractice(pack, task)
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            } else if (isExpanded) {
                items(pairedPacks, key = { pair -> pair.first().packId }) { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(AppSpacing.md),
                    ) {
                        pair.forEach { pack ->
                            PackageRow(
                                pack = pack,
                                onPracticeClick = { onStartPractice(pack) },
                                onStrictClick = { onStartStrict(pack) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                        if (pair.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            } else {
                items(state.packs, key = { it.packId }) { pack ->
                    PackageRow(
                        pack = pack,
                        onPracticeClick = { onStartPractice(pack) },
                        onStrictClick = { onStartStrict(pack) },
                    )
                }
            }
        }
    }
}

@Composable
private fun IbtTaskSelector(
    tasks: List<IbtPracticeTask>,
    selected: IbtPracticeTask?,
    onSelect: (IbtPracticeTask?) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    val allTasks = stringResource(R.string.practice_all_tasks)
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.xs)) {
        Text(
            stringResource(R.string.practice_task_type),
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.semantics { heading() },
        )
        Box {
            OutlinedButton(
                onClick = { expanded = true },
                modifier = Modifier.fillMaxWidth().heightIn(min = AppSpacing.minTouchTarget),
            ) {
                Text(selected?.label ?: allTasks)
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                DropdownMenuItem(
                    text = { Text(allTasks) },
                    onClick = {
                        expanded = false
                        onSelect(null)
                    },
                )
                tasks.forEach { task ->
                    DropdownMenuItem(
                        text = { Text(task.label) },
                        onClick = {
                            expanded = false
                            onSelect(task)
                        },
                    )
                }
            }
        }
    }
}
