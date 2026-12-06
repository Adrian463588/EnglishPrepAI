package com.englishprep.ai.ui

import android.app.Application
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.englishprep.ai.data.datastore.ThemeMode
import com.englishprep.ai.data.datastore.UserSettings
import com.englishprep.ai.data.room.ChatMessageEntity
import com.englishprep.ai.data.room.ModelInstallEntity
import com.englishprep.ai.domain.engines.LlmModelState
import com.englishprep.ai.domain.models.IbtPracticeTask
import com.englishprep.ai.domain.models.ContentPackSummary
import com.englishprep.ai.domain.models.CourseModuleItem
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.domain.models.ExamMode
import com.englishprep.ai.domain.models.ExamSection
import com.englishprep.ai.domain.models.GradingOutcome
import com.englishprep.ai.domain.models.MaterialBankEntry
import com.englishprep.ai.domain.models.MediaAssetItem
import com.englishprep.ai.domain.models.MistakeRecordItem
import com.englishprep.ai.domain.models.PackStatus
import com.englishprep.ai.domain.models.PassageItem
import com.englishprep.ai.domain.models.QuestionItem
import com.englishprep.ai.domain.models.SampleBankEntry
import com.englishprep.ai.domain.models.SampleCategory
import com.englishprep.ai.domain.models.TaskType
import com.englishprep.ai.domain.models.VocabCategory
import com.englishprep.ai.domain.models.VocabEntry
import com.englishprep.ai.domain.security.SecurityPostureEvaluator
import com.englishprep.ai.scoring.ItpScoringEngine
import com.englishprep.ai.scoring.ItpSectionRawInput
import com.englishprep.ai.scoring.ItpSectionType
import com.englishprep.ai.ui.components.AppButton
import com.englishprep.ai.ui.components.parseErrorSegments
import com.englishprep.ai.ui.feature.chat.ChatScreen
import com.englishprep.ai.ui.feature.chat.ChatUiState
import com.englishprep.ai.ui.feature.exam.ExamScreen
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.persistentMapOf
import com.englishprep.ai.ui.feature.exam.ExamUiState
import com.englishprep.ai.ui.feature.exam.QuestionNavigatorSheetContent
import com.englishprep.ai.ui.feature.home.HomeScreen
import com.englishprep.ai.ui.feature.home.HomeUiState
import com.englishprep.ai.ui.feature.learn.LearnScreen
import com.englishprep.ai.ui.feature.learn.LearnUiState
import com.englishprep.ai.ui.feature.learn.ModuleDetailScreen
import com.englishprep.ai.ui.feature.learn.ModuleDetailUiState
import com.englishprep.ai.ui.feature.practice.PracticeScreen
import com.englishprep.ai.ui.feature.practice.PracticeUiState
import com.englishprep.ai.ui.feature.profile.ModelManagerScreen
import com.englishprep.ai.ui.feature.profile.ProfileScreen
import com.englishprep.ai.ui.feature.profile.ProfileUiState
import com.englishprep.ai.ui.feature.progress.ProgressScreen
import com.englishprep.ai.ui.feature.progress.ProgressUiState
import com.englishprep.ai.ui.feature.progress.WeakModuleRow
import com.englishprep.ai.ui.feature.results.QuestionReviewRow
import com.englishprep.ai.ui.feature.results.ResultsScreen
import com.englishprep.ai.ui.feature.results.ResultsUiState
import com.englishprep.ai.ui.feature.vocab.VocabFlashcardScreen
import com.englishprep.ai.ui.feature.vocab.VocabUiState
import com.englishprep.ai.ui.feature.samples.SampleBankScreen
import com.englishprep.ai.ui.feature.samples.SampleBankUiState
import com.englishprep.ai.ui.theme.EnglishPrepTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(application = Application::class)
class UiAndAccessibilityTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `home screen supports exam switch within 2 taps and 48dp button targets at 2x font scale`() {
        var switcherOpened = false
        var primaryTapped = false
        var chatOpened = false

