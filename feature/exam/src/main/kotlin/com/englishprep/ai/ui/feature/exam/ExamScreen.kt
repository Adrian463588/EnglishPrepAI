package com.englishprep.ai.ui.feature.exam

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.DpSize
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishprep.ai.domain.engines.SttModelState
import com.englishprep.ai.domain.grading.QuizGradingEngine
import com.englishprep.ai.domain.models.ExamMode
import com.englishprep.ai.domain.models.ExamSection
import com.englishprep.ai.domain.models.GradingOutcome
import com.englishprep.ai.domain.models.PassageItem
import com.englishprep.ai.domain.models.QuestionItem
import com.englishprep.ai.domain.models.TaskType
import com.englishprep.ai.ui.components.AppButton
import com.englishprep.ai.ui.components.AudioPlayerBar
import com.englishprep.ai.ui.components.ExamTopBar
import com.englishprep.ai.ui.components.InteractiveErrorSentence
import com.englishprep.ai.ui.components.PassageReader
import com.englishprep.ai.ui.components.InlineFeedback
import com.englishprep.ai.ui.components.QuestionCard
import com.englishprep.ai.ui.components.ResponsiveScreenContainer
import com.englishprep.ai.ui.components.SectionHeading
import com.englishprep.ai.ui.components.SelectableOptionRow
import com.englishprep.ai.ui.components.formatTimeMs
import com.englishprep.ai.ui.components.tabular
import com.englishprep.ai.ui.theme.AppSpacing
import com.englishprep.ai.ui.theme.LocalSemanticStatusColors

