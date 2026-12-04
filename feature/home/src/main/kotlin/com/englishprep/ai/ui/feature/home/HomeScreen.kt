package com.englishprep.ai.ui.feature.home

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishprep.ai.domain.engines.LlmModelState
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.scoring.IndonesianTargetPreset
import com.englishprep.ai.ui.components.AppButton
import com.englishprep.ai.ui.components.ExamSelector
import com.englishprep.ai.ui.components.ModuleRow
import com.englishprep.ai.ui.components.PreferenceRow
import com.englishprep.ai.ui.components.ResponsiveScreenContainer
import com.englishprep.ai.ui.components.SectionHeading
import com.englishprep.ai.ui.components.rememberIsExpandedWidth
import com.englishprep.ai.ui.components.tabular
import com.englishprep.ai.ui.theme.AppSpacing
import com.englishprep.ai.ui.theme.LocalSemanticStatusColors
import com.englishprep.ai.ui.theme.MotionTokens
import kotlin.math.roundToInt

@Composable
fun HomeRoute(
    onOpenSession: (String) -> Unit,
    onOpenModule: (String) -> Unit,
    onOpenPractice: () -> Unit,
    onOpenChat: (String?) -> Unit,
    onOpenProfileAi: () -> Unit,
    onOpenVocab: () -> Unit = {},
    onOpenSamples: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    HomeScreen(
        state = state,
        onOpenSwitcher = { viewModel.setSwitcherVisible(true) },
        onDismissSwitcher = { viewModel.setSwitcherVisible(false) },
        onSelectExam = viewModel::selectExam,
        onPrimaryAction = { viewModel.startPrimaryAction(onOpenSession) },
        onOpenModule = onOpenModule,
        onOpenPractice = onOpenPractice,
        onOpenChat = { onOpenChat(null) },
        onOpenProfileAi = onOpenProfileAi,
        onOpenVocab = onOpenVocab,
        onOpenSamples = onOpenSamples,
        onOpenTargetSheet = { viewModel.setTargetSheetVisible(true) },
        onDismissTargetSheet = { viewModel.setTargetSheetVisible(false) },
        onSelectTarget = viewModel::selectItpTarget,
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    state: HomeUiState,
    onOpenSwitcher: () -> Unit,
    onDismissSwitcher: () -> Unit,
    onSelectExam: (ExamId) -> Unit,
    onPrimaryAction: () -> Unit,
    onOpenModule: (String) -> Unit,
    onOpenPractice: () -> Unit,
    onOpenChat: () -> Unit,
    onOpenProfileAi: () -> Unit,
    modifier: Modifier = Modifier,
    onOpenVocab: () -> Unit = {},
    onOpenSamples: () -> Unit = {},
    onOpenTargetSheet: () -> Unit = {},
    onDismissTargetSheet: () -> Unit = {},
    onSelectTarget: (String, Int) -> Unit = { _, _ -> },
) {
    if (state.isLoading) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val isExpanded = rememberIsExpandedWidth()

    ResponsiveScreenContainer(maxWidth = if (isExpanded) 960.dp else 720.dp, modifier = modifier) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = AppSpacing.md, vertical = AppSpacing.md),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.md),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
                    Text(
                        text = "English Prep",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.semantics { heading() },
                    )
                    ExamSelector(
                        activeExam = state.selectedExam,
                        onOpenSwitcher = onOpenSwitcher,
                    )
                }
            }

            item {
                val cleanHeroTitle = (state.activeSessionTitle ?: state.recommendedPack?.title ?: state.selectedExam.title)
                    .replace(" (PRACTICE)", "")
                    .replace(" (STRICT)", "")
                val progressLine = when {
                    state.activeSessionId != null && state.activeSessionTotalCount > 0 ->
                        "${state.activeSessionAnsweredCount} dari ${state.activeSessionTotalCount} soal"
                    state.recommendedPack != null ->
                        "${state.recommendedPack.availableCount} soal • ${state.recommendedPack.durationMinutes} mnt"
                    else -> null
                }

                val heroBlock: @Composable (Modifier) -> Unit = { blockMod ->
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = blockMod.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(AppSpacing.md)) {
                            Text(
                                text = cleanHeroTitle,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.semantics { heading() },
                            )
                            if (progressLine != null) {
                                Spacer(modifier = Modifier.height(AppSpacing.xs))
                                Text(
                                    text = progressLine,
                                    style = MaterialTheme.typography.bodyMedium.tabular(),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Spacer(modifier = Modifier.height(AppSpacing.md))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                                verticalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                if (state.activeSessionId != null || state.recommendedPack != null) {
                                    AppButton(
                                        text = if (state.activeSessionId != null) "Lanjutkan" else "Mulai Latihan",
                                        onClick = onPrimaryAction,
                                    )
                                }
                                TextButton(
                                    onClick = onOpenPractice,
                                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                ) {
                                    Text("Semua paket")
                                }
                            }
                        }
                    }
                }

                val progressSummaryRow: @Composable (Modifier) -> Unit = { sumMod ->
                    Column(modifier = sumMod.fillMaxWidth()) {
                        SectionHeading(text = "Progres belajar")
                        Spacer(modifier = Modifier.height(AppSpacing.xs))
                        Text(
                            text = if (state.averageAccuracyPercent != null && state.completedSessionCount > 0) {
                                "Akurasi: ${state.averageAccuracyPercent}% • ${state.completedSessionCount} sesi selesai"
                            } else {
                                "Belum ada sesi selesai"
                            },
                            style = MaterialTheme.typography.bodyLarge.tabular(),
                            color = if (state.averageAccuracyPercent != null) {
                                MaterialTheme.colorScheme.onSurface
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                        )
                    }
                }

                if (isExpanded) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(AppSpacing.lg),
                        verticalAlignment = Alignment.Top,
                    ) {
                        heroBlock(Modifier.weight(1.25f))
                        progressSummaryRow(Modifier.weight(0.75f).padding(top = AppSpacing.sm))
                    }
                } else {
                    heroBlock(Modifier)
                    Spacer(modifier = Modifier.height(AppSpacing.md))
                    progressSummaryRow(Modifier)
                }
            }

            if (state.selectedExam == ExamId.ITP_L1) {
                item {
                    ItpTargetReadinessSection(
                        targetLabel = state.itpTargetPresetLabel,
                        targetScore = state.itpTargetScore,
                        latestFullScore = state.latestItpFullScore,
                        latestCefrLabel = state.latestItpCefrLabel,
                        onEditTarget = onOpenTargetSheet,
                    )
                }
            }

            state.recommendedModule?.let { module ->
                item {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                    Spacer(modifier = Modifier.height(AppSpacing.md))
                    SectionHeading(text = "Pelajaran berikutnya")
                    Spacer(modifier = Modifier.height(AppSpacing.xs))
                    ModuleRow(
                        module = module,
                        masteryPercent = null,
                        onClick = { onOpenModule(module.id) },
                        contentPadding = PaddingValues(vertical = AppSpacing.sm + 4.dp),
                        showDivider = true,
                    )
                }
            }

            item {
                val tutorSubtitle = when (state.llmState) {
                    is LlmModelState.Ready -> "Bahas jawaban dan materi latihan"
                    is LlmModelState.Loading -> "Menyiapkan tutor…"
                    else -> "Cari penjelasan dari materi di perangkat"
                }
                PreferenceRow(
                    title = "Tutor belajar",
                    subtitle = tutorSubtitle,
                    onClick = onOpenChat,
                    trailing = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(AppSpacing.xs),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                            )
                        }
                    },
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                PreferenceRow(
                    title = "Kosakata & Flashcards",
                    subtitle = "260 istilah akademik, idiom, phrasal, irregular & spoken",
                    onClick = onOpenVocab,
                    trailing = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    },
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                PreferenceRow(
                    title = "Sampel Esai & Speaking",
                    subtitle = "54 model jawaban Band 8+, ide topik & timer cue card",
                    onClick = onOpenSamples,
                    trailing = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    },
                )
            }
        }
    }

    if (state.showExamSwitcher) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            sheetState = sheetState,
            onDismissRequest = onDismissSwitcher,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = AppSpacing.md, vertical = AppSpacing.sm),
            ) {
                SectionHeading(text = "Pilih Target Ujian")
                Spacer(modifier = Modifier.height(AppSpacing.sm))
                ExamId.entries.forEachIndexed { idx, exam ->
                    val selected = exam == state.selectedExam
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f) else MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = AppSpacing.minTouchTarget)
                            .clickable { onSelectExam(exam) },
                    ) {
                        Row(
                            modifier = Modifier.padding(AppSpacing.md),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = exam.title, style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = exam.subtitle,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            if (selected) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Aktif",
                                    tint = MaterialTheme.colorScheme.primary,
                                )
                            }
                        }
                    }
                    if (idx < ExamId.entries.lastIndex) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                    }
                }
                Spacer(modifier = Modifier.height(AppSpacing.lg))
            }
        }
    }

    if (state.showTargetSheet) {
        val targetSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        var customSliderValue by remember(state.itpTargetScore) {
            mutableFloatStateOf(state.itpTargetScore.toFloat())
        }
        val presets = remember {
            listOf(
                IndonesianTargetPreset.LPDP_AFIRMASI,
                IndonesianTargetPreset.BUMN_CPNS,
                IndonesianTargetPreset.LPDP_MAGISTER_DN,
                IndonesianTargetPreset.LPDP_DOKTOR_DN,
            )
        }
        ModalBottomSheet(
            sheetState = targetSheetState,
            onDismissRequest = onDismissTargetSheet,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = AppSpacing.md, vertical = AppSpacing.sm),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.xs),
            ) {
                SectionHeading(text = "Target Skor TOEFL ITP")
                Text(
                    text = "Pilih ambang beasiswa, karier, atau atur skor kustom (310–677).",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(AppSpacing.xs))
                presets.forEach { preset ->
                    val active = state.itpTargetPreset == preset.name && state.itpTargetScore == preset.defaultScore
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = if (active) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f) else MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = AppSpacing.minTouchTarget)
                            .semantics(mergeDescendants = true) {}
                            .clickable { onSelectTarget(preset.name, preset.defaultScore) },
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = AppSpacing.md, vertical = AppSpacing.sm),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = preset.label,
                                style = MaterialTheme.typography.titleSmall,
                                modifier = Modifier.weight(1f),
                            )
                            Text(
                                text = preset.defaultScore.toString(),
                                style = MaterialTheme.typography.titleSmall.tabular(),
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                }
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = AppSpacing.xs),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                )
                val roundedCustom = customSliderValue.roundToInt().coerceIn(310, 677)
                Text(
                    text = "Target kustom: $roundedCustom",
                    style = MaterialTheme.typography.titleSmall.tabular(),
                )
                Slider(
                    value = customSliderValue,
                    onValueChange = { customSliderValue = it },
                    valueRange = 310f..677f,
                    modifier = Modifier.fillMaxWidth(),
                )
                AppButton(
                    text = "Simpan target $roundedCustom",
                    onClick = { onSelectTarget(IndonesianTargetPreset.CUSTOM.name, roundedCustom) },
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(modifier = Modifier.height(AppSpacing.lg))
            }
        }
    }
}

