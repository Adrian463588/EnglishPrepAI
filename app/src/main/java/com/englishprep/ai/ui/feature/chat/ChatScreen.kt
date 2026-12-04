package com.englishprep.ai.ui.feature.chat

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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishprep.ai.domain.engines.LlmModelState
import com.englishprep.ai.ui.components.ResponsiveScreenContainer
import com.englishprep.ai.ui.theme.AppSpacing
import com.englishprep.ai.ui.theme.LocalSemanticStatusColors

@Composable
fun ChatRoute(
    onBack: () -> Unit,
    onOpenModelManager: () -> Unit,
    onOpenModule: (String) -> Unit = {},
    viewModel: ChatViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    ChatScreen(
        state = state,
        onBack = onBack,
        onOpenModelManager = onOpenModelManager,
        onDraftChange = viewModel::updateDraft,
        onSend = viewModel::sendMessage,
        onCancel = viewModel::cancelGeneration,
        onClearChat = viewModel::clearConversation,
        onRegenerate = viewModel::regenerateLastReply,
        onOpenModule = onOpenModule,
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ChatScreen(
    state: ChatUiState,
    onBack: () -> Unit,
    onOpenModelManager: () -> Unit,
    onDraftChange: (String) -> Unit,
    onSend: () -> Unit,
    onCancel: () -> Unit,
    onClearChat: () -> Unit = {},
    onRegenerate: () -> Unit = {},
    onOpenModule: (String) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val clipboard = LocalClipboardManager.current
    val llmReady = state.llmState is LlmModelState.Ready
    val modelStatusLabel = when (val st = state.llmState) {
        is LlmModelState.Ready -> "${st.modelName} • Aktif offline"
        is LlmModelState.Loading -> "Menyiapkan ${st.modelName}…"
        is LlmModelState.Error -> "Model perlu diperiksa • Ketuk pengaturan"
        LlmModelState.Unloaded -> "Pencarian materi lokal • Ketuk untuk aktifkan Gemma 4"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = AppSpacing.minTouchTarget)
                            .let { base ->
                                if (!llmReady) base.clickable(onClick = onOpenModelManager) else base
                            },
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Text(
                            text = "Tutor belajar",
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = modelStatusLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (!llmReady) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.defaultMinSize(minWidth = AppSpacing.minTouchTarget, minHeight = AppSpacing.minTouchTarget),
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    if (state.messages.isNotEmpty()) {
                        TextButton(
                            onClick = onClearChat,
                            modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                        ) {
                            Text("Bersihkan")
                        }
                    }
                },
            )
        },
        bottomBar = {
            Surface(
                tonalElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .imePadding(),
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    HorizontalDivider()
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 760.dp)
                            .padding(horizontal = AppSpacing.md, vertical = AppSpacing.sm),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        OutlinedTextField(
                            value = state.draftInput,
                            onValueChange = onDraftChange,
                            enabled = !state.strictMockActive,
                            placeholder = {
                                Text(
                                    if (state.strictMockActive) {
                                        "Tutor tersedia setelah simulasi selesai"
                                    } else {
                                        "Tanya materi ${state.selectedExam.title}..."
                                    },
                                )
                            },
                            maxLines = 4,
                            modifier = Modifier.weight(1f),
                        )
                        Spacer(modifier = Modifier.width(AppSpacing.sm))
                        if (state.isGenerating) {
                            IconButton(
                                onClick = onCancel,
                                modifier = Modifier.defaultMinSize(minWidth = AppSpacing.minTouchTarget, minHeight = AppSpacing.minTouchTarget),
                            ) {
                                Icon(Icons.Default.Stop, contentDescription = "Hentikan jawaban", tint = MaterialTheme.colorScheme.error)
                            }
                        } else {
                            IconButton(
                                onClick = onSend,
                                enabled = state.draftInput.isNotBlank() && !state.strictMockActive,
                                modifier = Modifier.defaultMinSize(minWidth = AppSpacing.minTouchTarget, minHeight = AppSpacing.minTouchTarget),
                            ) {
                                Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Kirim pertanyaan")
                            }
                        }
                    }
                }
            }
        },
        modifier = modifier.testTag("chat_screen_root"),
    ) { padding ->
        val listState = rememberLazyListState()
        val reduceMotion = LocalSemanticStatusColors.current.reduceMotion
        val targetScrollCount = state.messages.size + if (state.streamingReply.isNotEmpty()) 1 else 0
        LaunchedEffect(state.messages.size, state.streamingReply.isNotEmpty()) {
            if (targetScrollCount > 0) {
                val lastIdx = (listState.layoutInfo.totalItemsCount - 1).coerceAtLeast(0)
                if (reduceMotion) {
                    listState.scrollToItem(lastIdx)
                } else {
                    listState.animateScrollToItem(lastIdx)
                }
            }
        }

        // Deliberately zero suggestion chip bar above messages per DESIGN.md
        ResponsiveScreenContainer(maxWidth = 760.dp, modifier = Modifier.padding(padding)) {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(AppSpacing.md),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.sm + 2.dp),
            ) {
                if (state.strictMockActive) {
                    item {
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(modifier = Modifier.padding(AppSpacing.md)) {
                                Text(
                                    text = "Simulasi sedang berjalan",
                                    style = MaterialTheme.typography.titleMedium,
                                )
                                Spacer(modifier = Modifier.height(AppSpacing.xs))
                                Text(
                                    text = "Lanjutkan simulasi sebelum membuka tutor.",
                                    style = MaterialTheme.typography.bodyMedium,
                                )
                            }
                        }
                    }
                }
                if (!llmReady && !state.strictMockActive) {
                    item {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = AppSpacing.md, vertical = AppSpacing.sm),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Mode Pencarian Materi Aktif",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = "Pasang berkas Gemma 4 E2B IT melalui penyimpanan perangkat untuk percakapan penuh.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                TextButton(
                                    onClick = onOpenModelManager,
                                    modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                ) {
                                    Text("Kelola Model")
                                }
                            }
                        }
                    }
                }
                if (state.contextTitle != null) {
                    item {
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = AppSpacing.md, vertical = AppSpacing.sm),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(AppSpacing.xs),
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                    tint = MaterialTheme.colorScheme.primary,
                                )
                                Text(
                                    text = "Konteks aktif: ${state.contextTitle}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
                if (state.messages.isEmpty() && state.streamingReply.isEmpty()) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = AppSpacing.lg),
                        ) {
                            Text(
                                text = "Asisten Belajar Lokal (${state.selectedExam.title})",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Spacer(modifier = Modifier.height(AppSpacing.xs))
                            Text(
                                text = "Tanyakan aturan tata bahasa, struktur IELTS Writing, strategi Listening, atau konsep modul apa pun. Jawaban merujuk materi belajar yang tersimpan di perangkat.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }

                items(state.messages, key = { it.id }) { msg ->
                    val isUser = msg.role == "USER"
                    val isLastAssistant = !isUser && state.messages.lastOrNull()?.id == msg.id
                    val speakerLabel = when {
                        isUser -> "Anda"
                        llmReady || (msg.modelId != null && msg.modelId != "local-search" && msg.modelId != "local-fts-fallback") -> "Tutor Gemma 4"
                        else -> "Pencarian Materi"
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                start = if (isUser) AppSpacing.xl else 0.dp,
                                end = if (isUser) 0.dp else AppSpacing.md,
                            ),
                    ) {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = if (isUser) {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                            } else {
                                MaterialTheme.colorScheme.surfaceContainerLow
                            },
                            border = if (isUser) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(modifier = Modifier.padding(AppSpacing.md)) {
                                Text(
                                    text = speakerLabel,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                                Spacer(modifier = Modifier.height(AppSpacing.xs))
                                Text(
                                    text = msg.text,
                                    style = MaterialTheme.typography.bodyLarge,
                                )
                                val citationIds = parseCitationIds(msg.citationsJson)
                                if (citationIds.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(AppSpacing.sm))
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(AppSpacing.xs),
                                        verticalArrangement = Arrangement.spacedBy(AppSpacing.xs),
                                    ) {
                                        citationIds.forEach { sourceId ->
                                            val displayLabel = state.moduleTitlesById[sourceId] ?: sourceId
                                            AssistChip(
                                                onClick = { onOpenModule(sourceId) },
                                                label = {
                                                    Text(
                                                        text = displayLabel,
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis,
                                                    )
                                                },
                                                modifier = Modifier.defaultMinSize(minHeight = AppSpacing.minTouchTarget),
                                            )
                                        }
                                    }
                                }
                                if (!isUser) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.End,
                                    ) {
                                        IconButton(
                                            onClick = { clipboard.setText(AnnotatedString(msg.text)) },
                                            modifier = Modifier.defaultMinSize(minWidth = AppSpacing.minTouchTarget, minHeight = AppSpacing.minTouchTarget),
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.ContentCopy,
                                                contentDescription = "Salin jawaban",
                                                modifier = Modifier.size(18.dp),
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                        if (isLastAssistant) {
                                            IconButton(
                                                onClick = onRegenerate,
                                                modifier = Modifier.defaultMinSize(minWidth = AppSpacing.minTouchTarget, minHeight = AppSpacing.minTouchTarget),
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Refresh,
                                                    contentDescription = "Buat ulang jawaban",
                                                    modifier = Modifier.size(18.dp),
                                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (state.streamingReply.isNotEmpty()) {
                    item {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(end = AppSpacing.md),
                        ) {
                            Column(modifier = Modifier.padding(AppSpacing.md)) {
                                Text(
                                    text = "Tutor Gemma 4 (menulis...)",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                                Spacer(modifier = Modifier.height(AppSpacing.xs))
                                Text(text = state.streamingReply, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun parseCitationIds(rawJson: String?): List<String> {
    if (rawJson.isNullOrBlank()) return emptyList()
    return rawJson
        .removePrefix("[")
        .removeSuffix("]")
        .split(",")
        .map { it.trim().trim('"', '\'') }
        .filter { it.isNotEmpty() }
}
