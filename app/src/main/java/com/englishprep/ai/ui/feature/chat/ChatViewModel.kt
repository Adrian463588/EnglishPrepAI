package com.englishprep.ai.ui.feature.chat

import androidx.compose.runtime.Immutable
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishprep.ai.data.datastore.UserPreferencesRepository
import com.englishprep.ai.data.room.ChatMessageEntity
import com.englishprep.ai.domain.ai.GroundedTutorPromptBuilder
import com.englishprep.ai.domain.ai.TutorIntent
import com.englishprep.ai.domain.engines.LlmModelState
import com.englishprep.ai.domain.engines.LocalLlmEngine
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ExamMode
import com.englishprep.ai.domain.repositories.AiAndImportRepository
import com.englishprep.ai.domain.repositories.ExamCatalogRepository
import com.englishprep.ai.domain.repositories.SessionProgressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.persistentMapOf
import kotlinx.collections.immutable.toPersistentList
import kotlinx.collections.immutable.toPersistentMap
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@Immutable
data class ChatUiState(
    val selectedExam: ExamId = ExamId.ITP_L1,
    val threadId: String? = null,
    val messages: ImmutableList<ChatMessageEntity> = persistentListOf(),
    val moduleTitlesById: ImmutableMap<String, String> = persistentMapOf(),
    val streamingReply: String = "",
    val isGenerating: Boolean = false,
    val llmState: LlmModelState = LlmModelState.Unloaded,
    val draftInput: String = "",
    val contextSourceId: String? = null,
    val contextTitle: String? = null,
    val strictMockActive: Boolean = false,
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class ChatViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val preferences: UserPreferencesRepository,
    private val catalogRepository: ExamCatalogRepository,
    private val sessionRepository: SessionProgressRepository,
    private val aiRepository: AiAndImportRepository,
    private val llmEngine: LocalLlmEngine,
    private val promptBuilder: GroundedTutorPromptBuilder,
) : ViewModel() {

    private val initialContextId: String? = savedStateHandle["contextSourceId"]
    private val activeThreadId = MutableStateFlow<String?>(null)
    private val draft = MutableStateFlow("")
    private val contextTitleFlow = MutableStateFlow<String?>(null)
    private val streamingText = MutableStateFlow("")
    private val generating = MutableStateFlow(false)
    private var generationJob: Job? = null

    val uiState: StateFlow<ChatUiState> = combine(
        preferences.settingsFlow,
        activeThreadId.flatMapLatest { tid ->
            if (tid == null) flowOf(emptyList()) else aiRepository.observeMessages(tid)
        },
        preferences.settingsFlow.flatMapLatest { settings ->
            catalogRepository.observeModules(settings.selectedExam)
        },
        combine(llmEngine.state, draft, contextTitleFlow) { l, d, c -> Triple(l, d, c) },
        combine(streamingText, generating, sessionRepository.observeLatestActiveSession()) { s, g, active ->
            Triple(s, g, active?.mode == ExamMode.STRICT.name && active.state == "ACTIVE")
        },
    ) { settings, msgs, modules, (llm, inputText, ctxTitle), (stream, isGen, isStrict) ->
        ChatUiState(
            selectedExam = settings.selectedExam,
            threadId = activeThreadId.value,
            messages = msgs.toPersistentList(),
            moduleTitlesById = modules.associate { it.id to it.title }.toPersistentMap(),
            streamingReply = stream,
            isGenerating = isGen,
            llmState = llm,
            draftInput = inputText,
            contextSourceId = initialContextId,
            contextTitle = ctxTitle,
            strictMockActive = isStrict,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = ChatUiState(),
    )

    init {
        viewModelScope.launch {
            val exam = preferences.settingsFlow.first().selectedExam
            val thread = aiRepository.getOrCreateThread(exam)
            activeThreadId.value = thread.id
            if (initialContextId != null) {
                val mod = catalogRepository.getModule(initialContextId)
                val humanTitle = mod?.title
                contextTitleFlow.value = humanTitle
                if (draft.value.isBlank()) {
                    draft.value = if (humanTitle != null) {
                        "Jelaskan konsep utama \"$humanTitle\" beserta contoh dan jebakannya."
                    } else {
                        "Jelaskan konsep utama bacaan yang baru saya buka."
                    }
                }
            }
        }
    }

    fun updateDraft(text: String) {
        draft.value = text
    }

    fun clearConversation() {
        cancelGeneration()
        val tid = activeThreadId.value ?: return
        viewModelScope.launch {
            aiRepository.clearThreadMessages(tid)
        }
    }

    fun regenerateLastReply() {
        val lastUserMsg = uiState.value.messages.lastOrNull { it.role == "USER" }?.text ?: return
        if (generating.value || uiState.value.strictMockActive) return
        submitQuery(lastUserMsg, appendUserMessage = false)
    }

    fun sendMessage() {
        val query = draft.value.trim()
        if (query.isEmpty() || generating.value || uiState.value.strictMockActive) return
        draft.value = ""
        submitQuery(query, appendUserMessage = true)
    }

    private fun submitQuery(query: String, appendUserMessage: Boolean) {
        generationJob = viewModelScope.launch {
            val exam = preferences.settingsFlow.first().selectedExam
            val thread = aiRepository.getOrCreateThread(exam)
            activeThreadId.value = thread.id
            val historySnapshot = uiState.value.messages.takeLast(6).map { it.role to it.text }
            if (appendUserMessage) {
                aiRepository.appendMessage(thread.id, role = "USER", text = query)
            }

            val intent = promptBuilder.classifyIntent(query)
            val skipRetrieval = intent == TutorIntent.GREETING || intent == TutorIntent.GRATITUDE
            val snippets = if (skipRetrieval) {
                emptyList()
            } else {
                val directMod = initialContextId?.let { catalogRepository.getModule(it) }?.let { mod ->
                    com.englishprep.ai.domain.models.RagSnippet(
                        sourceId = mod.id,
                        title = mod.title,
                        excerpt = promptBuilder.truncateAtSentenceBoundary(
                            "${mod.objective} ${mod.theory} Contoh: ${mod.workedExample} Jebakan: ${mod.commonMistake}",
                            440,
                        ),
                    )
                }
                val ftsHits = catalogRepository.searchLocalCurriculum(exam, query, limit = 4)
                (listOfNotNull(directMod) + ftsHits).distinctBy { it.sourceId }.take(4)
            }
            val citations = if (skipRetrieval) emptyList() else snippets.map { it.sourceId }

            if (llmEngine.state.value is LlmModelState.Ready) {
                generating.value = true
                streamingText.value = ""
                val prompt = promptBuilder.buildPrompt(exam.title, query, snippets, historySnapshot)
                val full = StringBuilder()
                runCatching {
                    llmEngine.generateStream(
                        prompt = prompt,
                        systemPrompt = "You are a helpful English-language learning tutor specializing in TOEFL ITP, TOEFL iBT, and IELTS. Respond in clear Indonesian when asked in Indonesian, answer greetings briefly, keep multi-turn continuity, and cite [ID] only from provided sources.",
                    ).collect { chunk ->
                        full.append(chunk)
                        streamingText.value = full.toString()
                    }
                }.onFailure {
                    if (full.isEmpty()) {
                        full.append(promptBuilder.buildFallbackOfflineReply(exam, query, snippets))
                        full.append("\nTutor belum dapat melanjutkan jawaban. Coba lagi.")
                    }
                }
                val finalAnswer = full.toString().ifBlank {
                    promptBuilder.buildFallbackOfflineReply(exam, query, snippets)
                }
                aiRepository.appendMessage(
                    threadId = thread.id,
                    role = "ASSISTANT",
                    text = finalAnswer,
                    citations = citations,
                    modelId = (llmEngine.state.value as? LlmModelState.Ready)?.modelName,
                )
                streamingText.value = ""
                generating.value = false
            } else {
                val fallback = promptBuilder.buildFallbackOfflineReply(exam, query, snippets)
                aiRepository.appendMessage(
                    threadId = thread.id,
                    role = "ASSISTANT",
                    text = fallback,
                    citations = citations,
                    modelId = "local-search",
                )
            }
        }
    }

    fun cancelGeneration() {
        llmEngine.cancel()
        generationJob?.cancel()
        generating.value = false
        val partial = streamingText.value.trim()
        streamingText.value = ""
        val tid = activeThreadId.value
        if (partial.isNotEmpty() && tid != null) {
            viewModelScope.launch {
                aiRepository.appendMessage(tid, role = "ASSISTANT", text = "$partial\n[Dihentikan pengguna]")
            }
        }
    }

    override fun onCleared() {
        llmEngine.cancel()
        super.onCleared()
    }
}