@Composable
private fun ItpTargetReadinessSection(
    targetLabel: String,
    targetScore: Int,
    latestFullScore: Int?,
    latestCefrLabel: String?,
    onEditTarget: () -> Unit,
) {
    val statusColors = LocalSemanticStatusColors.current
    val targetFraction = if (latestFullScore != null && targetScore > 0) {
        (latestFullScore.toFloat() / targetScore.toFloat()).coerceIn(0f, 1f)
    } else 0f
    val animMs = if (statusColors.reduceMotion) 0 else MotionTokens.ScreenTransitionMs
    val animatedFraction by animateFloatAsState(
        targetValue = targetFraction,
        animationSpec = tween(durationMillis = animMs),
        label = "itpReadinessGauge",
    )
    val trackColor = MaterialTheme.colorScheme.outlineVariant
    val activeColor = if (latestFullScore != null && latestFullScore >= targetScore) {
        statusColors.success
    } else {
        MaterialTheme.colorScheme.primary
    }

    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
    Spacer(modifier = Modifier.height(AppSpacing.md))
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.md),
    ) {
        Box(
            modifier = Modifier.size(60.dp),
            contentAlignment = Alignment.Center,
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val stroke = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
                drawArc(
                    color = trackColor,
                    startAngle = -90f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = stroke,
                )
                if (animatedFraction > 0f) {
                    drawArc(
                        color = activeColor,
                        startAngle = -90f,
                        sweepAngle = 360f * animatedFraction,
                        useCenter = false,
                        style = stroke,
                    )
                }
            }
            Text(
                text = latestFullScore?.toString() ?: "—",
                style = MaterialTheme.typography.titleSmall.tabular(),
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "$targetLabel • Target $targetScore",
                style = MaterialTheme.typography.titleSmall.tabular(),
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(modifier = Modifier.height(2.dp))
            val detailText = if (latestFullScore != null) {
                val delta = latestFullScore - targetScore
                val gapText = if (delta >= 0) "+$delta di atas target" else "Kurang ${-delta} poin lagi"
                listOfNotNull(latestCefrLabel, gapText).joinToString(" • ")
            } else {
                "Belum ada simulasi penuh (140 soal)"
            }
            Text(
                text = detailText,
                style = MaterialTheme.typography.bodyMedium.tabular(),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        TextButton(
            onClick = onEditTarget,
            modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
        ) {
            Text("Ubah target")
        }
    }
}
