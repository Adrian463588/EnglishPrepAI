package com.englishprep.ai.ui.feature.exam

import android.os.SystemClock
import androidx.compose.runtime.Immutable
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishprep.ai.data.datastore.UserPreferencesRepository
import com.englishprep.ai.data.media.LocalTtsSpeaker
import com.englishprep.ai.data.room.EvaluationEntity
import com.englishprep.ai.data.room.ExamSessionEntity
import com.englishprep.ai.data.stt.RecordingState
import com.englishprep.ai.data.stt.WavAudioRecorder
import com.englishprep.ai.domain.ai.RubricFeedbackAnalyzer
import com.englishprep.ai.domain.engines.AudioPlaybackState
import com.englishprep.ai.domain.engines.AudioPlayer
import com.englishprep.ai.domain.engines.LlmModelState
import com.englishprep.ai.domain.engines.LocalLlmEngine
import com.englishprep.ai.domain.engines.SpeechToTextEngine
import com.englishprep.ai.domain.engines.SttModelState
import com.englishprep.ai.domain.grading.ExamScoreEstimator
import com.englishprep.ai.domain.grading.ExamSchedule
import com.englishprep.ai.domain.grading.QuizGradingEngine
import com.englishprep.ai.domain.grading.SpeakingMetricsAnalyzer
import com.englishprep.ai.domain.models.AudioSource
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ExamMode
import com.englishprep.ai.domain.models.GradingOutcome
import com.englishprep.ai.domain.models.MediaAssetItem
import com.englishprep.ai.domain.models.PassageItem
import com.englishprep.ai.domain.models.QuestionItem
import com.englishprep.ai.domain.models.SpeakingMetrics
import com.englishprep.ai.domain.models.ExamSection
import com.englishprep.ai.domain.models.SessionState
import com.englishprep.ai.domain.repositories.ExamCatalogRepository
import com.englishprep.ai.domain.repositories.SessionProgressRepository
import com.englishprep.ai.scoring.ItpScoringEngine
import com.englishprep.ai.scoring.ItpSectionRawInput
import com.englishprep.ai.scoring.ItpSectionType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Job
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.io.File
import java.util.UUID
import javax.inject.Inject

@Immutable
data class ExamUiState(
    val isLoading: Boolean = true,
    val session: ExamSessionEntity? = null,
    val examId: ExamId = ExamId.ITP_L1,
    val mode: ExamMode = ExamMode.PRACTICE,
    val questions: ImmutableList<QuestionItem> = persistentListOf(),
    val passages: Map<String, PassageItem> = emptyMap(),
    val assets: Map<String, MediaAssetItem> = emptyMap(),
    val currentIndex: Int = 0,
    val sectionQuestions: IntRange? = null,
    val isSubmitting: Boolean = false,
    val completedSessionId: String? = null,
    val saveError: String? = null,
    val answers: Map<String, String> = emptyMap(),
    val flaggedIds: Set<String> = emptySet(),
    val checkedOutcomes: Map<String, GradingOutcome> = emptyMap(),
    val aiFeedbackByQuestion: Map<String, String> = emptyMap(),
    val speakingMetricsByQuestion: Map<String, SpeakingMetrics> = emptyMap(),
    val recordingPaths: Map<String, String> = emptyMap(),
    val heardAudioIds: Set<String> = emptySet(),
    val isEvaluatingAi: Boolean = false,
    val isTranscribing: Boolean = false,
    val prepCountdownSec: Int? = null,
    val showNavigator: Boolean = false,
    val showPassageSheet: Boolean = false,
    val errorMessage: String? = null,
    val audioState: AudioPlaybackState = AudioPlaybackState(),
    val recordingState: RecordingState = RecordingState(),
    val llmState: LlmModelState = LlmModelState.Unloaded,
    val sttState: SttModelState = SttModelState.Unloaded,
) {
    val currentQuestion: QuestionItem? get() = questions.getOrNull(currentIndex)
    val currentPassage: PassageItem? get() = currentQuestion?.passageId?.let { passages[it] }
    val currentAsset: MediaAssetItem? get() = currentQuestion?.audioAssetId?.let { assets[it] }
}