@Composable
fun ExamRoute(
    onBack: () -> Unit,
    onCompleted: (String) -> Unit,
    viewModel: ExamViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(state.completedSessionId) {
        state.completedSessionId?.let(onCompleted)
    }
    ExamScreen(
        state = state,
        onBack = { viewModel.leave(onBack) },
        onSelectAnswer = viewModel::selectAnswer,
        onToggleMulti = viewModel::toggleMultiChoice,
        onSetMatching = viewModel::setMatchingPair,
        onAppendSequence = viewModel::appendSequenceItem,
        onRemoveLastSequence = viewModel::removeLastSequenceItem,
        onToggleFlag = viewModel::toggleFlag,
        onCheckPractice = viewModel::checkCurrentInPractice,
        onEvaluateSubjective = viewModel::evaluateSubjectiveDraft,
        onStartPrepCountdown = viewModel::startPrepCountdown,
        onStartRecording = viewModel::startSpeakingRecording,
        onStopRecording = viewModel::stopSpeakingRecordingAndTranscribe,
        onPlayOwnRecording = viewModel::playOwnRecording,
        onDeleteRecording = viewModel::deleteSpeakingRecording,
        onSpeakTts = viewModel::speakPromptViaTts,
        onNext = viewModel::nextQuestion,
        onPrev = viewModel::prevQuestion,
        onGoTo = viewModel::goToQuestion,
        onSetNavigator = viewModel::setNavigatorVisible,
        onSetPassageSheet = viewModel::setPassageSheetVisible,
        onToggleAudio = viewModel::toggleAudio,
        onReplayAudio = viewModel::replayAudio,
        onSeekAudio = viewModel::seekAudio,
        onSetAudioSpeed = viewModel::setAudioSpeed,
        onSubmit = viewModel::submitExam,
        onAdvanceSection = viewModel::advanceSection,
        onRetryLoad = viewModel::loadSession,
        onRetrySave = viewModel::retrySave,
        onDismissSaveError = viewModel::dismissSaveError,
        timer = { ExamTimer(viewModel.clock.collectAsStateWithLifecycle().value) },
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class, ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
fun ExamScreen(
    state: ExamUiState,
    onBack: () -> Unit,
    onSelectAnswer: (String, String) -> Unit,
    onToggleMulti: (String, String) -> Unit,
    onSetMatching: (String, String, String) -> Unit,
    onAppendSequence: (String, String) -> Unit,
    onRemoveLastSequence: (String) -> Unit,
    onToggleFlag: (String) -> Unit,
    onCheckPractice: () -> Unit,
    onEvaluateSubjective: () -> Unit,
    onStartPrepCountdown: (Int) -> Unit,
    onStartRecording: () -> Boolean,
    onStopRecording: () -> Unit,
    onPlayOwnRecording: (String) -> Unit,
    onDeleteRecording: (String) -> Unit = {},
    onSpeakTts: (String) -> Unit,
    onNext: () -> Unit,
    onPrev: () -> Unit,
    onGoTo: (Int) -> Unit,
    onSetNavigator: (Boolean) -> Unit,
    onSetPassageSheet: (Boolean) -> Unit,
    onToggleAudio: () -> Unit,
    onReplayAudio: () -> Unit,
    onSeekAudio: (Long) -> Unit,
    onSetAudioSpeed: (Float) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
    onAdvanceSection: () -> Unit = onNext,
    onRetryLoad: () -> Unit = onBack,
    onRetrySave: () -> Unit = {},
    onDismissSaveError: () -> Unit = {},
    timer: @Composable () -> Unit = {},
) {
    val context = LocalContext.current
    var showQuitDialog by remember { mutableStateOf(false) }
    var showSubmitConfirmDialog by remember { mutableStateOf(false) }
    var confirmSectionEnd by remember(state.sectionQuestions) { mutableStateOf(false) }
    var micDeniedNote by remember { mutableStateOf(false) }
    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        if (granted) {
            micDeniedNote = false
            onStartRecording()
        } else {
            micDeniedNote = true
        }
    }

    val config = LocalConfiguration.current
    val isExpanded = WindowSizeClass.calculateFromSize(
        DpSize(config.screenWidthDp.dp, config.screenHeightDp.dp),
    ).widthSizeClass == WindowWidthSizeClass.Expanded
    val compactWrapBottomBar = LocalDensity.current.fontScale >= 1.5f && config.screenWidthDp < 400
    val q = state.currentQuestion
    BackHandler(enabled = q != null) {
        if (!state.isSubmitting) showQuitDialog = true
    }

    Scaffold(
        topBar = {
            ExamTopBar(
                section = q?.section?.let { if (it == ExamSection.STRUCTURE) "Structure" else it.label } ?: state.examId.title,
                questionLabel = q?.let { "Soal ${state.currentIndex + 1} dari ${state.questions.size}" },
                progress = if (q == null) 0f else (state.currentIndex + 1f) / state.questions.size,
                isFlagged = q != null && q.id in state.flaggedIds,
                onBack = { if (q == null) onBack() else showQuitDialog = true },
                onToggleFlag = { q?.let { onToggleFlag(it.id) } },
                onOpenQuestions = { onSetNavigator(true) },
                timer = timer,
            )
        },
        bottomBar = {
            if (q != null) {
                Surface(
                    tonalElevation = 2.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .imePadding(),
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        HorizontalDivider()
                        val showCheck = state.mode == ExamMode.PRACTICE &&
                            q.taskType !in listOf(TaskType.WRITING_RESPONSE, TaskType.SPEAKING_RESPONSE)
                        val isLast = state.currentIndex >= state.questions.lastIndex
                        val endsSection = !isLast && state.sectionQuestions?.last == state.currentIndex
                        val backButton: @Composable () -> Unit = {
                            OutlinedButton(
                                onClick = onPrev,
                                enabled = state.currentIndex > (state.sectionQuestions?.first ?: 0) && !state.isSubmitting,
                                modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                            ) {
                                Text("Kembali", maxLines = 1)
                            }
                        }
                        val checkButton: @Composable () -> Unit = {
                            OutlinedButton(
                                onClick = onCheckPractice,
                                enabled = state.answers[q.id]?.isNotBlank() == true && !state.isSubmitting,
                                modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                            ) {
                                Text("Periksa", maxLines = 1)
                            }
                        }
                        val nextOrSubmitButton: @Composable () -> Unit = {
                            AppButton(
                                text = when {
                                    state.isSubmitting -> "Menyimpan…"
                                    isLast -> "Selesai"
                                    endsSection -> "Bagian berikutnya"
                                    else -> "Lanjut"
                                },
                                enabled = !state.isSubmitting,
                                hapticOnTap = isLast,
                                onClick = {
                                    when {
                                        isLast -> showSubmitConfirmDialog = true
                                        endsSection -> confirmSectionEnd = true
                                        else -> onNext()
                                    }
                                },
                            )
                        }

                        if (compactWrapBottomBar) {
                            FlowRow(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .widthIn(max = 840.dp)
                                    .padding(horizontal = AppSpacing.md, vertical = AppSpacing.sm),
                                horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                                verticalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                            ) {
                                backButton()
                                if (showCheck) checkButton()
                                nextOrSubmitButton()
                            }
                        } else {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .widthIn(max = 840.dp)
                                    .padding(horizontal = AppSpacing.md, vertical = AppSpacing.sm),
                                horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                backButton()
                                if (showCheck) checkButton()
                                Spacer(modifier = Modifier.weight(1f))
                                nextOrSubmitButton()
                            }
                        }
                    }
                }
            }
        },
        modifier = modifier,
    ) { padding ->
        if (state.isLoading || q == null) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                if (state.isLoading) {
                    CircularProgressIndicator()
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(AppSpacing.lg)) {
                        Text(text = state.errorMessage ?: "Tidak ada soal tersedia.")
                        Spacer(modifier = Modifier.height(AppSpacing.md))
                        AppButton(text = "Coba lagi", onClick = onRetryLoad)
                    }
                }
            }
            return@Scaffold
        }

        val passage = state.currentPassage
        val questionPane: @Composable (Modifier, Boolean) -> Unit = { paneModifier, showPassageLink ->
            key(q.id) {
                QuestionBodyPane(
                    state = state,
                    q = q,
                    currentPassage = passage.takeIf { showPassageLink },
                    micDeniedNote = micDeniedNote,
                    onOpenPassageSheet = { onSetPassageSheet(true) },
                    onSelectAnswer = onSelectAnswer,
                    onToggleMulti = onToggleMulti,
                    onSetMatching = onSetMatching,
                    onAppendSequence = onAppendSequence,
                    onRemoveLastSequence = onRemoveLastSequence,
                    onEvaluateSubjective = onEvaluateSubjective,
                    onStartPrepCountdown = onStartPrepCountdown,
                    onRequestMicAndRecord = {
                        val ok = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                            PackageManager.PERMISSION_GRANTED
                        if (ok) onStartRecording() else micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                    },
                    onStopRecording = onStopRecording,
                    onPlayOwnRecording = onPlayOwnRecording,
                    onDeleteRecording = onDeleteRecording,
                    onSpeakTts = onSpeakTts,
                    onToggleAudio = onToggleAudio,
                    onReplayAudio = onReplayAudio,
                    onSeekAudio = onSeekAudio,
                    onSetAudioSpeed = onSetAudioSpeed,
                    modifier = paneModifier,
                )
            }
        }
        if (isExpanded && passage != null) {
            Row(modifier = Modifier.fillMaxSize().padding(padding)) {
                val passageModifier = Modifier.weight(0.45f).fillMaxHeight().padding(AppSpacing.md)
                key(passage.id) {
                    PassageReader(passage = passage, modifier = passageModifier)
                }
                questionPane(Modifier.weight(0.55f).fillMaxHeight(), false)
            }
        } else {
            ResponsiveScreenContainer(maxWidth = 760.dp, modifier = Modifier.padding(padding)) {
                questionPane(Modifier.fillMaxSize(), true)
            }
        }
    }

    if (showQuitDialog) {
        AlertDialog(
            onDismissRequest = { showQuitDialog = false },
            title = { Text("Keluar dari sesi?") },
            text = { Text("Jawaban yang sudah dipilih tersimpan otomatis di perangkat dan dapat dilanjutkan kembali.") },
            confirmButton = {
                TextButton(onClick = {
                    showQuitDialog = false
                    onBack()
                }) { Text("Keluar") }
            },
            dismissButton = {
                TextButton(onClick = { showQuitDialog = false }) { Text("Batal") }
            },
        )
    }

    if (confirmSectionEnd) {
        AlertDialog(
            onDismissRequest = { confirmSectionEnd = false },
            title = { Text("Lanjut ke bagian berikutnya?") },
            text = { Text("Bagian ini akan ditutup setelah Anda melanjutkan.") },
            confirmButton = {
                TextButton(onClick = {
                    confirmSectionEnd = false
                    onAdvanceSection()
                }) { Text("Lanjut") }
            },
            dismissButton = { TextButton(onClick = { confirmSectionEnd = false }) { Text("Periksa lagi") } },
        )
    }

    if (state.saveError != null) {
        AlertDialog(
            onDismissRequest = onDismissSaveError,
            title = { Text("Perubahan belum tersimpan") },
            text = { Text(state.saveError) },
            confirmButton = { TextButton(onClick = onRetrySave) { Text("Coba lagi") } },
            dismissButton = { TextButton(onClick = onDismissSaveError) { Text("Tutup") } },
        )
    }

    if (showSubmitConfirmDialog) {
        val answeredCount = state.questions.count { !state.answers[it.id].isNullOrBlank() || it.id in state.recordingPaths }
        val unansweredCount = (state.questions.size - answeredCount).coerceAtLeast(0)
        AlertDialog(
            onDismissRequest = { showSubmitConfirmDialog = false },
            title = { Text("Kumpulkan jawaban sekarang?") },
            text = {
                Text(
                    if (unansweredCount > 0) {
                        "Soal terjawab: $answeredCount/${state.questions.size}. Masih ada $unansweredCount soal kosong yang akan dihitung dilewati."
                    } else {
                        "Semua ${state.questions.size} soal telah dijawab. Lanjut hitung skor non-resmi?"
                    },
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    showSubmitConfirmDialog = false
                    onSubmit()
                }) { Text("Kumpulkan Sekarang") }
            },
            dismissButton = {
                TextButton(onClick = { showSubmitConfirmDialog = false }) { Text("Periksa Lagi") }
            },
        )
    }

    if (state.showNavigator) {
        val navSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            sheetState = navSheetState,
            onDismissRequest = { onSetNavigator(false) },
        ) {
            QuestionNavigatorSheetContent(
                questions = state.questions,
                answers = state.answers,
                flaggedIds = state.flaggedIds,
                currentIndex = state.currentIndex,
                onSelectQuestion = onGoTo,
                availableIndices = state.sectionQuestions,
            )
        }
    }

    val passageModal = state.currentPassage
    if (!isExpanded && state.showPassageSheet && passageModal != null) {
        val passageSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            sheetState = passageSheetState,
            onDismissRequest = { onSetPassageSheet(false) },
        ) {
            PassageReader(
                passage = passageModal,
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .heightIn(max = 560.dp)
                    .padding(AppSpacing.md),
            )
        }
    }
}

