package com.englishprep.ai.ui

import android.app.Application
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.Density
import com.englishprep.ai.data.room.ChatMessageEntity
import com.englishprep.ai.domain.engines.AudioPlaybackState
import com.englishprep.ai.domain.engines.LlmModelState
import com.englishprep.ai.domain.models.ContentPackSummary
import com.englishprep.ai.domain.models.CourseModuleItem
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ExamMode
import com.englishprep.ai.domain.models.ExamSection
import com.englishprep.ai.domain.models.GradingOutcome
import com.englishprep.ai.domain.models.MediaAssetItem
import com.englishprep.ai.domain.models.PackStatus
import com.englishprep.ai.domain.models.PassageItem
import com.englishprep.ai.domain.models.QuestionItem
import com.englishprep.ai.domain.models.SampleBankEntry
import com.englishprep.ai.domain.models.SampleCategory
import com.englishprep.ai.domain.models.ScoreEstimate
import com.englishprep.ai.domain.models.TaskType
import com.englishprep.ai.domain.models.VocabCategory
import com.englishprep.ai.domain.models.VocabEntry
import com.englishprep.ai.data.datastore.UserSettings
import com.englishprep.ai.scoring.ItpScoringEngine
import com.englishprep.ai.scoring.ItpSectionRawInput
import com.englishprep.ai.scoring.ItpSectionType
import com.englishprep.ai.ui.components.tabular
import com.englishprep.ai.ui.feature.chat.ChatScreen
import com.englishprep.ai.ui.feature.chat.ChatUiState
import com.englishprep.ai.ui.feature.exam.ExamScreen
import com.englishprep.ai.ui.feature.exam.ExamUiState
import com.englishprep.ai.ui.feature.home.HomeScreen
import com.englishprep.ai.ui.feature.home.HomeUiState
import com.englishprep.ai.ui.feature.learn.ModuleDetailScreen
import com.englishprep.ai.ui.feature.learn.ModuleDetailUiState
import com.englishprep.ai.ui.feature.practice.PracticeScreen
import com.englishprep.ai.ui.feature.practice.PracticeUiState
import com.englishprep.ai.ui.feature.profile.ProfileScreen
import com.englishprep.ai.ui.feature.profile.ProfileUiState
import com.englishprep.ai.ui.feature.results.QuestionReviewRow
import com.englishprep.ai.ui.feature.results.ResultsScreen
import com.englishprep.ai.ui.feature.results.ResultsUiState
import com.englishprep.ai.ui.feature.vocab.VocabFlashcardScreen
import com.englishprep.ai.ui.feature.vocab.VocabUiState
import com.englishprep.ai.ui.feature.samples.SampleBankScreen
import com.englishprep.ai.ui.feature.samples.SampleBankUiState
import com.englishprep.ai.ui.theme.EnglishPrepTheme
import com.github.takahirom.roborazzi.captureRoboImage
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.persistentMapOf
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(application = Application::class, sdk = [34])
class ExamMateScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun home_light_compact() {
        capture("home_light_compact") {
            EnglishPrepTheme(darkTheme = false, reduceMotion = true) {
                SampleHome()
            }
        }
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun home_dark_compact() {
        capture("home_dark_compact") {
            EnglishPrepTheme(darkTheme = true, reduceMotion = true) {
                SampleHome()
            }
        }
    }