@Immutable
data class ExamClock(val elapsedMs: Long = 0L, val remainingMs: Long? = null)

@HiltViewModel
class ExamViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val catalogRepository: ExamCatalogRepository,
    private val sessionRepository: SessionProgressRepository,
    private val preferences: UserPreferencesRepository,
    private val gradingEngine: QuizGradingEngine,
    private val scoreEstimator: ExamScoreEstimator,
    private val itpScoringEngine: ItpScoringEngine,
    private val speakingAnalyzer: SpeakingMetricsAnalyzer,
    private val rubricAnalyzer: RubricFeedbackAnalyzer,
    private val audioPlayer: AudioPlayer,
    private val recorder: WavAudioRecorder,
    private val llmEngine: LocalLlmEngine,
    private val sttEngine: SpeechToTextEngine,
    private val ttsSpeaker: LocalTtsSpeaker,
) : ViewModel() {

    private val sessionId: String = checkNotNull(savedStateHandle["sessionId"])
    private val _state = MutableStateFlow(ExamUiState())
    private val _clock = MutableStateFlow(ExamClock())
    val clock = _clock.asStateFlow()

    private var timerJob: Job? = null
    private var prepJob: Job? = null
    private var recordingLimitJob: Job? = null
    private var baseElapsedMs: Long = 0L
    private var processResumeAnchorMs: Long = SystemClock.elapsedRealtime()
    private var totalDurationLimitMs: Long? = null
    private var submissionNeedsRetry = false
    private var sectionWindows = emptyList<com.englishprep.ai.domain.grading.SectionWindow>()
    private val saves = Mutex()
    private var preparedAudioAssetId: String? = null

    val uiState: StateFlow<ExamUiState> = combine(
        _state,
        audioPlayer.state,
        recorder.state,
        llmEngine.state,
        sttEngine.state,
    ) { base, audio, rec, llm, stt ->
        base.copy(
            audioState = audio,
            recordingState = rec,
            llmState = llm,
            sttState = stt,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = ExamUiState(),
    )

    init {
        loadSession()
    }

    fun loadSession() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val session = sessionRepository.getSession(sessionId)
                if (session == null) {
                    _state.update { it.copy(isLoading = false, errorMessage = "Sesi ujian tidak ditemukan.") }
                    return@launch
                }
                if (session.state == SessionState.SUBMITTED.name) {
                    _state.update { it.copy(isLoading = false, completedSessionId = sessionId) }
                    return@launch
                }
                val packRef = session.packId.orEmpty()
                val bundle = if (packRef.startsWith("RETRY:")) {
                    val ids = packRef.removePrefix("RETRY:").split(",").filter { it.isNotBlank() }
                    catalogRepository.loadQuestionsByIds(ids)
                } else {
                    catalogRepository.loadPackBundle(packRef)
                }
                if (bundle == null || bundle.questions.isEmpty()) {
                    _state.update { it.copy(isLoading = false, errorMessage = "Paket soal gagal dimuat atau kosong.") }
                    return@launch
                }

                val savedAnswers = sessionRepository.observeAnswers(sessionId).first()
                val answerMap = savedAnswers.associate { it.questionId to it.answerJson }
                val flagged = savedAnswers.filter { it.isFlagged }.map { it.questionId }.toSet()

                val mode = runCatching { ExamMode.valueOf(session.mode) }.getOrDefault(ExamMode.PRACTICE)
                val exam = ExamId.valueOf(session.examId)
                val timed = mode == ExamMode.STRICT
                sectionWindows = if (timed && session.scorePolicyVersion == ExamSchedule.SESSION_POLICY) {
                    ExamSchedule.forForm(exam, bundle.questions.map { it.section }).orEmpty()
                } else emptyList()
                totalDurationLimitMs = if (timed) bundle.pack.durationMinutes * 60_000L else null
                baseElapsedMs = if (timed) {
                    ExamSchedule.restoreElapsed(session.elapsedMonotonicCheckpointMs, session.lastSavedAt, System.currentTimeMillis())
                } else session.elapsedMonotonicCheckpointMs
                processResumeAnchorMs = SystemClock.elapsedRealtime()

                val restoredIndex = session.currentQuestionIndex.coerceIn(0, bundle.questions.lastIndex)
                val window = sectionWindows.firstOrNull { restoredIndex in it.questions }
                val recordings = mutableMapOf<String, String>()
                for (question in bundle.questions.filter { it.section == ExamSection.SPEAKING }) {
                    val path = sessionRepository.getLatestRecordingTranscript(sessionId, question.id)?.first ?: continue
                    if (File(path).isFile) recordings[question.id] = path
                }
                val heardAudioIds = if (timed) sessionRepository.getStrictAudioPlays(sessionId).toSet() else emptySet()

                _state.update {
                    it.copy(
                        isLoading = false,
                        session = session,
                        examId = exam,
                        mode = mode,
                        questions = bundle.questions.toPersistentList(),
                        passages = bundle.passages,
                        assets = bundle.assets,
                        currentIndex = restoredIndex,
                        sectionQuestions = window?.questions,
                        answers = answerMap,
                        recordingPaths = recordings.toMap(),
                        heardAudioIds = heardAudioIds,
                        flaggedIds = flagged,
                    )
                }
                prepareAudioForCurrentQuestion()
                startMonotonicTimer()
            } catch (cancel: CancellationException) {
                throw cancel
            } catch (_: Exception) {
                _state.update { it.copy(isLoading = false, errorMessage = "Sesi tidak dapat dibuka. Coba lagi.") }
            }
        }
    }

    private fun elapsed(): Long = baseElapsedMs + (SystemClock.elapsedRealtime() - processResumeAnchorMs)

    private fun startMonotonicTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            val speedPref = preferences.settingsFlow.first().audioSpeedPractice
            if (_state.value.mode == ExamMode.PRACTICE) {
                audioPlayer.setSpeed(speedPref)
            }
            while (isActive) {
                val nowElapsed = elapsed()
                val state = _state.value
                val window = sectionWindows.firstOrNull { state.currentIndex in it.questions }
                val limit = window?.endMs ?: totalDurationLimitMs
                val remaining = limit?.let { (it - nowElapsed).coerceAtLeast(0L) }
                _clock.value = ExamClock(nowElapsed, remaining)
                if (remaining != null && remaining <= 0L) {
                    if (window != null && window.questions.last < state.questions.lastIndex) {
                        advanceSection()
                    } else {
                        submitExam()
                        break
                    }
                }
                delay(1_000L)
            }
        }
    }

    fun selectAnswer(questionId: String, value: String) {
        val current = _state.value
        if (!canEdit(current, questionId)) return
        val updatedAnswers = current.answers + (questionId to value)
        _state.update {
            it.copy(
                answers = updatedAnswers,
                checkedOutcomes = if (it.mode == ExamMode.PRACTICE) it.checkedOutcomes - questionId else it.checkedOutcomes,
            )
        }
        persistAnswer(questionId, value, questionId in current.flaggedIds)
    }

    fun toggleMultiChoice(questionId: String, option: String) {
        val prev = _state.value.answers[questionId].orEmpty()
            .split("|")
            .filter { it.isNotBlank() }
            .toMutableSet()
        if (!prev.add(option)) prev.remove(option)
        selectAnswer(questionId, prev.joinToString("|"))
    }

    fun setMatchingPair(questionId: String, leftKey: String, rightVal: String) {
        val existing = _state.value.answers[questionId].orEmpty()
            .split("|")
            .filter { it.contains("::") }
            .associate {
                val parts = it.split("::", limit = 2)
                parts[0] to parts.getOrElse(1) { "" }
            }.toMutableMap()
        existing[leftKey] = rightVal
        val encoded = existing.entries.joinToString("|") { "${it.key}::${it.value}" }
        selectAnswer(questionId, encoded)
    }

    fun appendSequenceItem(questionId: String, item: String) {
        val current = _state.value.answers[questionId].orEmpty()
            .split("|")
            .filter { it.isNotBlank() }
        if (item in current) return
        selectAnswer(questionId, (current + item).joinToString("|"))
    }

    fun removeLastSequenceItem(questionId: String) {
        val current = _state.value.answers[questionId].orEmpty()
            .split("|")
            .filter { it.isNotBlank() }
        if (current.isEmpty()) return
        selectAnswer(questionId, current.dropLast(1).joinToString("|"))
    }

    fun toggleFlag(questionId: String) {
        val current = _state.value
        if (!canEdit(current, questionId)) return
        val nextFlags = if (questionId in current.flaggedIds) {
            current.flaggedIds - questionId
        } else {
            current.flaggedIds + questionId
        }
        _state.update { it.copy(flaggedIds = nextFlags) }
        persistAnswer(questionId, current.answers[questionId].orEmpty(), questionId in nextFlags)
    }

    fun checkCurrentInPractice() {
        val st = _state.value
        if (st.mode != ExamMode.PRACTICE) return
        val q = st.currentQuestion ?: return
        val ans = st.answers[q.id].orEmpty()
        val hasRec = st.recordingPaths.containsKey(q.id)
        val outcome = gradingEngine.grade(q, ans, hasRec)
        _state.update { it.copy(checkedOutcomes = it.checkedOutcomes + (q.id to outcome)) }
    }

    fun evaluateSubjectiveDraft() {
        val st = _state.value
        val q = st.currentQuestion ?: return
        val text = st.answers[q.id].orEmpty()
        if (text.isBlank()) return

        _state.update { it.copy(isEvaluatingAi = true) }
        viewModelScope.launch {
            val llmReady = st.llmState is LlmModelState.Ready
            if (llmReady) {
                val prompt = rubricAnalyzer.buildWritingPrompt(st.examId, q, text)
                val sb = StringBuilder()
                runCatching {
                    llmEngine.generateStream(prompt).collect { chunk ->
                        sb.append(chunk)
                        _state.update { curr ->
                            curr.copy(aiFeedbackByQuestion = curr.aiFeedbackByQuestion + (q.id to sb.toString()))
                        }
                    }
                }.onFailure {
                    val fallback = rubricAnalyzer.buildDeterministicWritingFeedback(st.examId, q, text)
                    _state.update { curr ->
                        curr.copy(aiFeedbackByQuestion = curr.aiFeedbackByQuestion + (q.id to fallback))
                    }
                }
            } else {
                val deterministic = rubricAnalyzer.buildDeterministicWritingFeedback(st.examId, q, text)
                _state.update { curr ->
                    curr.copy(aiFeedbackByQuestion = curr.aiFeedbackByQuestion + (q.id to deterministic))
                }
            }
            _state.update { it.copy(isEvaluatingAi = false) }
        }
    }

    fun startPrepCountdown(seconds: Int) {
        if (seconds <= 0) return
        prepJob?.cancel()
        prepJob = viewModelScope.launch {
            for (sec in seconds downTo 0) {
                _state.update { it.copy(prepCountdownSec = sec) }
                if (sec > 0) delay(1_000L)
            }
        }
    }

    fun startSpeakingRecording(): Boolean {
        val q = _state.value.currentQuestion ?: return false
        if (_state.value.isSubmitting || recorder.state.value.isRecording) return false
        audioPlayer.stop()
        val started = recorder.startRecording(sessionId, q.id)
        if (started && q.speakSeconds > 0) {
            recordingLimitJob = viewModelScope.launch {
                delay(q.speakSeconds * 1_000L)
                finishSpeakingRecording(allowTranscription = _state.value.mode == ExamMode.PRACTICE)
            }
        }
        return started
    }

    fun stopSpeakingRecordingAndTranscribe() {
        finishSpeakingRecording(allowTranscription = _state.value.mode == ExamMode.PRACTICE)
    }

    private fun finishSpeakingRecording(allowTranscription: Boolean) {
        val q = _state.value.currentQuestion ?: return
        val durationMs = recorder.state.value.elapsedMs
        recordingLimitJob?.cancel()
        val file = recorder.stopRecording() ?: return
        _state.update {
            it.copy(recordingPaths = it.recordingPaths + (q.id to file.absolutePath))
        }

        viewModelScope.launch {
            saveSafely {
                sessionRepository.saveSpeechRecording(
                    sessionId, q.id, file.absolutePath, durationMs, null, null,
                )
            }
            var transcript = _state.value.answers[q.id].orEmpty()
            if (allowTranscription && _state.value.sttState is SttModelState.Ready) {
                _state.update { it.copy(isTranscribing = true) }
                sttEngine.transcribeWav(file.absolutePath).onSuccess { res ->
                    if (res.transcript.isNotBlank()) {
                        transcript = res.transcript
                        selectAnswer(q.id, transcript)
                    }
                }
                _state.update { it.copy(isTranscribing = false) }
            }
            val metrics = speakingAnalyzer.analyzeTranscript(
                transcript = transcript,
                durationSeconds = (durationMs / 1000.0).coerceAtLeast(1.0),
                referenceText = q.referenceText,
            )
            _state.update {
                it.copy(speakingMetricsByQuestion = it.speakingMetricsByQuestion + (q.id to metrics))
            }
        }
    }

    fun playOwnRecording(questionId: String) {
        val path = _state.value.recordingPaths[questionId] ?: return
        audioPlayer.prepare(
            source = AudioSource.LocalFile(path),
            title = "Rekaman Anda",
            maxReplays = null,
        )
        audioPlayer.togglePlayPause()
    }

    fun deleteSpeakingRecording(questionId: String) {
        audioPlayer.stop()
        val path = _state.value.recordingPaths[questionId]
        if (!path.isNullOrBlank()) {
            runCatching { java.io.File(path).delete() }
        }
        _state.update { st ->
            st.copy(
                recordingPaths = st.recordingPaths - questionId,
                speakingMetricsByQuestion = st.speakingMetricsByQuestion - questionId,
            )
        }
    }

    fun speakPromptViaTts(text: String) {
        ttsSpeaker.speak(text)
    }

    fun goToQuestion(index: Int) {
        val st = _state.value
        if (st.isSubmitting || st.completedSessionId != null) return
        if (st.sectionQuestions?.contains(index) == false) return
        moveToQuestion(index, st.sectionQuestions)
    }

    fun advanceSection() {
        val state = _state.value
        if (state.isSubmitting || state.completedSessionId != null) return
        val current = sectionWindows.indexOfFirst { state.currentIndex in it.questions }
        if (current < 0) return
        val next = sectionWindows.getOrNull(current + 1) ?: return
        baseElapsedMs = maxOf(elapsed(), next.startMs)
        processResumeAnchorMs = SystemClock.elapsedRealtime()
        moveToQuestion(next.questions.first, next.questions)
        _clock.value = ExamClock(baseElapsedMs, (next.endMs - baseElapsedMs).coerceAtLeast(0L))
    }

    private fun moveToQuestion(index: Int, sectionQuestions: IntRange?) {
        val st = _state.value
        val clamped = index.coerceIn(0, (st.questions.size - 1).coerceAtLeast(0))
        if (clamped == st.currentIndex) {
            setNavigatorVisible(false)
            return
        }
        if (recorder.state.value.isRecording) finishSpeakingRecording(allowTranscription = false)
        val targetAssetId = st.questions.getOrNull(clamped)?.audioAssetId
        val audioChanged = targetAssetId != preparedAudioAssetId
        prepJob?.cancel()
        if (audioChanged) {
            audioPlayer.stop()
            preparedAudioAssetId = null
        }
        _state.update { it.copy(currentIndex = clamped, sectionQuestions = sectionQuestions,
            showNavigator = false, showPassageSheet = false, prepCountdownSec = null) }
        saveCheckpoint(clamped)
        if (audioChanged) {
            prepareAudioForCurrentQuestion()
        }
    }

    fun nextQuestion() = goToQuestion(_state.value.currentIndex + 1)
    fun prevQuestion() = goToQuestion(_state.value.currentIndex - 1)
    fun setNavigatorVisible(visible: Boolean) = _state.update { it.copy(showNavigator = visible) }
    fun setPassageSheetVisible(visible: Boolean) = _state.update { it.copy(showPassageSheet = visible) }

    fun toggleAudio() {
        val state = _state.value
        if (state.isSubmitting) return
        if (state.mode == ExamMode.PRACTICE) {
            audioPlayer.togglePlayPause()
            return
        }
        val asset = state.currentAsset ?: return
        if (asset.id in state.heardAudioIds || audioPlayer.state.value.durationMs <= 0L) return
        viewModelScope.launch {
            saveSafely {
                if (_state.value.currentAsset?.id != asset.id ||
                    !sessionRepository.tryStartStrictAudio(sessionId, asset.id)) return@saveSafely
                _state.update { it.copy(heardAudioIds = it.heardAudioIds + asset.id) }
                if (_state.value.currentAsset?.id == asset.id) audioPlayer.togglePlayPause()
            }
        }
    }

    fun replayAudio() {
        if (_state.value.mode == ExamMode.PRACTICE) audioPlayer.replay()
    }

    fun seekAudio(ms: Long) {
        if (_state.value.mode == ExamMode.PRACTICE) audioPlayer.seekTo(ms)
    }

    fun setAudioSpeed(speed: Float) {
        if (_state.value.mode == ExamMode.PRACTICE) audioPlayer.setSpeed(speed)
    }

    fun submitExam() {
        if (_state.value.isSubmitting || _state.value.completedSessionId != null || _state.value.questions.isEmpty()) return
        if (recorder.state.value.isRecording) finishSpeakingRecording(allowTranscription = false)
        val st = _state.value
        submissionNeedsRetry = false
        _state.update { it.copy(isSubmitting = true, saveError = null) }
        timerJob?.cancel()
        prepJob?.cancel()
        audioPlayer.stop()
        preparedAudioAssetId = null
        val now = System.currentTimeMillis()
        val finalElapsed = elapsed()

        viewModelScope.launch {
            try {
                saves.withLock {
                    sessionRepository.updateSessionCheckpoint(sessionId, st.currentIndex, finalElapsed)

                    val groupedBySection = st.questions.groupBy { it.section }
                    val evaluations = mutableListOf<EvaluationEntity>()
                    val moduleStats = mutableMapOf<String, Pair<Int, Int>>()
                    val itpRawBySection = mutableMapOf<ExamSection, ItpSectionRawInput>()
                    var totalObjCorrect = 0
                    var totalObjCount = 0
                    var totalObjSkipped = 0

                    groupedBySection.forEach { (section, secQuestions) ->
                        var secCorrect = 0
                        var secObjTotal = 0
                        var secSkipped = 0
                        secQuestions.forEach { q ->
                            val ans = st.answers[q.id].orEmpty()
                            val outcome = gradingEngine.grade(q, ans, st.recordingPaths.containsKey(q.id))
                            if (outcome is GradingOutcome.Objective) {
                                secObjTotal++
                                totalObjCount++
                                if (outcome.isSkipped) {
                                    secSkipped++
                                    totalObjSkipped++
                                }
                                if (outcome.isCorrect) {
                                    secCorrect++
                                    totalObjCorrect++
                                }
                                val modId = q.rationaleSource.trim()
                                if (modId.startsWith("ITP-MOD-") || modId.startsWith("IBT-MOD-") || modId.startsWith("IELTS-MOD-")) {
                                    val (prevA, prevC) = moduleStats[modId] ?: (0 to 0)
                                    moduleStats[modId] = (prevA + 1) to (prevC + if (outcome.isCorrect) 1 else 0)
                                }
                            }
                            sessionRepository.saveAnswer(
                                sessionId = sessionId,
                                questionId = q.id,
                                answerJson = ans,
                                isFlagged = q.id in st.flaggedIds,
                                autoCheckResultJson = when (outcome) {
                                    is GradingOutcome.Objective -> "${outcome.isCorrect}|${outcome.feedbackMessage}"
                                    is GradingOutcome.SubjectivePending -> outcome.feedbackMessage
                                },
                            )
                        }
                        val itpLevel = when (st.examId) {
                            ExamId.ITP_L1 -> com.englishprep.ai.scoring.ItpLevel.LEVEL_1
                            ExamId.ITP_L2 -> com.englishprep.ai.scoring.ItpLevel.LEVEL_2
                            else -> null
                        }
                        if (itpLevel != null && secObjTotal > 0) {
                            val secType = when (section) {
                                ExamSection.LISTENING -> ItpSectionType.LISTENING
                                ExamSection.STRUCTURE -> ItpSectionType.STRUCTURE
                                ExamSection.READING -> ItpSectionType.READING
                                else -> null
                            }
                            if (secType != null) {
                                val secWrong = (secObjTotal - secCorrect - secSkipped).coerceAtLeast(0)
                                itpRawBySection[section] = ItpSectionRawInput(secType, secCorrect, secWrong, secSkipped)
                            }
                        }
                        val secEstimate = if (secObjTotal > 0) {
                            scoreEstimator.estimate(st.examId, secCorrect, secObjTotal, secSkipped)
                        } else null
                        evaluations += EvaluationEntity(
                            id = "EVAL_${UUID.randomUUID()}",
                            sessionId = sessionId,
                            section = section.name,
                            rawCorrect = secCorrect,
                            rawTotal = secObjTotal,
                            scaledScore = secEstimate?.primaryEstimateLabel,
                            officialEquivalent = false,
                            estimateMethod = secEstimate?.secondaryNote ?: "Rubrik subyektif non-resmi",
                            aiFeedbackJson = null,
                            createdAt = now,
                        )
                    }

                    val targetScore = preferences.settingsFlow.first().itpTargetScore
                    val submitItpLevel = when (st.examId) {
                        ExamId.ITP_L1 -> com.englishprep.ai.scoring.ItpLevel.LEVEL_1
                        ExamId.ITP_L2 -> com.englishprep.ai.scoring.ItpLevel.LEVEL_2
                        else -> null
                    }
                    val itpReport = if (submitItpLevel != null) {
                        withContext(Dispatchers.Default) {
                            itpScoringEngine.scoreSessionIfComplete(
                                listening = itpRawBySection[ExamSection.LISTENING],
                                structure = itpRawBySection[ExamSection.STRUCTURE],
                                reading = itpRawBySection[ExamSection.READING],
                                targetScore = targetScore,
                                level = submitItpLevel,
                            )
                        }
                    } else null

                    if (itpReport != null) {
                        for (idx in evaluations.indices) {
                            val sec = ExamSection.entries.firstOrNull { it.name == evaluations[idx].section }
                            val itpSecType = when (sec) {
                                ExamSection.LISTENING -> ItpSectionType.LISTENING
                                ExamSection.STRUCTURE -> ItpSectionType.STRUCTURE
                                ExamSection.READING -> ItpSectionType.READING
                                else -> null
                            }
                            val secScaled = itpSecType?.let { itpReport.sections[it]?.scaledScore }
                            if (secScaled != null) {
                                evaluations[idx] = evaluations[idx].copy(
                                    scaledScore = secScaled.toString(),
                                    estimateMethod = "${itpReport.methodVersion} | ${itpReport.disclaimer}",
                                )
                            }
                        }
                    }

                    if (totalObjCount > 0) {
                        val overall = scoreEstimator.estimate(st.examId, totalObjCorrect, totalObjCount, totalObjSkipped)
                        evaluations += EvaluationEntity(
                            id = "EVAL_OVERALL_${UUID.randomUUID()}",
                            sessionId = sessionId,
                            section = "OVERALL",
                            rawCorrect = totalObjCorrect,
                            rawTotal = totalObjCount,
                            scaledScore = itpReport?.totalScaled?.toString() ?: overall.primaryEstimateLabel,
                            officialEquivalent = false,
                            estimateMethod = itpReport?.let { "${it.methodVersion} | ${it.disclaimer}" } ?: overall.secondaryNote,
                            aiFeedbackJson = null,
                            createdAt = now,
                        )
                    }

                    sessionRepository.submitSession(sessionId, evaluations, now)
                    try {
                        moduleStats.forEach { (modId, counts) ->
                            sessionRepository.recordModuleDrill(st.examId, modId, counts.first, counts.second)
                        }
                    } finally {
                        _state.update { it.copy(completedSessionId = sessionId, isSubmitting = false) }
                    }
                }
            } catch (cancel: CancellationException) {
                throw cancel
            } catch (_: Exception) {
                if (_state.value.completedSessionId == null) {
                    submissionNeedsRetry = true
                    _state.update { it.copy(isSubmitting = false, saveError = "Hasil belum tersimpan. Coba kumpulkan lagi.") }
                }
            }
        }
    }

    private fun prepareAudioForCurrentQuestion() {
        val st = _state.value
        val q = st.currentQuestion ?: return
        val asset = q.audioAssetId?.let { st.assets[it] } ?: run {
            preparedAudioAssetId = null
            return
        }
        if (asset.id == preparedAudioAssetId) {
            return
        }
        preparedAudioAssetId = asset.id
        val maxReplays = if (st.mode == ExamMode.STRICT) 1 else null
        val source = if (asset.relativePathOrUri.startsWith("asset://")) {
            AudioSource.BundledAsset(asset.relativePathOrUri)
        } else {
            AudioSource.LocalFile(asset.relativePathOrUri)
        }
        audioPlayer.prepare(
            source = source,
            title = "Rekaman ${q.section.label}",
            maxReplays = maxReplays,
        )
    }

    private fun persistAnswer(questionId: String, answer: String, isFlagged: Boolean) {
        viewModelScope.launch {
            saveSafely {
                sessionRepository.saveAnswer(sessionId, questionId, answer, isFlagged)
                sessionRepository.updateSessionCheckpoint(sessionId, _state.value.currentIndex, elapsed())
            }
        }
    }

    private fun saveCheckpoint(index: Int) {
        val nowElapsed = elapsed()
        viewModelScope.launch {
            saveSafely { sessionRepository.updateSessionCheckpoint(sessionId, index, nowElapsed) }
        }
    }

    fun leave(onBack: () -> Unit) {
        if (_state.value.isSubmitting) return
        if (recorder.state.value.isRecording) finishSpeakingRecording(allowTranscription = false)
        viewModelScope.launch {
            saves.withLock { onBack() }
        }
    }

    fun retrySave() {
        if (submissionNeedsRetry) {
            submitExam()
            return
        }
        val state = _state.value
        viewModelScope.launch {
            saveSafely {
                for (questionId in state.answers.keys + state.flaggedIds) {
                    sessionRepository.saveAnswer(sessionId, questionId, state.answers[questionId].orEmpty(), questionId in state.flaggedIds)
                }
                sessionRepository.updateSessionCheckpoint(sessionId, state.currentIndex, elapsed())
                _state.update { it.copy(saveError = null) }
            }
        }
    }

    fun dismissSaveError() {
        if (!submissionNeedsRetry) _state.update { it.copy(saveError = null) }
    }

    private suspend fun saveSafely(write: suspend () -> Unit) {
        try {
            saves.withLock { write() }
        } catch (cancel: CancellationException) {
            throw cancel
        } catch (_: Exception) {
            _state.update { it.copy(saveError = "Perubahan belum tersimpan. Pilih kembali jawaban atau kumpulkan saat siap.") }
        }
    }

    private fun canEdit(state: ExamUiState, questionId: String): Boolean =
        !state.isSubmitting && state.completedSessionId == null && state.currentQuestion?.id == questionId

    override fun onCleared() {
        timerJob?.cancel()
        prepJob?.cancel()
        recordingLimitJob?.cancel()
        if (recorder.state.value.isRecording) recorder.stopRecording()
        audioPlayer.stop()
        preparedAudioAssetId = null
        ttsSpeaker.stop()
        super.onCleared()
    }
}