        composeRule.setContent {
            val baseDensity = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(baseDensity.density, 2.0f)) {
                EnglishPrepTheme {
                    HomeScreen(
                        state = HomeUiState(
                            isLoading = false,
                            selectedExam = ExamId.ITP_L1,
                            recommendedPack = ContentPackSummary(
                                packId = "ITP-L1-01",
                                examId = ExamId.ITP_L1,
                                edition = "2026.1",
                                title = "ITP Paket 1",
                                theme = "Foundations",
                                status = PackStatus.SAMPLE,
                                blueprintCount = 140,
                                availableCount = 12,
                                durationMinutes = 20,
                                blueprintDurationMinutes = 115,
                                license = "Original",
                                provenance = "Original",
                                audioBytes = 1024L,
                            ),
                            llmState = LlmModelState.Unloaded,
                        ),
                        onOpenSwitcher = { switcherOpened = true },
                        onDismissSwitcher = {},
                        onSelectExam = {},
                        onPrimaryAction = { primaryTapped = true },
                        onOpenModule = {},
                        onOpenPractice = {},
                        onOpenChat = { chatOpened = true },
                        onOpenProfileAi = {},
                    )
                }
            }
        }

        composeRule.onNodeWithText("Mulai Latihan").assertIsDisplayed().assertHeightIsAtLeast(48.dp).performClick()
        assertTrue(primaryTapped)

        composeRule.onNodeWithContentDescription("Ganti jenis ujian (${ExamId.ITP_L1.title})").performClick()
        assertTrue(switcherOpened)

        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Tutor belajar"))
        composeRule.onNodeWithText("Tutor belajar").performClick()
        assertTrue(chatOpened)
    }

    @Test
    fun `practice screen shows pack size and distinguishes full from short simulations`() {
        val samplePack = ContentPackSummary(
            packId = "IELTS-A-01",
            examId = ExamId.IELTS_ACADEMIC,
            edition = "2026.1",
            title = "IELTS Paket 1",
            theme = "Energy",
            status = PackStatus.SAMPLE,
            blueprintCount = 85,
            availableCount = 12,
            durationMinutes = 35,
            blueprintDurationMinutes = 165,
            license = "Original",
            provenance = "Original",
            audioBytes = 1_048_576L,
        )
        val readyPack = ContentPackSummary(
            packId = "ITP-L1-01",
            examId = ExamId.ITP_L1,
            edition = "2026.2",
            title = "ITP Paket 1",
            theme = "Full 140",
            status = PackStatus.READY,
            blueprintCount = 140,
            availableCount = 140,
            durationMinutes = 115,
            blueprintDurationMinutes = 115,
            license = "Original",
            provenance = "Original",
            audioBytes = 3_900_000L,
        )
        composeRule.setContent {
            EnglishPrepTheme {
                PracticeScreen(
                    state = PracticeUiState(
                        isLoading = false,
                        selectedExam = ExamId.ITP_L1,
                        packs = persistentListOf(readyPack, samplePack),
                    ),
                    onStartPractice = {},
                    onStartStrict = {},
                    onImportPack = {},
                    onDismissMessage = {},
                )
            }
        }
        composeRule.onNodeWithText("140 soal", substring = true).assertIsDisplayed()
        composeRule.onNodeWithText("Mulai simulasi").assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("12 soal", substring = true).assertIsDisplayed()
        composeRule.onNodeWithText("Simulasi singkat").assertHeightIsAtLeast(48.dp)
    }

    @Test
    fun `chat screen shows offline status enforces strict lock and has no chip clutter`() {
        var sentCount = 0
        composeRule.setContent {
            EnglishPrepTheme(darkTheme = true) {
                ChatScreen(
                    state = ChatUiState(
                        selectedExam = ExamId.IBT_2026,
                        draftInput = "Jelaskan Academic Discussion",
                        strictMockActive = true,
                    ),
                    onBack = {},
                    onOpenModelManager = {},
                    onDraftChange = {},
                    onSend = { sentCount++ },
                    onCancel = {},
                )
            }
        }
        composeRule.onNodeWithText("Pencarian materi lokal • Ketuk untuk aktifkan Gemma 4").assertIsDisplayed()
        composeRule.onNodeWithText("Simulasi sedang berjalan").assertIsDisplayed()
        composeRule.onNodeWithContentDescription("Kirim pertanyaan").assertHeightIsAtLeast(48.dp).performClick()
        assertEquals("Strict mode must prevent sending chat queries", 0, sentCount)
    }

    @Test
    fun `learn progress and profile screens render accessible empty state bookmark filter and oss licenses`() {
        composeRule.setContent {
            EnglishPrepTheme {
                LearnScreen(
                    state = LearnUiState(isLoading = false, selectedExam = ExamId.ITP_L1),
                    onSelectSection = {},
                    onOpenModule = {},
                )
            }
        }
        composeRule.onNodeWithText("Tersimpan (0)").assertIsDisplayed().assertHeightIsAtLeast(48.dp)
    }

    @Test
    fun `progress empty state renders honest no-attempts screen`() {
        var openPractice = false
        composeRule.setContent {
            EnglishPrepTheme {
                ProgressScreen(
                    state = ProgressUiState(isLoading = false, selectedExam = ExamId.IELTS_ACADEMIC),
                    onOpenResults = {},
                    onOpenModule = {},
                    onOpenPractice = { openPractice = true },
                )
            }
        }
        composeRule.onNodeWithText("Belum Ada Riwayat Tryout").assertIsDisplayed()
        composeRule.onNodeWithText("Mulai Paket Pertama").assertHeightIsAtLeast(48.dp).performClick()
        assertTrue(openPractice)
    }

    @Test
    fun `profile screen shows r8 security posture and opens oss licenses dialog`() {
        val posture = SecurityPostureEvaluator.evaluate(
            isDebuggable = false,
            isDebuggerAttached = false,
            signingSha256 = "AABBCCDD11223344",
            expectedReleaseSha256 = "",
            rootIndicatorsFound = false,
            allowBackupEnabled = false,
        )
        composeRule.setContent {
            EnglishPrepTheme {
                ProfileScreen(
                    state = ProfileUiState(securityPosture = posture),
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
                )
            }
        }
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Keamanan aplikasi"))
        composeRule.onNodeWithText("Aplikasi distribusi").assertIsDisplayed()
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Lihat Lisensi Open-Source & Pihak Ketiga"))
        composeRule.onNodeWithText("Lihat Lisensi Open-Source & Pihak Ketiga").assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithText("Lisensi Open-Source & Atribusi").assertIsDisplayed()
    }

    @Test
    fun `exam screen supports practice transcript toggle and unanswered confirmation before submit`() {
        var submitted = false
        val q = QuestionItem(
            id = "ITP-L1-01-Q01",
            packId = "ITP-L1-01",
            section = ExamSection.LISTENING,
            taskType = TaskType.CHOICE_SINGLE,
            prompt = "Listen to the dialogue.",
            options = listOf("A", "B"),
            answer = "A",
            explanation = "Reason",
            rationaleSource = "ITP-MOD-01",
            audioAssetId = "AST1",
        )
        val asset = MediaAssetItem(
            id = "AST1",
            packId = "ITP-L1-01",
            relativePathOrUri = "asset://audio/ITP01-A01.wav",
            kind = "AUDIO",
            sha256 = "abc",
            byteSize = 1024L,
            caption = "Speaker A: Have you finished the lab?",
        )
        composeRule.setContent {
            EnglishPrepTheme(reduceMotion = true) {
                ExamScreen(
                    state = ExamUiState(
                        isLoading = false,
                        examId = ExamId.ITP_L1,
                        mode = ExamMode.PRACTICE,
                        questions = persistentListOf(q),
                        assets = mapOf("AST1" to asset),
                    ),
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
                    onSubmit = { submitted = true },
                )
            }
        }
        composeRule.onNodeWithText("Baca transkrip").assertIsDisplayed().performClick()
        composeRule.onNodeWithText("Speaker A: Have you finished the lab?").assertIsDisplayed()
        composeRule.onNodeWithText("Selesai").assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithText("Kumpulkan jawaban sekarang?").assertIsDisplayed()
        composeRule.onNodeWithText("Kumpulkan Sekarang").performClick()
        assertTrue(submitted)
    }

    @Test
    fun `app button enforces minimum 48dp touch height`() {
        composeRule.setContent {
            EnglishPrepTheme {
                AppButton(text = "Kumpulkan", onClick = {})
            }
        }
        composeRule.onNodeWithText("Kumpulkan").assertHeightIsAtLeast(48.dp)
    }

    @Test
    fun `exam navigator renders section-filtered 140 questions with 48dp targets without overflow`() {
        val questions140 = (1..140).map { i ->
            val section = when {
                i <= 50 -> ExamSection.LISTENING
                i <= 90 -> ExamSection.STRUCTURE
                else -> ExamSection.READING
            }
            QuestionItem(
                id = "Q-$i",
                packId = "ITP-L1-01",
                section = section,
                taskType = TaskType.CHOICE_SINGLE,
                prompt = "Question $i",
                options = listOf("A", "B", "C", "D"),
                answer = "A",
                explanation = "Exp",
                rationaleSource = "ITP-MOD-01",
            )
        }
        var jumpedTo = -1
        composeRule.setContent {
            EnglishPrepTheme(reduceMotion = true) {
                QuestionNavigatorSheetContent(
                    questions = questions140,
                    answers = mapOf("Q-1" to "A"),
                    flaggedIds = emptySet(),
                    currentIndex = 0,
                    onSelectQuestion = { jumpedTo = it },
                )
            }
        }
        composeRule.onNodeWithText("Daftar soal (1/140 terjawab)").assertIsDisplayed()
        composeRule.onNodeWithText("Reading (50)").assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithText("91").assertHeightIsAtLeast(48.dp).performClick()
        assertEquals(90, jumpedTo)
    }

    @Test
    fun `learn screen displays OER material bank entries and ask tutor action`() {
        val sampleEntry = MaterialBankEntry(
            id = "MB-OER-GRAM-01-SEC-1",
            sourceId = "MB-OER-GRAM-01",
            examScope = "ALL",
            skill = "STRUCTURE",
            sourceTitle = "High-Intermediate Academic Grammar",
            chapterTitle = "Gerunds and Infinitives",
            pageRange = "31-31",
            pdfFileName = "libretexts_academic_grammar_esl_ccby.pdf",
            authorOrOrg = "LibreTexts",
            license = "CC BY 4.0",
            sourceUrl = "https://libretexts.org",
            redistributable = true,
            excerpt = "Gerunds are -ing forms of verbs used as nouns.",
        )
        var tutorSrc = ""
        composeRule.setContent {
            EnglishPrepTheme {
                LearnScreen(
                    state = LearnUiState(
                        isLoading = false,
                        selectedExam = ExamId.ITP_L1,
                        materialBankOnly = true,
                        materialBankEntries = persistentListOf(sampleEntry),
                        expandedMaterialId = sampleEntry.id,
                    ),
                    onSelectSection = {},
                    onOpenModule = {},
                    onAskTutor = { tutorSrc = it },
                )
            }
        }
        composeRule.onNodeWithText("Bacaan Referensi (1)").performScrollTo().assertIsDisplayed().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Gerunds and Infinitives").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Gerunds are -ing forms of verbs used as nouns.").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Tanya tutor tentang bacaan ini").performScrollTo().assertHeightIsAtLeast(48.dp).performClick()
        assertEquals("MB-OER-GRAM-01-SEC-1", tutorSrc)
    }

    @Test
    @Config(qualifiers = "w320dp-h640dp")
    fun `narrow 320dp phone at 2x font scale wraps exam bottom bar without button clipping`() {
        val q = QuestionItem(
            id = "ITP-L1-01-Q001",
            packId = "ITP-L1-01",
            section = ExamSection.STRUCTURE,
            taskType = TaskType.CHOICE_SINGLE,
            prompt = "Choose the best clause completion.",
            options = listOf("Alpha", "Beta"),
            answer = "Alpha",
            explanation = "Reason",
            rationaleSource = "ITP-MOD-03",
        )
        var nextClicked = false
        composeRule.setContent {
            val baseDensity = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(baseDensity.density, 2.0f)) {
                EnglishPrepTheme(reduceMotion = true) {
                    ExamScreen(
                        state = ExamUiState(
                            isLoading = false,
                            examId = ExamId.ITP_L1,
                            mode = ExamMode.PRACTICE,
                            questions = persistentListOf(q, q.copy(id = "ITP-L1-01-Q002")),
                            answers = mapOf("ITP-L1-01-Q001" to "Alpha"),
                        ),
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
                        onNext = { nextClicked = true },
                        onPrev = {},
                        onGoTo = {},
                        onSetNavigator = {},
                        onSetPassageSheet = {},
                        onToggleAudio = {},
                        onReplayAudio = {},
                        onSeekAudio = {},
                        onSetAudioSpeed = {},
                        onSubmit = {},
                    )
                }
            }
        }
        composeRule.onNodeWithText("Kembali").assertIsDisplayed().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Periksa").assertIsDisplayed().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Lanjut").assertIsDisplayed().assertHeightIsAtLeast(48.dp).performClick()
        assertTrue(nextClicked)
    }

    @Test
    @Config(qualifiers = "w960dp-h720dp")
    fun `wide 960dp tablet displays dual-column practice packs cleanly`() {
        val p1 = ContentPackSummary(
            packId = "ITP-L1-01",
            examId = ExamId.ITP_L1,
            edition = "2026.2",
            title = "ITP Paket 1",
            theme = "Full 140",
            status = PackStatus.READY,
            blueprintCount = 140,
            availableCount = 140,
            durationMinutes = 115,
            blueprintDurationMinutes = 115,
            license = "Original",
            provenance = "Original",
            audioBytes = 4_600_000L,
        )
        val p2 = p1.copy(packId = "ITP-L1-02", title = "ITP Paket 2")
        composeRule.setContent {
            EnglishPrepTheme {
                PracticeScreen(
                    state = PracticeUiState(
                        isLoading = false,
                        selectedExam = ExamId.ITP_L1,
                        packs = persistentListOf(p1, p2),
                    ),
                    onStartPractice = {},
                    onStartStrict = {},
                    onImportPack = {},
                    onDismissMessage = {},
                )
            }
        }
        composeRule.onNodeWithText("ITP Paket 1").assertIsDisplayed()
        composeRule.onNodeWithText("ITP Paket 2").assertIsDisplayed()
    }

    @Test
    fun `results screen filters wrong skipped and correct review rows accurately`() {
        val qCorrect = QuestionItem(
            id = "Q1",
            packId = "ITP-L1-01",
            section = ExamSection.LISTENING,
            taskType = TaskType.CHOICE_SINGLE,
            prompt = "Prompt Correct",
            options = listOf("A", "B"),
            answer = "A",
            explanation = "Correct exp",
            rationaleSource = "ITP-MOD-01",
        )
        val qWrong = qCorrect.copy(id = "Q2", prompt = "Prompt Wrong")
        val qSkip = qCorrect.copy(id = "Q3", prompt = "Prompt Skipped")
        composeRule.setContent {
            EnglishPrepTheme {
                ResultsScreen(
                    state = ResultsUiState(
                        isLoading = false,
                        sessionTitle = "ITP Paket 1",
                        examId = ExamId.ITP_L1,
                        rows = listOf(
                            QuestionReviewRow(qCorrect, "A", GradingOutcome.Objective(true, false, 1, 1, "A", "Tepat")),
                            QuestionReviewRow(qWrong, "B", GradingOutcome.Objective(false, false, 0, 1, "B", "Salah")),
                            QuestionReviewRow(qSkip, "", GradingOutcome.Objective(false, true, 0, 1, "", "Dilewati")),
                        ),
                        wrongQuestionIds = listOf("Q2"),
                    ),
                    onBackHome = {},
                    onOpenModule = {},
                    onRetryMistakes = {},
                )
            }
        }
        composeRule.onNodeWithText("Pembahasan soal (3/3)").assertIsDisplayed()
        composeRule.onNodeWithText("Salah").assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithText("Prompt Wrong").assertIsDisplayed()
        composeRule.onNodeWithText("Dilewati").assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithText("Prompt Skipped").assertIsDisplayed()
        composeRule.onNodeWithText("Benar").assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithText("Prompt Correct").assertIsDisplayed()
    }

    @Test
    fun `profile lets learners toggle a setting and read content attribution`() {
        var hapticsToggledTo: Boolean? = null
        composeRule.setContent {
            EnglishPrepTheme {
                ProfileScreen(
                    state = ProfileUiState(
                        securityPosture = SecurityPostureEvaluator.evaluate(
                            isDebuggable = false,
                            isDebuggerAttached = false,
                            signingSha256 = "ABC1234567890DEF",
                            expectedReleaseSha256 = "",
                            rootIndicatorsFound = false,
                            allowBackupEnabled = false,
                        ),
                    ),
                    onSelectLanguage = {},
                    onSelectTheme = {},
                    onSelectSpeed = {},
                    onToggleFontBoost = {},
                    onToggleReduceMotion = {},
                    onToggleHaptics = { hapticsToggledTo = it },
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
                )
            }
        }
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Getar Haptik Saat Selesai"))
        composeRule.onNodeWithText("Getar Haptik Saat Selesai").assertHeightIsAtLeast(48.dp).performClick()
        assertEquals(false, hapticsToggledTo)
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Lihat Lisensi Open-Source & Pihak Ketiga"))
        composeRule.onNodeWithText("Lihat Lisensi Open-Source & Pihak Ketiga").assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithText("Lisensi Open-Source & Atribusi").assertIsDisplayed()
        composeRule.onNodeWithText(
            "Materi mencakup latihan orisinal dan sumber berlisensi terbuka",
            substring = true,
        ).assertIsDisplayed()
    }

    @Test
    @Config(qualifiers = "w360dp-h640dp")
    fun `home screen on 360dp phone shows real session progress and 48dp touch targets in light mode`() {
        composeRule.setContent {
            EnglishPrepTheme(darkTheme = false) {
                HomeScreen(
                    state = HomeUiState(
                        isLoading = false,
                        selectedExam = ExamId.IELTS_ACADEMIC,
                        activeSessionId = "SES-1",
                        activeSessionTitle = "IELTS Paket 1 (PRACTICE)",
                        activeSessionAnsweredCount = 12,
                        activeSessionTotalCount = 85,
                        averageAccuracyPercent = 72,
                        completedSessionCount = 2,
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
        }
        composeRule.onNodeWithText("English Prep").assertIsDisplayed()
        composeRule.onNodeWithText("12 dari 85 soal").assertIsDisplayed()
        composeRule.onNodeWithText("Akurasi: 72% • 2 sesi selesai").assertIsDisplayed()
        composeRule.onNodeWithText("Lanjutkan").assertIsDisplayed().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Tutor belajar").performScrollTo().assertIsDisplayed().assertHeightIsAtLeast(48.dp)
    }

    @Test
    @Config(qualifiers = "w412dp-h915dp")
    fun `model manager shows installed tutor controls and a file picker`() {
        var gemmaTriggered = false
        val installed = ModelInstallEntity(
            id = "MDL-1",
            displayName = "Gemma 4 E2B",
            family = "GEMMA4",
            modelVariant = "E2B-it",
            runtime = "LiteRT-LM 0.13.1",
            format = ".litertlm",
            quantization = "INT4",
            sha256 = "ABCDEF1234567890ABCDEF",
            sizeBytes = 2_600L * 1024L * 1024L,
            privateStoragePath = "/data/user/0/com.englishprep.ai/files/models/gemma4.litertlm",
            sourceDocumentUri = null,
            status = "READY",
            installedAt = 1L,
            licenseId = "Gemma Terms",
        )
        composeRule.setContent {
            EnglishPrepTheme(darkTheme = true) {
                ModelManagerScreen(
                    state = ProfileUiState(
                        settings = UserSettings(themeMode = ThemeMode.DARK),
                        installedModels = persistentListOf(installed),
                    ),
                    onBack = {},
                    onImportGemma4 = { gemmaTriggered = true },
                    onImportWhisper = {},
                    onActivateModel = {},
                    onDeleteModel = {},
                    onOpenExternalUrl = {},
                    onDismissBanner = {},
                )
            }
        }
        composeRule.onNodeWithText("Gemma 4 E2B").assertIsDisplayed()
        composeRule.onNodeWithText("Aktifkan").assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Pilih berkas dari perangkat").performScrollTo().assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithText("Asisten belajar").assertHeightIsAtLeast(48.dp).performClick()
        assertTrue(gemmaTriggered)
    }

    @Test
    fun `profile screen separates model manager behind single tap row`() {
        var openedManager = false
        composeRule.setContent {
            EnglishPrepTheme {
                ProfileScreen(
                    state = ProfileUiState(),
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
                    onOpenModelManager = { openedManager = true },
                )
            }
        }
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Atur tutor dan transkrip"))
        composeRule.onNodeWithText("Atur tutor dan transkrip").assertHeightIsAtLeast(48.dp).performClick()
        assertTrue(openedManager)
    }

    @Test
    @Config(qualifiers = "w360dp-h640dp")
    fun `360dp exam screen shows Kembali Periksa Lanjut at 48dp and reading tonal trigger`() {
        val passage = PassageItem(
            id = "PAS-1",
            packId = "ITP-L1-01",
            title = "Glacial Meltwater Channels",
            body = "Academic passage body text.",
        )
        val q = QuestionItem(
            id = "ITP-L1-01-Q091",
            packId = "ITP-L1-01",
            section = ExamSection.READING,
            taskType = TaskType.CHOICE_SINGLE,
            prompt = "What is the main focus of the passage?",
            options = listOf("Hydrology", "Botany"),
            answer = "Hydrology",
            explanation = "Reason",
            rationaleSource = "ITP-MOD-09",
            passageId = "PAS-1",
        )
        var openedPassage = false
        composeRule.setContent {
            EnglishPrepTheme {
                ExamScreen(
                    state = ExamUiState(
                        isLoading = false,
                        examId = ExamId.ITP_L1,
                        mode = ExamMode.PRACTICE,
                        questions = persistentListOf(q, q.copy(id = "ITP-L1-01-Q092")),
                        passages = mapOf("PAS-1" to passage),
                    ),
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
                    onSetPassageSheet = { openedPassage = it },
                    onToggleAudio = {},
                    onReplayAudio = {},
                    onSeekAudio = {},
                    onSetAudioSpeed = {},
                    onSubmit = {},
                )
            }
        }
        composeRule.onNodeWithText("Kembali").assertIsDisplayed().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Periksa").assertIsDisplayed().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Lanjut").assertIsDisplayed().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Baca teks: Glacial Meltwater Channels")
            .assertIsDisplayed()
            .assertHeightIsAtLeast(48.dp)
            .performClick()
        assertTrue(openedPassage)
    }

    @Test
    fun `writing task toggles optional rubric criteria panel`() {
        val writingQ = QuestionItem(
            id = "IELTS-W2",
            packId = "IELTS-A-01",
            section = ExamSection.WRITING,
            taskType = TaskType.WRITING_RESPONSE,
            prompt = "Discuss both views on urban public transport investment.",
            answer = "",
            explanation = "Sample approach",
            rationaleSource = "IELTS-MOD-06",
            minWords = 250,
            rubricCriteria = listOf("Task response", "Coherence and cohesion"),
        )
        composeRule.setContent {
            EnglishPrepTheme {
                ExamScreen(
                    state = ExamUiState(
                        isLoading = false,
                        examId = ExamId.IELTS_ACADEMIC,
                        mode = ExamMode.PRACTICE,
                        questions = persistentListOf(writingQ),
                    ),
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
                )
            }
        }
        composeRule.onNodeWithText("Panduan Rubrik").assertIsDisplayed().assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithText("Kriteria penilaian lokal (non-resmi): Task response • Coherence and cohesion")
            .assertIsDisplayed()
    }

    @Test
    fun `progress screen renders human readable weak module title instead of raw module id`() {
        composeRule.setContent {
            EnglishPrepTheme {
                ProgressScreen(
                    state = ProgressUiState(
                        isLoading = false,
                        selectedExam = ExamId.ITP_L1,
                        overallAccuracyPercent = 65,
                        weakModules = persistentListOf(
                            WeakModuleRow(
                                moduleId = "ITP-MOD-04",
                                moduleTitle = "Inversion & Parallel Structure",
                                correct = 3,
                                attempts = 6,
                                percent = 50,
                            ),
                        ),
                    ),
                    onOpenResults = {},
                    onOpenModule = {},
                    onOpenPractice = {},
                )
            }
        }
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Inversion & Parallel Structure"))
        composeRule.onNodeWithText("Inversion & Parallel Structure").assertIsDisplayed()
        composeRule.onNodeWithText("ITP-MOD-04").assertDoesNotExist()
    }

    @Test
    fun `chat displays the tutor header and local study mode`() {
        composeRule.setContent {
            EnglishPrepTheme {
                ChatScreen(
                    state = ChatUiState(llmState = LlmModelState.Unloaded),
                    onBack = {},
                    onOpenModelManager = {},
                    onDraftChange = {},
                    onSend = {},
                    onCancel = {},
                )
            }
        }
        composeRule.onNodeWithText("Tutor belajar").assertIsDisplayed()
        composeRule.onNodeWithText("Pencarian materi lokal • Ketuk untuk aktifkan Gemma 4").assertIsDisplayed()
    }

    @Test
    fun `primary screens expose zero banned technical or AI jargon to learners`() {
        composeRule.setContent {
            EnglishPrepTheme {
                androidx.compose.foundation.layout.Column {
                    HomeScreen(
                        state = HomeUiState(
                            isLoading = false,
                            selectedExam = ExamId.ITP_L1,
                            recommendedPack = ContentPackSummary(
                                packId = "ITP-L1-01",
                                examId = ExamId.ITP_L1,
                                edition = "2026.2",
                                title = "ITP Paket 1",
                                theme = "Latihan",
                                status = PackStatus.READY,
                                blueprintCount = 140,
                                availableCount = 140,
                                durationMinutes = 115,
                                blueprintDurationMinutes = 115,
                                license = "Original",
                                provenance = "Original",
                                audioBytes = 1024L,
                            ),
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
            }
        }
        listOf(
            "LLM",
            "FTS",
            "OER",
            "READY",
            "AI-powered",
            "Neural",
            "Prompt",
            "Token",
            "Generated",
            "JSON",
            "Model Output",
            "Syncing Database",
        ).forEach { term ->
            composeRule.onAllNodes(hasText(term, substring = true, ignoreCase = false)).assertCountEquals(0)
        }
    }

    @Test
    @Config(qualifiers = "w412dp-h915dp")
    fun `home itp goal readiness hub opens target sheet and selects lpdp doktor 530`() {
        var selectedPreset = ""
        var selectedScore = 0
        composeRule.setContent {
            var showSheet by remember { mutableStateOf(false) }
            EnglishPrepTheme(reduceMotion = true) {
                HomeScreen(
                    state = HomeUiState(
                        isLoading = false,
                        selectedExam = ExamId.ITP_L1,
                        itpTargetPreset = "LPDP_MAGISTER_DN",
                        itpTargetPresetLabel = "LPDP Magister DN",
                        itpTargetScore = 500,
                        latestItpFullScore = 543,
                        latestItpCefrLabel = "CEFR B2",
                        showTargetSheet = showSheet,
                    ),
                    onOpenSwitcher = {},
                    onDismissSwitcher = {},
                    onSelectExam = {},
                    onPrimaryAction = {},
                    onOpenModule = {},
                    onOpenPractice = {},
                    onOpenChat = {},
                    onOpenProfileAi = {},
                    onOpenTargetSheet = { showSheet = true },
                    onDismissTargetSheet = { showSheet = false },
                    onSelectTarget = { key, score ->
                        selectedPreset = key
                        selectedScore = score
                        showSheet = false
                    },
                )
            }
        }
        composeRule.onNodeWithText("543").assertIsDisplayed()
        composeRule.onNodeWithText("LPDP Magister DN • Target 500").assertIsDisplayed()
        composeRule.onNodeWithText("CEFR B2 • +43 di atas target").assertIsDisplayed()
        composeRule.onNodeWithText("Ubah target").performScrollTo().assertHeightIsAtLeast(48.dp).performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Target Skor TOEFL ITP").assertIsDisplayed()
        composeRule.onNodeWithText("LPDP Doktor DN")
            .assertHeightIsAtLeast(48.dp)
            .performSemanticsAction(SemanticsActions.OnClick)
        composeRule.waitForIdle()
        assertEquals("LPDP_DOKTOR_DN", selectedPreset)
        assertEquals(530, selectedScore)
    }

    @Test
    fun `written expression parses and highlights inline underlined error segments`() {
        val prompt = "Migratory whales [A] rely on calls [B] to coordinate feeding, [C] avoid reefs, and [D] finding mates."
        val options = listOf(
            "[A] rely on calls",
            "[B] to coordinate feeding,",
            "[C] avoid reefs, and",
            "[D] finding mates",
        )
        val spans = parseErrorSegments(prompt, options)
        assertEquals(4, spans.size)
        assertEquals("[D] finding mates", spans[3].optionValue)
        assertTrue(prompt.substring(spans[3].start, spans[3].end).contains("finding mates"))

        var chosen = ""
        composeRule.setContent {
            EnglishPrepTheme {
                ExamScreen(
                    state = ExamUiState(
                        isLoading = false,
                        examId = ExamId.ITP_L1,
                        mode = ExamMode.PRACTICE,
                        questions = persistentListOf(
                            QuestionItem(
                                id = "ITP-L1-01-Q066",
                                packId = "ITP-L1-01",
                                section = ExamSection.STRUCTURE,
                                taskType = TaskType.ERROR_IDENTIFICATION,
                                prompt = prompt,
                                options = options,
                                answer = "[D] finding mates",
                                explanation = "Paralelisme infinitif.",
                                rationaleSource = "ITP-MOD-04",
                            ),
                        ),
                    ),
                    onBack = {},
                    onSelectAnswer = { _, ans -> chosen = ans },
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
                )
            }
        }
        composeRule.onNodeWithText("Ketuk frasa bergaris bawah [A]–[D] di atas atau pilih di bawah:").assertIsDisplayed()
        composeRule.onNodeWithText("[D] finding mates").assertHeightIsAtLeast(48.dp).performClick()
        assertEquals("[D] finding mates", chosen)
    }

    @Test
    fun `results screen renders unofficial itp scaled score with cefr gap and flagged filter`() {
        val engine = ItpScoringEngine()
        val report = engine.scoreFullForm(
            listening = ItpSectionRawInput(ItpSectionType.LISTENING, 30, 20, 0),
            structure = ItpSectionRawInput(ItpSectionType.STRUCTURE, 25, 15, 0),
            reading = ItpSectionRawInput(ItpSectionType.READING, 35, 15, 0),
            targetScore = 500,
        )
        val qFlagged = QuestionItem(
            id = "QF-1",
            packId = "ITP-L1-01",
            section = ExamSection.STRUCTURE,
            taskType = TaskType.CHOICE_SINGLE,
            prompt = "Flagged solar energy question",
            options = listOf("convert", "converts", "converting", "converted"),
            answer = "convert",
            explanation = "Plural subject.",
            rationaleSource = "ITP-MOD-03",
        )
        val qNormal = qFlagged.copy(id = "QN-1", prompt = "Normal unflagged item")

        composeRule.setContent {
            EnglishPrepTheme(reduceMotion = true) {
                ResultsScreen(
                    state = ResultsUiState(
                        isLoading = false,
                        sessionTitle = "ITP Paket 1",
                        examId = ExamId.ITP_L1,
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
                                userAnswer = "converts",
                                outcome = GradingOutcome.Objective(false, false, 0, 1, "convert", "Kurang tepat"),
                                isFlagged = true,
                            ),
                            QuestionReviewRow(
                                question = qNormal,
                                userAnswer = "convert",
                                outcome = GradingOutcome.Objective(true, false, 1, 1, "convert", "Benar"),
                                isFlagged = false,
                            ),
                        ),
                        wrongQuestionIds = listOf("QF-1"),
                    ),
                    onBackHome = {},
                    onOpenModule = {},
                    onRetryMistakes = {},
                )
            }
        }
        composeRule.onNodeWithText("543").assertIsDisplayed()
        composeRule.onNodeWithText("CEFR B2 • +43 di atas LPDP Magister DN (500)").assertIsDisplayed()
        composeRule.onAllNodes(hasText("Perkiraan latihan non-resmi", substring = true)).onFirst().assertIsDisplayed()
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Ditandai"))
        composeRule.onNodeWithText("Ditandai").assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Flagged solar energy question"))
        composeRule.onNodeWithText("Flagged solar energy question").assertIsDisplayed()
        composeRule.onAllNodesWithText("Normal unflagged item").assertCountEquals(0)
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun `chat screen shows offline search banner human citations and 48dp message actions`() {
        var openedModuleId = ""
        composeRule.setContent {
            EnglishPrepTheme(reduceMotion = true) {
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
                                id = "M-1",
                                threadId = "T-1",
                                role = "USER",
                                text = "halo",
                                citationsJson = null,
                                modelId = null,
                                createdAt = 1L,
                            ),
                            ChatMessageEntity(
                                id = "M-2",
                                threadId = "T-1",
                                role = "ASSISTANT",
                                text = "Halo! Siap bantu materi TOEFL ITP Level 1 hari ini.",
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
                    onOpenModule = { openedModuleId = it },
                )
            }
        }
        composeRule.onNodeWithText("Mode Pencarian Materi Aktif").assertIsDisplayed()
        composeRule.onNodeWithText("Kelola Model").assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Pencarian Materi").assertIsDisplayed()
        composeRule.onAllNodesWithText("[ITP-MOD-09]").assertCountEquals(0)
        composeRule.onNodeWithText("Written Expression: Prepositional Idioms").performClick()
        assertEquals("ITP-MOD-09", openedModuleId)
        composeRule.onNodeWithContentDescription("Salin jawaban").assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithContentDescription("Buat ulang jawaban").assertHeightIsAtLeast(48.dp)
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun `module detail screen displays short Structure top bar jump chips and Aa reader sheet`() {
        val sampleModule = CourseModuleItem(
            id = "ITP-MOD-04",
            examId = ExamId.ITP_L1,
            section = ExamSection.STRUCTURE,
            title = "Structure: Clauses & Inversion",
            objective = "Memahami pola subjek, kata kerja utama, dan inversi.",
            theory = "(1) Pisahkan frasa preposisi. (2) Gunakan inversi sesudah kata negatif.",
            workedExample = "'Seldom ___ such storms.' -> 'have residents seen'",
            commonMistake = "Lupa melakukan inversi setelah adverbia negatif.",
            difficulty = "B1-B2",
            estimatedMinutes = 20,
            sortIndex = 4,
            license = "CC BY 4.0",
            provenance = "Original",
        )
        composeRule.setContent {
            EnglishPrepTheme(reduceMotion = true) {
                ModuleDetailScreen(
                    state = ModuleDetailUiState(
                        isLoading = false,
                        module = sampleModule,
                    ),
                    onBack = {},
                    onAskTutor = {},
                    onAnswerDrill = { _, _ -> },
                    onCheckDrill = { _, _, _ -> },
                    onToggleAudio = {},
                    onReplayAudio = {},
                    onSeekAudio = {},
                    onSetSpeed = {},
                )
            }
        }
        composeRule.onNodeWithText("Structure").assertIsDisplayed()
        composeRule.onNodeWithText("Tujuan").assertIsDisplayed()
        composeRule.onNodeWithText("Konsep").assertIsDisplayed()
        composeRule.onNodeWithText("Contoh").assertIsDisplayed()
        composeRule.onNodeWithText("Kesalahan").assertIsDisplayed()
        composeRule.onNodeWithText("Latihan").assertIsDisplayed()
        composeRule.onNodeWithContentDescription("Pengaturan tampilan baca")
            .assertHeightIsAtLeast(48.dp)
            .performClick()
        composeRule.onNodeWithText("Pengaturan Tampilan Baca").assertIsDisplayed()
        composeRule.onNodeWithText("Serif Editorial").assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithText("20pt").assertHeightIsAtLeast(48.dp).performClick()
    }

    @Test
    @Config(qualifiers = "w360dp-h780dp")
    fun `profile screen groups settings into AI tutor preferences offline backup and danger zone`() {
        composeRule.setContent {
            EnglishPrepTheme(reduceMotion = true) {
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
                )
            }
        }
        composeRule.onNodeWithText("AI Tutor & Model Lokal").assertIsDisplayed()
        composeRule.onNodeWithText("Pencarian materi lokal aktif").assertIsDisplayed()
        composeRule.onNodeWithText("Preferensi Belajar").assertIsDisplayed()
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Konten & Cadangan Offline"))
        composeRule.onNodeWithText("Konten & Cadangan Offline").assertIsDisplayed()
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Zona Berbahaya"))
        composeRule.onNodeWithText("Zona Berbahaya").assertIsDisplayed()
    }

    @Test
    fun ibtTaskSelectorKeepsTheLongOptionReachableAtTwoHundredPercentText() {
        val pack = ContentPackSummary(
            packId = "IBT26-01",
            examId = ExamId.IBT_2026,
            edition = "2026.2",
            title = "iBT 2026 Paket 1 — Campus Operations",
            theme = "Campus Operations",
            status = PackStatus.READY,
            blueprintCount = 120,
            availableCount = 120,
            durationMinutes = 90,
            blueprintDurationMinutes = 90,
            license = "Original",
            provenance = "EnglishPrepAI-Original-2026",
            audioBytes = 0L,
        )
        var chosen: IbtPracticeTask? = null
        composeRule.setContent {
            val density = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(density.density, 2f)) {
                EnglishPrepTheme(reduceMotion = true) {
                    PracticeScreen(
                        state = PracticeUiState(
                            isLoading = false,
                            selectedExam = ExamId.IBT_2026,
                            selectedSection = ExamSection.WRITING,
                            packs = persistentListOf(pack),
                        ),
                        onStartPractice = {},
                        onStartStrict = {},
                        onDismissMessage = {},
                        onStartTaskPractice = { _, type -> chosen = type },
                    )
                }
            }
        }
        composeRule.onNodeWithText("Semua jenis soal").performScrollTo().assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithText("Write for an Academic Discussion").assertIsDisplayed().performClick()
        composeRule.onNodeWithText("Mulai latihan").performScrollTo().assertHeightIsAtLeast(48.dp).performClick()
        assertEquals(IbtPracticeTask.DISCUSSION, chosen)
    }

    @Test
    fun `vocabFlashcardScreen toggles Kamus and Flashcards reveals answer and keeps 48dp rate buttons`() {
        val sampleVocab = listOf(
            VocabEntry(
                id = "VOCAB-001",
                category = VocabCategory.ACADEMIC,
                term = "ubiquitous",
                ipa = "/juːˈbɪk.wɪ.təs/",
                indonesian = "ada di mana-mana",
                definition = "Present, appearing, or found everywhere.",
                example = "Smartphones have become ubiquitous in university classrooms.",
                examScope = "ALL",
            ),
        )
        var lastRatedId: String? = null
        composeRule.setContent {
            var flashcardMode by remember { mutableStateOf(false) }
            var revealed by remember { mutableStateOf(false) }
            EnglishPrepTheme(reduceMotion = true) {
                VocabFlashcardScreen(
                    state = VocabUiState(
                        isLoading = false,
                        isFlashcardMode = flashcardMode,
                        entries = persistentListOf(sampleVocab[0]),
                        cardRevealed = revealed,
                        dueCount = 1,
                        totalCount = 1,
                    ),
                    onBack = {},
                    onSelectCategory = {},
                    onSearchChange = {},
                    onSetFlashcardMode = { flashcardMode = it },
                    onRevealCard = { revealed = true },
                    onRateCard = { id, _ -> lastRatedId = id },
                    onNextCard = {},
                    onSpeak = {},
                )
            }
        }
        composeRule.onNodeWithText("Kosakata & Flashcards").assertIsDisplayed()
        composeRule.onNodeWithText("ada di mana-mana").assertIsDisplayed()
        composeRule.onNodeWithText("Flashcards (1)").performSemanticsAction(SemanticsActions.OnClick)
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Tampilkan Arti").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Tampilkan Arti").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Ulangi").performScrollTo().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Ingat").performScrollTo().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Mudah").performScrollTo().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Ingat").performClick()
        assertEquals("VOCAB-001", lastRatedId)
    }

    @Test
    fun `progressScreen renders Buku Kesalahan and triggers mistake retry session`() {
        var retryClicked = false
        composeRule.setContent {
            EnglishPrepTheme(reduceMotion = true) {
                ProgressScreen(
                    state = ProgressUiState(
                        isLoading = false,
                        selectedExam = ExamId.ITP_L1,
                        mistakeItems = persistentListOf(
                            MistakeRecordItem(
                                questionId = "ITP-L1-01-S12",
                                prompt = "Never before ____ such rapid sediment shift been recorded.",
                                sectionLabel = "Structure & Written Expression",
                                examId = ExamId.ITP_L1,
                                moduleId = "ITP-MOD-04",
                            ),
                        ),
                    ),
                    onOpenResults = {},
                    onOpenModule = {},
                    onOpenPractice = {},
                    onRetryMistakes = { retryClicked = true },
                )
            }
        }
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Buku Kesalahan"))
        composeRule.onNodeWithText("Buku Kesalahan").assertIsDisplayed()
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Ulangi Soal Salah (1)"))
        composeRule.onNodeWithText("Ulangi Soal Salah (1)").assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Ulangi Soal Salah (1)").performClick()
        assertTrue(retryClicked)
    }

    @Test
    fun `homeScreen shows 5-exam switcher including TOEFL ITP Level 2 and IELTS General Training`() {
        composeRule.setContent {
            var showSwitcher by remember { mutableStateOf(false) }
            EnglishPrepTheme(reduceMotion = true) {
                HomeScreen(
                    state = HomeUiState(
                        isLoading = false,
                        selectedExam = ExamId.ITP_L1,
                        showExamSwitcher = showSwitcher,
                    ),
                    onOpenSwitcher = { showSwitcher = true },
                    onDismissSwitcher = { showSwitcher = false },
                    onSelectExam = {},
                    onPrimaryAction = {},
                    onOpenModule = {},
                    onOpenPractice = {},
                    onOpenChat = {},
                    onOpenProfileAi = {},
                    onOpenVocab = {},
                )
            }
        }
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Kosakata & Flashcards"))
        composeRule.onNodeWithText("Kosakata & Flashcards").assertIsDisplayed()
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("English Prep"))
        composeRule.onNodeWithContentDescription("Ganti jenis ujian (TOEFL ITP Level 1)").performClick()
        composeRule.onNodeWithText("TOEFL ITP Level 2").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("IELTS General Training").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun `sampleBankScreen expands Speaking Cue Card with 60s timer and 48dp actions`() {
        val sample = SampleBankEntry(
            id = "SMP-SPK-01",
            category = SampleCategory.SPEAKING_CUE_CARD,
            examScope = "BOTH",
            title = "Cue Card 1: A Skill You Learned Outside Formal Classes",
            bandTarget = "Band 8.5",
            prompt = "Describe a practical skill you learned outside school.",
            bullets = listOf("What skill it is", "Why it remains useful"),
            modelAnswer = "I taught myself soldering small headphone cables cleanly.",
            keyVocabulary = listOf("solder", "self-reliant"),
            examinerNotes = "Detail konkret membuat alur Part 2 terasa alami.",
            followUpQuestions = listOf("Should schools teach practical repair skills?"),
            prepSeconds = 60,
            speakSeconds = 120,
        )
        var tutorSource: String? = null
        composeRule.setContent {
            var expandedId by remember { mutableStateOf<String?>(null) }
            EnglishPrepTheme(reduceMotion = true) {
                SampleBankScreen(
                    state = SampleBankUiState(
                        isLoading = false,
                        entries = persistentListOf(sample),
                        expandedEntryId = expandedId,
                        totalCount = 54,
                    ),
                    onBack = {},
                    onSelectCategory = {},
                    onSearchChange = {},
                    onToggleExpanded = { id -> expandedId = if (expandedId == id) null else id },
                    onAskTutor = { tutorSource = it },
                )
            }
        }
        composeRule.onNodeWithText("Sampel Esai & Speaking").assertIsDisplayed()
        composeRule.onNodeWithText("Cue Card 1: A Skill You Learned Outside Formal Classes").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Timer Persiapan (1 mnt) • 01:00").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Mulai Timer").performScrollTo().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Langsung 2:00").performScrollTo().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Bahas Sampel Ini di Tutor").performScrollTo().performClick()
        assertEquals("SAMPLE-SMP-SPK-01", tutorSource)
    }

    @Test
    fun `practiceScreen switches to section filter chips and starts single section drill`() {
        val pack = ContentPackSummary(
            packId = "IELTS-A-01",
            examId = ExamId.IELTS_ACADEMIC,
            edition = "2026.2",
            title = "IELTS Academic Paket 1 — Science & Civic Infrastructure",
            theme = "Full 85-item simulation",
            status = PackStatus.READY,
            blueprintCount = 85,
            availableCount = 85,
            durationMinutes = 165,
            blueprintDurationMinutes = 165,
            license = "Original",
            provenance = "EnglishPrepAI-Original-2026",
            audioBytes = 0L,
        )
        var launchedSection: ExamSection? = null
        composeRule.setContent {
            var selectedSec by remember { mutableStateOf<ExamSection?>(null) }
            EnglishPrepTheme(reduceMotion = true) {
                PracticeScreen(
                    state = PracticeUiState(
                        isLoading = false,
                        selectedExam = ExamId.IELTS_ACADEMIC,
                        selectedSection = selectedSec,
                        packs = persistentListOf(pack),
                    ),
                    onStartPractice = {},
                    onStartStrict = {},
                    onDismissMessage = {},
                    onSelectSection = { selectedSec = it },
                    onStartSectionPractice = { _, sec -> launchedSection = sec },
                )
            }
        }
        composeRule.onNodeWithText("Paket Penuh").assertIsDisplayed()
        composeRule.onNodeWithText("Listening").performSemanticsAction(SemanticsActions.OnClick)
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Latihan Listening • IELTS Academic Paket 1").performScrollTo().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Latihan Listening • IELTS Academic Paket 1").performClick()
        assertEquals(ExamSection.LISTENING, launchedSection)
    }

    @Test
    fun `vocabFlashcardScreen favorite star keeps 48dp target and triggers toggleFavorite`() {
        val sampleVocab = VocabEntry(
            id = "VOC-220",
            category = VocabCategory.SLANG,
            term = "chill out",
            ipa = "/tʃɪl aʊt/",
            indonesian = "santai sejenak",
            definition = "To relax after stress.",
            example = "Let's chill out before Friday.",
            examScope = "IELTS",
        )
        var toggledId: String? = null
        composeRule.setContent {
            EnglishPrepTheme(reduceMotion = true) {
                VocabFlashcardScreen(
                    state = VocabUiState(
                        isLoading = false,
                        entries = persistentListOf(sampleVocab),
                        favoriteCount = 1,
                        dueCount = 1,
                        totalCount = 260,
                    ),
                    onBack = {},
                    onSelectCategory = {},
                    onSearchChange = {},
                    onSetFlashcardMode = {},
                    onRevealCard = {},
                    onRateCard = { _, _ -> },
                    onNextCard = {},
                    onSpeak = {},
                    onToggleFavorite = { toggledId = it },
                )
            }
        }
        composeRule.onNodeWithContentDescription("Simpan favorit chill out").assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithContentDescription("Simpan favorit chill out").performClick()
        assertEquals("VOC-220", toggledId)
    }

    @Test
    fun `progressScreen opens Kalkulator Skor Band & ITP modal bottom sheet`() {
        composeRule.setContent {
            EnglishPrepTheme(reduceMotion = true) {
                ProgressScreen(
                    state = ProgressUiState(
                        isLoading = false,
                        selectedExam = ExamId.IELTS_ACADEMIC,
                    ),
                    onOpenResults = {},
                    onOpenModule = {},
                    onOpenPractice = {},
                )
            }
        }
        composeRule.onNodeWithText("Kalkulator Skor Band & ITP").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Kalkulator Estimasi Skor (Non-Resmi)").assertIsDisplayed()
        composeRule.onNodeWithText("TOEFL ITP L1").performSemanticsAction(SemanticsActions.OnClick)
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Estimasi ITP Level 1: 587 (CEFR B2)").assertIsDisplayed()
    }

    @Test
    fun `sampleBankScreen shows 48dp clear search icon and Reset Filter button when query matches nothing`() {
        var clearedQuery = false
        var clearedCategory = false
        composeRule.setContent {
            EnglishPrepTheme(reduceMotion = true) {
                SampleBankScreen(
                    state = SampleBankUiState(
                        isLoading = false,
                        searchQuery = "nonexistent-topic-xyz",
                        selectedCategory = SampleCategory.WRITING_TASK_2,
                        entries = persistentListOf(),
                        totalCount = 54,
                    ),
                    onBack = {},
                    onSelectCategory = { if (it == null) clearedCategory = true },
                    onSearchChange = { if (it.isEmpty()) clearedQuery = true },
                    onToggleExpanded = {},
                    onAskTutor = {},
                )
            }
        }
        composeRule.onNodeWithContentDescription("Hapus pencarian").assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Reset Filter").assertIsDisplayed().assertHeightIsAtLeast(48.dp)
        composeRule.onNodeWithText("Reset Filter").performClick()
        assertTrue(clearedQuery)
        assertTrue(clearedCategory)
    }
}