    @Test
    @Config(qualifiers = "w412dp-h915dp")
    fun practice_light_compact() {
        capture("practice_light_compact") {
            EnglishPrepTheme(darkTheme = false, reduceMotion = true) {
                PracticeScreen(
                    state = PracticeUiState(
                        isLoading = false,
                        selectedExam = ExamId.ITP_L1,
                        packs = persistentListOf(
                            samplePack("ITP-L1-01", "ITP Paket 1 — Campus Routines & Natural Systems", PackStatus.READY, 140, 115, false),
                            samplePack("QUALITY-ITP_L1-99905-1", "Going off track", PackStatus.SAMPLE, 4, 18, true),
                        ),
                    ),
                    onStartPractice = {},
                    onStartStrict = {},
                    onDismissMessage = {},
                )
            }
        }
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun exam_reading_light_compact() {
        capture("exam_reading_light_compact") {
            EnglishPrepTheme(darkTheme = false, reduceMotion = true) {
                SampleReadingExam()
            }
        }
    }

    @Test
    @Config(qualifiers = "w960dp-h720dp")
    fun exam_reading_expanded_tablet() {
        capture("exam_reading_expanded_tablet") {
            EnglishPrepTheme(darkTheme = false, reduceMotion = true) {
                SampleReadingExam()
            }
        }
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun exam_reading_font200() {
        capture("exam_reading_font200") {
            val baseDensity = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(baseDensity.density, 2.0f)) {
                EnglishPrepTheme(darkTheme = false, reduceMotion = true) {
                    SampleReadingExam()
                }
            }
        }
    }

    @Test
    @Config(qualifiers = "w412dp-h915dp")
    fun exam_listening_dark() {
        val asset = MediaAssetItem(
            id = "AST-L1",
            packId = "ITP-L1-01",
            relativePathOrUri = "asset://audio/ITP01-A01.wav",
            kind = "AUDIO",
            sha256 = "abc",
            byteSize = 1024L,
            durationMs = 11_000L,
            caption = "Conversation about laboratory schedule",
        )
        val q = QuestionItem(
            id = "Q-L1",
            packId = "ITP-L1-01",
            section = ExamSection.LISTENING,
            taskType = TaskType.CHOICE_SINGLE,
            prompt = "What will the two students likely do before the lab closes?",
            options = listOf(
                "Submit their preliminary report",
                "Calibrate the spectrometer",
                "Schedule an afternoon review",
                "Collect spare safety goggles",
            ),
            answer = "Calibrate the spectrometer",
            explanation = "Both speakers agree the optical bench needs calibration first.",
            rationaleSource = "ITP-MOD-01",
            audioAssetId = "AST-L1",
        )
        capture("exam_listening_dark") {
            EnglishPrepTheme(darkTheme = true, reduceMotion = true) {
                SampleExam(
                    state = ExamUiState(
                        isLoading = false,
                        examId = ExamId.ITP_L1,
                        mode = ExamMode.PRACTICE,
                        questions = persistentListOf(q, q.copy(id = "Q-L2")),
                        assets = mapOf("AST-L1" to asset),
                        answers = mapOf("Q-L1" to "Calibrate the spectrometer"),
                        audioState = AudioPlaybackState(
                            currentTitle = "Part A • Short Conversation",
                            isPlaying = false,
                            positionMs = 4_000L,
                            durationMs = 11_000L,
                            assetPath = "asset://audio/ITP01-A01.wav",
                        ),
                    ),
                    timerLabel = "34:52",
                )
            }
        }
    }

    @Test
    @Config(qualifiers = "w412dp-h915dp")
    fun results_review_dark() {
        val q1 = QuestionItem(
            id = "Q1",
            packId = "QUALITY-ITP_L1-99905-1",
            section = ExamSection.READING,
            taskType = TaskType.CHOICE_SINGLE,
            prompt = "What did Britain decide to build instead of a maglev track?",
            options = listOf("A conventional high-speed rail", "An atmospheric railway"),
            answer = "A conventional high-speed rail",
            explanation = "The closing discussion gives Britain's response as investment in conventional high-speed rail.",
            rationaleSource = "QuALITY:99905_q1",
        )
        val q2 = q1.copy(
            id = "Q2",
            prompt = "How did Andy Jones end up with a Maglev car?",
            answer = "He purchased it online",
            explanation = "The article describes Jones finding the old railcar for sale on eBay.",
        )
        capture("results_review_dark") {
            EnglishPrepTheme(darkTheme = true, reduceMotion = true) {
                ResultsScreen(
                    state = ResultsUiState(
                        isLoading = false,
                        sessionTitle = "Going off track",
                        examId = ExamId.ITP_L1,
                        overallEstimate = ScoreEstimate(
                            examId = ExamId.ITP_L1,
                            rawCorrect = 1,
                            rawTotal = 4,
                            skippedCount = 2,
                            accuracyPercent = 25,
                            primaryEstimateLabel = "1 dari 4 benar (25%)",
                            secondaryNote = "Hasil latihan TOEFL ITP. Skala resmi ETS 310–677.",
                        ),
                        sectionSummaries = listOf("Reading" to "1/4 (25%)"),
                        rows = listOf(
                            QuestionReviewRow(q1, "A conventional high-speed rail", GradingOutcome.Objective(true, false, 1, 1, "A conventional high-speed rail", "Benar")),
                            QuestionReviewRow(q2, "", GradingOutcome.Objective(false, true, 0, 1, "", "Belum dijawab")),
                        ),
                        wrongQuestionIds = listOf("Q2"),
                    ),
                    onBackHome = {},
                    onOpenModule = {},
                    onRetryMistakes = {},
                )
            }
        }
    }

    @Test
    @Config(qualifiers = "w412dp-h915dp")
    fun exam_written_expression_light() {
        val q = QuestionItem(
            id = "ITP-L1-01-Q066",
            packId = "ITP-L1-01",
            section = ExamSection.STRUCTURE,
            taskType = TaskType.ERROR_IDENTIFICATION,
            prompt = "Migratory whales [A] rely on low-frequency calls [B] to coordinate feeding, [C] avoid reefs, and [D] finding distant mates.",
            options = listOf(
                "[A] rely on low-frequency calls",
                "[B] to coordinate feeding,",
                "[C] avoid reefs, and",
                "[D] finding distant mates",
            ),
            answer = "[D] finding distant mates",
            explanation = "Paralelisme infinitif sesudah 'to' menuntut 'find distant mates'.",
            rationaleSource = "ITP-MOD-04",
        )
        capture("exam_written_expression_light") {
            EnglishPrepTheme(reduceMotion = true) {
                SampleExam(
                    state = ExamUiState(
                        isLoading = false,
                        examId = ExamId.ITP_L1,
                        mode = ExamMode.PRACTICE,
                        questions = persistentListOf(q),
                        answers = mapOf("ITP-L1-01-Q066" to "[D] finding distant mates"),
                    ),
                    timerLabel = "24:18",
                )
            }
        }
    }

    @Test
    @Config(qualifiers = "w412dp-h915dp")
    fun results_itp_score_report_light() {
        val report = ItpScoringEngine().scoreFullForm(
            listening = ItpSectionRawInput(ItpSectionType.LISTENING, 30, 20, 0),
            structure = ItpSectionRawInput(ItpSectionType.STRUCTURE, 25, 15, 0),
            reading = ItpSectionRawInput(ItpSectionType.READING, 35, 15, 0),
            targetScore = 500,
        )
        val qFlagged = QuestionItem(
            id = "ITP-Q1",
            packId = "ITP-L1-01",
            section = ExamSection.STRUCTURE,
            taskType = TaskType.ERROR_IDENTIFICATION,
            prompt = "Migratory whales [A] rely on low-frequency calls [B] to coordinate feeding, [C] avoid reefs, and [D] finding distant mates.",
            options = listOf("[A] rely on low-frequency calls", "[B] to coordinate feeding,", "[C] avoid reefs, and", "[D] finding distant mates"),
            answer = "[D] finding distant mates",
            explanation = "Paralelisme infinitif menuntut 'find distant mates'.",
            rationaleSource = "ITP-MOD-04",
        )
        capture("results_itp_score_report_light") {
            EnglishPrepTheme(reduceMotion = true) {
                ResultsScreen(
                    state = ResultsUiState(
                        isLoading = false,
                        sessionTitle = "ITP Paket 1 — Campus Routines & Natural Systems",
                        examId = ExamId.ITP_L1,
                        overallEstimate = ScoreEstimate(
                            examId = ExamId.ITP_L1,
                            rawCorrect = 90,
                            rawTotal = 140,
                            skippedCount = 0,
                            accuracyPercent = 64,
                            primaryEstimateLabel = "90 dari 140 benar (64%)",
                            secondaryNote = "Perkiraan latihan non-resmi (ESTIMATE_V1) • Bukan skor resmi ETS.",
                        ),
                        itpScoreReport = report,
                        itpTargetLabel = "LPDP Magister DN",
                        sectionSummaries = listOf(
                            "Listening" to "30/50 (60%) • Skala 53",
                            "Structure" to "25/40 (62%) • Skala 54",
                            "Reading" to "35/50 (70%) • Skala 56",
                        ),
                        rows = listOf(
                            QuestionReviewRow(
                                question = qFlagged,
                                userAnswer = "[B] to coordinate feeding,",
                                outcome = GradingOutcome.Objective(false, false, 0, 1, "[D] finding distant mates", "Kurang tepat"),
                                isFlagged = true,
                            ),
                        ),
                        wrongQuestionIds = listOf("ITP-Q1"),
                    ),
                    onBackHome = {},
                    onOpenModule = {},
                    onRetryMistakes = {},
                )
            }
        }
    }

    private fun capture(name: String, content: @Composable () -> Unit) {
        composeRule.setContent(content)
        composeRule.onRoot().captureRoboImage(filePath = "src/test/snapshots/$name.png")
    }

    @Composable
    private fun SampleHome() {
        HomeScreen(
            state = HomeUiState(
                isLoading = false,
                selectedExam = ExamId.ITP_L1,
                activeSessionId = "SES-1",
                activeSessionTitle = "ITP Paket 1 — Campus Routines & Natural Systems",
                activeSessionAnsweredCount = 35,
                activeSessionTotalCount = 140,
                averageAccuracyPercent = 78,
                completedSessionCount = 2,
                itpTargetPresetLabel = "LPDP Magister DN",
                itpTargetScore = 500,
                latestItpFullScore = 543,
                latestItpCefrLabel = "CEFR B2",
            ),
            onOpenSwitcher = {},
            onDismissSwitcher = {},
            onSelectExam = {},
            onPrimaryAction = {},
            onOpenModule = {},
            onOpenPractice = {},
            onOpenChat = {},
            onOpenProfileAi = {},
        )
    }

    @Composable
    private fun SampleReadingExam() {
        val passage = PassageItem(
            id = "PAS-99905",
            packId = "QUALITY-ITP_L1-99905-1",
            title = "Going off track",
            body = "The story of Britain's first magnetic levitation trains starts in the 1960s, when engineers " +
                "tested experimental linear induction motors along test tracks in the East Midlands.\n\n" +
                "Decades later, municipal planners turned back toward conventional high-speed rail corridors " +
                "because existing urban junctions could be upgraded incrementally.",
        )
        val q = QuestionItem(
            id = "Q-R1",
            packId = "QUALITY-ITP_L1-99905-1",
            section = ExamSection.READING,
            taskType = TaskType.CHOICE_SINGLE,
            prompt = "What did Britain decide to build instead of a maglev track?",
            options = listOf(
                "A conventional high-speed rail",
                "An atmospheric railway",
                "A suburban monorail loop",
                "More regional airports",
            ),
            answer = "A conventional high-speed rail",
            explanation = "The passage notes a pivot back to conventional high-speed rail corridors.",
            rationaleSource = "QuALITY:99905_q1",
            passageId = "PAS-99905",
        )
        SampleExam(
            state = ExamUiState(
                isLoading = false,
                examId = ExamId.ITP_L1,
                mode = ExamMode.PRACTICE,
                questions = persistentListOf(q, q.copy(id = "Q-R2")),
                passages = mapOf("PAS-99905" to passage),
                answers = mapOf("Q-R1" to "A conventional high-speed rail"),
            ),
            timerLabel = "17:45",
        )
    }

    @Composable
    private fun SampleExam(state: ExamUiState, timerLabel: String) {
        ExamScreen(
            state = state,
            onBack = {},
            onSelectAnswer = { _, _ -> },
            onToggleMulti = { _, _ -> },
            onSetMatching = { _, _, _ -> },
            onAppendSequence = { _, _ -> },
            onRemoveLastSequence = {},
            onToggleFlag = {},
            onCheckPractice = {},
            onEvaluateSubjective = {},
            onStartPrepCountdown = {},
            onStartRecording = { false },
            onStopRecording = {},
            onPlayOwnRecording = {},
            onSpeakTts = {},
            onNext = {},
            onPrev = {},
            onGoTo = {},
            onSetNavigator = {},
            onSetPassageSheet = {},
            onToggleAudio = {},
            onReplayAudio = {},
            onSeekAudio = {},
            onSetAudioSpeed = {},
            onSubmit = {},
            timer = {
                Text(
                    text = timerLabel,
                    style = MaterialTheme.typography.titleMedium.tabular(),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            },
        )
    }

    private fun samplePack(
        id: String,
        title: String,
        status: PackStatus,
        count: Int,
        minutes: Int,
        supplemental: Boolean,
    ) = ContentPackSummary(
        packId = id,
        examId = ExamId.ITP_L1,
        edition = "2026.2",
        title = title,
        theme = if (supplemental) "Latihan Reading" else "Campus dialogues, passive solar & clause grammar",
        status = status,
        blueprintCount = if (supplemental) 140 else count,
        availableCount = count,
        durationMinutes = minutes,
        blueprintDurationMinutes = 115,
        license = if (supplemental) "CC BY 4.0" else "Original",
        provenance = if (supplemental) "Christopher Beanland / QuALITY (CC BY 4.0)" else "Original",
        audioBytes = if (supplemental) 0L else 4_200_000L,
    )

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun chat_greeting_dark() {
        capture("chat_greeting_dark") {
            EnglishPrepTheme(darkTheme = true, reduceMotion = true) {
                ChatScreen(
                    state = ChatUiState(
                        selectedExam = ExamId.ITP_L1,
                        llmState = LlmModelState.Unloaded,
                        contextSourceId = "ITP-MOD-09",
                        contextTitle = "Written Expression: Prepositional Idioms",
                        moduleTitlesById = persistentMapOf(
                            "ITP-MOD-09" to "Written Expression: Prepositional Idioms",
                        ),
                        messages = persistentListOf(
                            ChatMessageEntity(
                                id = "MSG-1",
                                threadId = "THR-1",
                                role = "USER",
                                text = "halo",
                                citationsJson = null,
                                modelId = null,
                                createdAt = 1L,
                            ),
                            ChatMessageEntity(
                                id = "MSG-2",
                                threadId = "THR-1",
                                role = "ASSISTANT",
                                text = "Halo! Ada materi TOEFL ITP Level 1 atau soal yang ingin kita bahas bersama?",
                                citationsJson = """["ITP-MOD-09"]""",
                                modelId = "local-search",
                                createdAt = 2L,
                            ),
                        ),
                    ),
                    onBack = {},
                    onOpenModelManager = {},
                    onDraftChange = {},
                    onSend = {},
                    onCancel = {},
                    onClearChat = {},
                    onRegenerate = {},
                    onOpenModule = {},
                )
            }
        }
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun module_reader_dark() {
        capture("module_reader_dark") {
            EnglishPrepTheme(darkTheme = true, reduceMotion = true) {
                SampleModuleReader()
            }
        }
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun module_reader_light() {
        capture("module_reader_light") {
            EnglishPrepTheme(darkTheme = false, reduceMotion = true) {
                SampleModuleReader()
            }
        }
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun profile_grouped_dark() {
        capture("profile_grouped_dark") {
            EnglishPrepTheme(darkTheme = true, reduceMotion = true) {
                ProfileScreen(
                    state = ProfileUiState(settings = UserSettings()),
                    onSelectLanguage = {},
                    onSelectTheme = {},
                    onSelectSpeed = {},
                    onToggleFontBoost = {},
                    onToggleReduceMotion = {},
                    onToggleHaptics = {},
                    onToggleReminder = {},
                    onImportGemma4 = {},
                    onImportWhisper = {},
                    onImportPack = {},
                    onActivateModel = {},
                    onDeleteModel = {},
                    onOpenExternalUrl = {},
                    onExportBackup = {},
                    onRestoreBackup = {},
                    onDeleteAllData = {},
                    onDismissBanner = {},
                    onOpenModelManager = {},
                    deviceMemorySummaryOverride = "RAM perangkat terdeteksi • 128.0 GB ruang tersedia • Kompatibel dengan Gemma 4 E2B IT (±2,6 GB)",
                )
            }
        }
    }

    @Composable
    private fun SampleModuleReader() {
        val sampleModule = CourseModuleItem(
            id = "ITP-MOD-04",
            examId = ExamId.ITP_L1,
            section = ExamSection.STRUCTURE,
            title = "Structure: Clauses, Inversion & Subject-Verb Agreement",
            objective = "Melengkapi struktur kalimat akademik dengan subjek, kata kerja utama, dan inversi yang tepat.",
            theory = "(1) Pisahkan frasa preposisi dan appositive antara koma agar inti Subject + Verb terlihat. (2) Periksa jumlah klausa: N klausa membutuhkan N-1 konektor yang tepat. (3) Jika kalimat diawali ekspresi negatif seperti Never atau Seldom, gunakan inversi Auxiliary + Subject + Verb.",
            workedExample = "'Seldom ___ such rapid coastal sedimentation.' -> 'have researchers documented'",
            commonMistake = "Lupa melakukan inversi setelah kata keterangan negatif di awal kalimat.",
            difficulty = "B1-B2",
            estimatedMinutes = 20,
            sortIndex = 4,
            license = "CC BY 4.0",
            provenance = "Original + ESL Grammar",
        )
        ModuleDetailScreen(
            state = ModuleDetailUiState(
                isLoading = false,
                module = sampleModule,
                isBookmarked = true,
                audioState = AudioPlaybackState(),
            ),
            onBack = {},
            onAskTutor = {},
            onAnswerDrill = { _, _ -> },
            onCheckDrill = { _, _, _ -> },
            onToggleAudio = {},
            onReplayAudio = {},
            onSeekAudio = {},
            onSetSpeed = {},
            onToggleBookmark = {},
        )
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun vocab_flashcard_light() {
        capture("vocab_flashcard_light") {
            EnglishPrepTheme(darkTheme = false, reduceMotion = true) {
                SampleVocabFlashcard()
            }
        }
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun vocab_flashcard_dark() {
        capture("vocab_flashcard_dark") {
            EnglishPrepTheme(darkTheme = true, reduceMotion = true) {
                SampleVocabFlashcard()
            }
        }
    }

    @Composable
    private fun SampleVocabFlashcard() {
        VocabFlashcardScreen(
            state = VocabUiState(
                isLoading = false,
                isFlashcardMode = true,
                entries = persistentListOf(
                    VocabEntry(
                        id = "VOCAB-001",
                        category = VocabCategory.ACADEMIC,
                        term = "mitigate",
                        ipa = "/ˈmɪt.ɪ.ɡeɪt/",
                        indonesian = "mengurangi / meredakan",
                        definition = "To make less severe, harmful, or painful.",
                        example = "Coastal wetlands help mitigate storm surges during tropical cyclones.",
                        extraForms = "mitigation (n.), mitigated (adj.)",
                        examScope = "ALL",
                    ),
                ),
                cardRevealed = true,
                dueCount = 12,
                totalCount = 219,
            ),
            onBack = {},
            onSelectCategory = {},
            onSearchChange = {},
            onSetFlashcardMode = {},
            onRevealCard = {},
            onRateCard = { _, _ -> },
            onNextCard = {},
            onSpeak = {},
        )
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun sample_bank_light() {
        capture("sample_bank_light") {
            EnglishPrepTheme(darkTheme = false, reduceMotion = true) {
                SampleBankShowcase()
            }
        }
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun sample_bank_dark() {
        capture("sample_bank_dark") {
            EnglishPrepTheme(darkTheme = true, reduceMotion = true) {
                SampleBankShowcase()
            }
        }
    }

    @Composable
    private fun SampleBankShowcase() {
        SampleBankScreen(
            state = SampleBankUiState(
                isLoading = false,
                selectedCategory = SampleCategory.SPEAKING_CUE_CARD,
                expandedEntryId = "SMP-SPK-01",
                totalCount = 54,
                entries = persistentListOf(
                    SampleBankEntry(
                        id = "SMP-SPK-01",
                        category = SampleCategory.SPEAKING_CUE_CARD,
                        examScope = "BOTH",
                        title = "Cue Card 1: A Skill You Learned Outside Formal Classes",
                        bandTarget = "Band 8.5",
                        prompt = "Describe a practical skill you learned on your own or from a family member outside school.",
                        bullets = listOf("What skill it is", "Which resources helped you", "What challenge appeared initially"),
                        modelAnswer = "One practical skill I taught myself was soldering household headphone cables calmly at my study desk.",
                        keyVocabulary = listOf("solder", "frayed sleeve", "self-reliant"),
                        examinerNotes = "Cerita detail konkret membuat alur Part 2 terdengar alami dan terstruktur.",
                        followUpQuestions = listOf("Do you think schools should teach practical repair skills?"),
                        prepSeconds = 60,
                        speakSeconds = 120,
                    ),
                ),
            ),
            onBack = {},
            onSelectCategory = {},
            onSearchChange = {},
            onToggleExpanded = {},
            onAskTutor = {},
        )
    }
}