@Composable
private fun ExamTimer(clock: ExamClock) {
    val timer = formatTimeMs(clock.remainingMs ?: clock.elapsedMs)
    Text(
        text = timer,
        style = MaterialTheme.typography.labelLarge.tabular(),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.semantics {
            contentDescription = if (clock.remainingMs == null) "Waktu berlalu $timer" else "Waktu tersisa $timer"
        },
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun QuestionBodyPane(
    state: ExamUiState,
    q: QuestionItem,
    currentPassage: PassageItem?,
    micDeniedNote: Boolean,
    onOpenPassageSheet: () -> Unit,
    onSelectAnswer: (String, String) -> Unit,
    onToggleMulti: (String, String) -> Unit,
    onSetMatching: (String, String, String) -> Unit,
    onAppendSequence: (String, String) -> Unit,
    onRemoveLastSequence: (String) -> Unit,
    onEvaluateSubjective: () -> Unit,
    onStartPrepCountdown: (Int) -> Unit,
    onRequestMicAndRecord: () -> Unit,
    onStopRecording: () -> Unit,
    onPlayOwnRecording: (String) -> Unit,
    onDeleteRecording: (String) -> Unit,
    onSpeakTts: (String) -> Unit,
    onToggleAudio: () -> Unit,
    onReplayAudio: () -> Unit,
    onSeekAudio: (Long) -> Unit,
    onSetAudioSpeed: (Float) -> Unit,
    modifier: Modifier = Modifier,
) {
    val userAnswer = state.answers[q.id].orEmpty()
    val isPractice = state.mode == ExamMode.PRACTICE
    val displayedAsset = q.audioAssetId?.let { state.assets[it] }
    var showTranscript by remember(q.id) { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(AppSpacing.md),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.md),
    ) {
        if (currentPassage != null) {
            item {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = AppSpacing.minTouchTarget)
                        .clickable(onClick = onOpenPassageSheet),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = AppSpacing.md, vertical = AppSpacing.sm + 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                        Text(
                            text = "Baca teks: ${currentPassage.title}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                        Text(
                            text = "Buka",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
            }
        }

        if (displayedAsset != null) {
            item {
                AudioPlayerBar(
                    title = "Audio ${q.section.label}",
                    isPlaying = state.audioState.isPlaying,
                    positionMs = state.audioState.positionMs,
                    durationMs = state.audioState.durationMs,
                    speed = state.audioState.speed,
                    allowSpeedControl = isPractice,
                    allowSeek = isPractice,
                    replaysUsed = if (isPractice) state.audioState.replaysUsed else if (displayedAsset.id in state.heardAudioIds) 1 else 0,
                    maxReplays = if (isPractice) null else 1,
                    errorMessage = state.audioState.errorMessage,
                    onTogglePlay = onToggleAudio,
                    onReplay = onReplayAudio,
                    onSeekTo = onSeekAudio,
                    onChangeSpeed = onSetAudioSpeed,
                )
                if (isPractice && displayedAsset.caption.isNotBlank()) {
                    TextButton(
                        onClick = { showTranscript = !showTranscript },
                        modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                    ) {
                        Text(if (showTranscript) "Tutup transkrip" else "Baca transkrip")
                    }
                    if (showTranscript) {
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = displayedAsset.caption,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(AppSpacing.md),
                            )
                        }
                    }
                }
            }
        }

        item {
            QuestionCard(
                headerLabel = null,
                prompt = if (q.taskType == TaskType.ERROR_IDENTIFICATION) "" else q.prompt,
            ) {
                when (q.taskType) {
                    TaskType.CHOICE_SINGLE -> {
                        q.options.forEach { opt ->
                            val selected = userAnswer == opt
                            SelectableOptionRow(
                                selected = selected,
                                label = opt,
                                role = Role.RadioButton,
                                onClick = { onSelectAnswer(q.id, opt) },
                            ) {
                                RadioButton(selected = selected, onClick = null)
                            }
                        }
                    }

                    TaskType.ERROR_IDENTIFICATION -> {
                        InteractiveErrorSentence(
                            prompt = q.prompt,
                            options = q.options,
                            selectedOption = userAnswer,
                            onSelectOption = { opt -> onSelectAnswer(q.id, opt) },
                        )
                        Spacer(modifier = Modifier.height(AppSpacing.xs))
                        Text(
                            text = "Ketuk frasa bergaris bawah [A]–[D] di atas atau pilih di bawah:",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(modifier = Modifier.height(AppSpacing.md))
                        q.options.forEach { opt ->
                            val selected = userAnswer == opt
                            SelectableOptionRow(
                                selected = selected,
                                label = opt,
                                role = Role.RadioButton,
                                onClick = { onSelectAnswer(q.id, opt) },
                            ) {
                                RadioButton(selected = selected, onClick = null)
                            }
                        }
                    }

                    TaskType.CHOICE_MULTI -> {
                        val chosen = userAnswer.split("|").filter { it.isNotBlank() }.toSet()
                        q.options.forEach { opt ->
                            val checked = opt in chosen
                            SelectableOptionRow(
                                selected = checked,
                                label = opt,
                                role = Role.Checkbox,
                                onClick = { onToggleMulti(q.id, opt) },
                            ) {
                                Checkbox(checked = checked, onCheckedChange = null)
                            }
                        }
                    }

                    TaskType.FILL_BLANK -> {
                        OutlinedTextField(
                            value = userAnswer,
                            onValueChange = { onSelectAnswer(q.id, it) },
                            label = {
                                Text(q.maxWords?.let { "Ketik jawaban (maks. $it kata)" } ?: "Ketik jawaban Anda")
                            },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }

                    TaskType.MATCHING -> {
                        val currentMap = userAnswer.split("|")
                            .filter { it.contains("::") }
                            .associate {
                                val p = it.split("::", limit = 2)
                                p[0] to p.getOrElse(1) { "" }
                            }
                        q.pairs.forEach { pair ->
                            Text(
                                text = pair.left,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Spacer(modifier = Modifier.height(AppSpacing.xs))
                            pair.rightOptions.forEach { right ->
                                val selected = currentMap[pair.left] == right
                                SelectableOptionRow(
                                    selected = selected,
                                    label = right,
                                    role = Role.RadioButton,
                                    onClick = { onSetMatching(q.id, pair.left, right) },
                                ) {
                                    RadioButton(selected = selected, onClick = null)
                                }
                            }
                            Spacer(modifier = Modifier.height(AppSpacing.sm))
                        }
                    }

                    TaskType.REORDER,
                    TaskType.SENTENCE_BUILD -> {
                        val chosen = userAnswer.split("|").filter { it.isNotBlank() }
                        val remaining = q.options.filterNot { it in chosen }
                        Text(
                            text = if (chosen.isEmpty()) "Susunan Anda akan muncul di sini." else chosen.joinToString(" "),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Spacer(modifier = Modifier.height(AppSpacing.sm))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                            verticalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                        ) {
                            remaining.forEach { item ->
                                FilterChip(
                                    selected = false,
                                    onClick = { onAppendSequence(q.id, item) },
                                    label = { Text(item) },
                                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                )
                            }
                        }
                        if (chosen.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(AppSpacing.sm))
                            Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
                                TextButton(
                                    onClick = { onRemoveLastSequence(q.id) },
                                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                ) { Text("Hapus Terakhir") }
                                TextButton(
                                    onClick = { onSelectAnswer(q.id, "") },
                                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                ) { Text("Reset") }
                            }
                        }
                    }

                    TaskType.WRITING_RESPONSE -> {
                        val wc = QuizGradingEngine.countWords(userAnswer)
                        val minW = q.minWords ?: 50
                        var showRubric by remember(q.id) { mutableStateOf(false) }
                        val criteria = remember(q.id) {
                            q.rubricCriteria.ifEmpty {
                                listOf("Task response", "Coherence & cohesion", "Lexical precision", "Grammatical accuracy")
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "Jumlah kata: $wc / min. $minW kata • Disimpan otomatis",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (wc >= minW) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.weight(1f),
                            )
                            TextButton(
                                onClick = { showRubric = !showRubric },
                                modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                            ) {
                                Text(if (showRubric) "Tutup Rubrik" else "Panduan Rubrik")
                            }
                        }
                        if (showRubric) {
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text(
                                    text = "Kriteria penilaian lokal (non-resmi): ${criteria.joinToString(" • ")}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(AppSpacing.md),
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(AppSpacing.sm))
                        OutlinedTextField(
                            value = userAnswer,
                            onValueChange = { onSelectAnswer(q.id, it) },
                            label = { Text("Tulis jawaban Anda di sini") },
                            minLines = 5,
                            modifier = Modifier.fillMaxWidth(),
                        )
                        Spacer(modifier = Modifier.height(AppSpacing.sm))
                        AppButton(
                            text = if (state.isEvaluatingAi) "Mengevaluasi..." else "Evaluasi Draf (Non-Resmi)",
                            enabled = userAnswer.isNotBlank() && !state.isEvaluatingAi,
                            outlined = true,
                            onClick = onEvaluateSubjective,
                        )
                        state.aiFeedbackByQuestion[q.id]?.let { fb ->
                            Spacer(modifier = Modifier.height(AppSpacing.sm))
                            InlineFeedback(
                                visible = true,
                                isSuccess = true,
                                title = "Umpan Balik Pelatih Lokal (Non-Resmi)",
                                body = fb,
                            )
                        }
                    }

                    TaskType.SPEAKING_RESPONSE,
                    TaskType.LISTEN_REPEAT -> {
                        if (q.prepSeconds > 0) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                            ) {
                                OutlinedButton(
                                    onClick = { onStartPrepCountdown(q.prepSeconds) },
                                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                ) {
                                    Text(
                                        state.prepCountdownSec?.let { "Persiapan: ${it}d" }
                                            ?: "Mulai Timer Persiapan (${q.prepSeconds}d)",
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(AppSpacing.sm))
                        }
                        val referenceText = q.referenceText
                        if (isPractice && q.taskType == TaskType.LISTEN_REPEAT && referenceText != null) {
                            TextButton(
                                onClick = { onSpeakTts(referenceText) },
                                modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                            ) {
                                Text("Putar suara contoh")
                            }
                        }

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                            verticalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                        ) {
                            if (state.recordingState.isRecording) {
                                AppButton(
                                    text = "Stop Rekam (${formatTimeMs(state.recordingState.elapsedMs)})",
                                    onClick = onStopRecording,
                                )
                            } else {
                                AppButton(
                                    text = "Rekam Jawaban (${q.speakSeconds}d)",
                                    onClick = onRequestMicAndRecord,
                                )
                            }
                            if (state.recordingPaths.containsKey(q.id)) {
                                OutlinedButton(
                                    onClick = { onPlayOwnRecording(q.id) },
                                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                ) {
                                    Icon(Icons.Default.PlayArrow, contentDescription = null)
                                    Spacer(modifier = Modifier.width(AppSpacing.xs))
                                    Text("Putar Rekaman Saya")
                                }
                                TextButton(
                                    onClick = { onDeleteRecording(q.id) },
                                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                ) {
                                    Text("Hapus Rekaman", color = MaterialTheme.colorScheme.error)
                                }
                            }
                        }

                        if (state.recordingState.isRecording) {
                            Spacer(modifier = Modifier.height(AppSpacing.sm))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Mic, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                                Spacer(modifier = Modifier.width(AppSpacing.sm))
                                LinearProgressIndicator(
                                    progress = { state.recordingState.amplitudeLevel.coerceIn(0.05f, 1f) },
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }

                        if (micDeniedNote) {
                            Spacer(modifier = Modifier.height(AppSpacing.sm))
                            InlineFeedback(
                                visible = true,
                                isSuccess = false,
                                title = "Izin Mikrofon Diperlukan",
                                body = "Berikan izin mikrofon saat diminta untuk merekam Speaking secara lokal. Anda tetap dapat mengetik catatan latihan di bawah.",
                            )
                        }

                        if (state.isTranscribing) {
                            Spacer(modifier = Modifier.height(AppSpacing.sm))
                            Text("Menyalin rekaman…", style = MaterialTheme.typography.labelMedium)
                        }

                        Spacer(modifier = Modifier.height(AppSpacing.sm))
                        val sttStatusNote = if (state.sttState is SttModelState.Ready) {
                            "Transkrip yang dapat diedit"
                        } else {
                            "Tulis catatan atau transkrip"
                        }
                        OutlinedTextField(
                            value = userAnswer,
                            onValueChange = { onSelectAnswer(q.id, it) },
                            label = { Text(sttStatusNote) },
                            minLines = 3,
                            modifier = Modifier.fillMaxWidth(),
                        )

                        state.speakingMetricsByQuestion[q.id]?.let { metrics ->
                            Spacer(modifier = Modifier.height(AppSpacing.sm))
                            val overlapStr = metrics.overlapRatioWithReference?.let {
                                " • Kemiripan kalimat: ${(it * 100).toInt()}%"
                            }.orEmpty()
                            Text(
                                text = "Metrik lokal (non-resmi): ${metrics.wordCount} kata • ${metrics.wordsPerMinute} WPM • Filler: ${metrics.fillerCount}$overlapStr",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                }
            }
        }

        val outcome = state.checkedOutcomes[q.id]
        if (outcome != null && isPractice) {
            item {
                when (outcome) {
                    is GradingOutcome.Objective -> InlineFeedback(
                        visible = true,
                        isSuccess = outcome.isCorrect,
                        title = if (outcome.isCorrect) "Benar" else "Perlu Tinjauan",
                        body = "${outcome.feedbackMessage}\n\n${q.explanation}\nSumber: [${q.rationaleSource}]",
                    )
                    is GradingOutcome.SubjectivePending -> InlineFeedback(
                        visible = true,
                        isSuccess = outcome.meetsMinimumWords,
                        title = "Catatan Subyektif",
                        body = outcome.feedbackMessage,
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuestionNavigatorSheetContent(
    questions: List<QuestionItem>,
    answers: Map<String, String>,
    flaggedIds: Set<String>,
    currentIndex: Int,
    onSelectQuestion: (Int) -> Unit,
    modifier: Modifier = Modifier,
    availableIndices: IntRange? = null,
) {
    val questionsInScope = remember(questions, availableIndices) {
        questions.mapIndexed { idx, item -> idx to item }
            .filter { (idx, _) -> availableIndices?.contains(idx) != false }
    }
    val sections = remember(questionsInScope) { questionsInScope.map { it.second.section }.distinct() }
    var selectedSection by remember { mutableStateOf<ExamSection?>(null) }
    val indexedItems = remember(questionsInScope, selectedSection) {
        questionsInScope
            .filter { (_, item) -> selectedSection == null || item.section == selectedSection }
    }
    val chunkedRows = remember(indexedItems) { indexedItems.chunked(5) }
    val answeredTotal = remember(questionsInScope, answers) {
        questionsInScope.count { !answers[it.second.id].isNullOrBlank() }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = AppSpacing.md),
    ) {
        SectionHeading(text = "Daftar soal ($answeredTotal/${questionsInScope.size} terjawab)")
        Spacer(modifier = Modifier.height(AppSpacing.xs))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.md),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.xs),
        ) {
            NavigatorLegendItem("Aktif", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.primary)
            NavigatorLegendItem("Terjawab", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.outline)
            Text(
                text = "* Ditandai ragu",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(modifier = Modifier.height(AppSpacing.sm))
        if (sections.size > 1) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
            ) {
                item {
                    FilterChip(
                        selected = selectedSection == null,
                        onClick = { selectedSection = null },
                        label = { Text("Semua (${questions.size})") },
                        modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                    )
                }
                items(sections, key = { it.name }) { sec ->
                    val secCount = questions.count { it.section == sec }
                    val shortName = if (sec == ExamSection.STRUCTURE) "Structure" else sec.label
                    FilterChip(
                        selected = selectedSection == sec,
                        onClick = { selectedSection = sec },
                        label = { Text("$shortName ($secCount)") },
                        modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                    )
                }
            }
            Spacer(modifier = Modifier.height(AppSpacing.sm))
        }
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 420.dp),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.sm),
            contentPadding = PaddingValues(bottom = AppSpacing.lg),
        ) {
            items(chunkedRows, key = { row -> row.first().first }) { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                ) {
                    rowItems.forEach { (idx, item) ->
                        val answered = !answers[item.id].isNullOrBlank()
                        val flagged = item.id in flaggedIds
                        val isCurrent = idx == currentIndex
                        val label = buildString {
                            append(idx + 1)
                            if (flagged) append("*")
                        }
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = when {
                                isCurrent -> MaterialTheme.colorScheme.primaryContainer
                                answered -> MaterialTheme.colorScheme.secondaryContainer
                                else -> MaterialTheme.colorScheme.surfaceContainerLow
                            },
                            border = BorderStroke(
                                width = if (isCurrent) 2.dp else 1.dp,
                                color = if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(
                                    minWidth = AppSpacing.minTouchTarget,
                                    minHeight = AppSpacing.minTouchTarget,
                                )
                                .clickable { onSelectQuestion(idx) }
                                .semantics {
                                    contentDescription = buildString {
                                        append("Soal ${idx + 1}")
                                        if (answered) append(", terjawab")
                                        if (flagged) append(", ditandai")
                                    }
                                },
                        ) {
                            Box(
                                modifier = Modifier.padding(horizontal = AppSpacing.xs, vertical = AppSpacing.xs),
                                contentAlignment = Alignment.Center,
                            ) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelLarge.tabular(),
                                    color = when {
                                        isCurrent -> MaterialTheme.colorScheme.onPrimaryContainer
                                        answered -> MaterialTheme.colorScheme.onSecondaryContainer
                                        else -> MaterialTheme.colorScheme.onSurface
                                    },
                                    maxLines = 1,
                                )
                            }
                        }
                    }
                    repeat(5 - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun NavigatorLegendItem(
    label: String,
    fill: androidx.compose.ui.graphics.Color,
    border: androidx.compose.ui.graphics.Color,
) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(AppSpacing.xs)) {
        Surface(
            shape = MaterialTheme.shapes.extraSmall,
            color = fill,
            border = BorderStroke(1.dp, border),
            modifier = Modifier.size(12.dp),
        ) {}
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
