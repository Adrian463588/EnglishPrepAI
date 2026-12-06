package com.englishprep.ai

import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasAnyDescendant
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToKey
import androidx.compose.ui.unit.dp
import androidx.test.espresso.Espresso
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ExamMateJourneyTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test fun licensedReadingPackCanResumeAndSubmitOnDevice() {
        completeReadingPractice(
            exam = "TOEFL ITP Level 1",
            packKey = "QUALITY-ITP_L1-99905-1",
            title = "Going off track",
            correctAnswer = "A conventional high-speed rail",
            recreate = true,
        )
    }

    @Test fun ibtReadingPracticeCanSubmitOnDevice() {
        completeReadingPractice(
            exam = "TOEFL iBT (2026)",
            packKey = "QUALITY-IBT_2026-99922-1",
            title = "Participative Pedagogy for a Literacy of Literacies",
            correctAnswer = "Both Positive and Negative Social Behaviors",
        )
    }

    @Test fun ieltsReadingPracticeCanSubmitOnDevice() {
        completeReadingPractice(
            exam = "IELTS Academic",
            packKey = "QUALITY-IELTS_ACADEMIC-99930-1",
            title = "Open Access: Casualties",
            correctAnswer = "Decreased subscriptions to journals",
        )
    }

    @Test fun accessibilityAndPassageErgonomicsOnDevice() {
        compose.waitUntil(10_000) {
            compose.onAllNodesWithContentDescription("Ganti jenis ujian", substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithContentDescription("Ganti jenis ujian", substring = true)
            .assertIsDisplayed()
            .assertHeightIsAtLeast(48.dp)
        val homeCtaMatcher = hasText("Mulai Latihan") or hasText("Lanjutkan")
        compose.waitUntil(10_000) {
            compose.onAllNodes(homeCtaMatcher).fetchSemanticsNodes().isNotEmpty()
        }
        compose.onAllNodes(homeCtaMatcher).onFirst()
            .assertIsDisplayed()
            .assertHeightIsAtLeast(48.dp)

        if (compose.onAllNodesWithContentDescription("Ganti jenis ujian (TOEFL ITP Level 1)").fetchSemanticsNodes().isEmpty()) {
            compose.onNodeWithContentDescription("Ganti jenis ujian", substring = true).performClick()
            compose.onNodeWithText("TOEFL ITP Level 1").performClick()
        }
        compose.onAllNodesWithText("Latihan").onFirst().performClick()
        val list = compose.onNodeWithTag("practice-packs")
        val packKey = "QUALITY-ITP_L1-99905-1"
        compose.waitUntil(45_000) {
            val semantics = runCatching { list.fetchSemanticsNode().config }.getOrNull()
            semantics?.getOrNull(SemanticsProperties.IndexForKey)?.invoke(packKey)?.let { it >= 0 } == true
        }
        list.performScrollToKey(packKey)
        val pack = hasAnyDescendant(hasText("Going off track"))
        compose.onNode(hasText("Mulai latihan") and hasAnyAncestor(pack and !hasAnyDescendant(hasText("Mulai simulasi"))))
            .assertHeightIsAtLeast(48.dp)
            .performClick()

        compose.waitUntil(10_000) {
            compose.onAllNodesWithText("Soal 1 dari 4").fetchSemanticsNodes().isNotEmpty()
        }
        val passageButton = compose.onNode(hasText("Baca teks:", substring = true))
        passageButton.assertIsDisplayed().assertHeightIsAtLeast(48.dp).performClick()
        compose.waitUntil(10_000) {
            compose.onAllNodes(hasText("magnetic levitation", substring = true, ignoreCase = true))
                .fetchSemanticsNodes().isNotEmpty()
        }
        Espresso.pressBack()
        compose.waitUntil(5_000) {
            compose.onAllNodesWithContentDescription("Daftar nomor soal").fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithContentDescription("Daftar nomor soal")
            .assertIsDisplayed()
            .assertHeightIsAtLeast(48.dp)
            .performClick()
        compose.waitUntil(5_000) {
            compose.onAllNodes(hasText("Daftar soal (", substring = true)).fetchSemanticsNodes().isNotEmpty()
        }
        Espresso.pressBack()
        compose.waitUntil(5_000) {
            compose.onAllNodesWithText("Lanjut").fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText("Lanjut").assertIsDisplayed().assertHeightIsAtLeast(48.dp)
    }

    @Test fun ibtReadingTaskUsesOnlyTheMatchingBundledQuestions() {
        startIbtTask("Reading", "Complete the Words", 20)
        compose.activityRule.scenario.recreate()
        waitForText("Soal 1 dari 20")
    }

    @Test fun ibtSpeakingTaskOpensRealAudioPrompts() {
        startIbtTask("Speaking", "Listen and Repeat", 7)
        compose.onAllNodesWithText("Listen and Repeat", substring = true).onFirst().assertIsDisplayed()
    }

    @Test fun ibtWritingTaskOpensTheSentenceBuilder() {
        startIbtTask("Writing", "Build a Sentence", 10)
        compose.onAllNodesWithText("Build a Sentence", substring = true).onFirst().assertIsDisplayed()
    }

    private fun startIbtTask(section: String, task: String, count: Int) {
        val exam = "TOEFL iBT (2026)"
        compose.waitUntil(10_000) {
            compose.onAllNodesWithContentDescription("Ganti jenis ujian", substring = true).fetchSemanticsNodes().isNotEmpty()
        }
        if (compose.onAllNodesWithContentDescription("Ganti jenis ujian ($exam)").fetchSemanticsNodes().isEmpty()) {
            compose.onNodeWithContentDescription("Ganti jenis ujian", substring = true).performClick()
            compose.onNodeWithText(exam).performClick()
        }
        compose.onAllNodesWithText("Latihan").onFirst().performClick()
        compose.onNodeWithTag("practice-sections").performScrollToKey(section.uppercase())
        compose.onNodeWithText(section).performClick()
        compose.onNodeWithText("Semua jenis soal").assertHeightIsAtLeast(48.dp).performClick()
        compose.onNodeWithText(task).performClick()
        compose.onNodeWithTag("practice-packs").performScrollToKey("sec_IBT26-01")
        compose.onAllNodesWithText("Mulai latihan").onFirst().performClick()
        waitForText("Soal 1 dari $count")
    }

    private fun waitForText(text: String) {
        compose.waitUntil(20_000) {
            compose.onAllNodesWithText(text).fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText(text).assertIsDisplayed()
    }

    private fun completeReadingPractice(
        exam: String,
        packKey: String,
        title: String,
        correctAnswer: String,
        recreate: Boolean = false,
    ) {
        compose.waitUntil(10_000) {
            compose.onAllNodesWithContentDescription("Ganti jenis ujian", substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        }
        if (compose.onAllNodesWithContentDescription("Ganti jenis ujian ($exam)").fetchSemanticsNodes().isEmpty()) {
            compose.onNodeWithContentDescription("Ganti jenis ujian", substring = true).performClick()
            compose.onNodeWithText(exam).performClick()
        }
        compose.onAllNodesWithText("Latihan").onFirst().performClick()
        val list = compose.onNodeWithTag("practice-packs")
        compose.waitUntil(45_000) {
            val semantics = runCatching { list.fetchSemanticsNode().config }.getOrNull()
            semantics?.getOrNull(SemanticsProperties.IndexForKey)?.invoke(packKey)?.let { it >= 0 } == true
        }
        list.performScrollToKey(packKey)
        val pack = hasAnyDescendant(hasText(title))
        compose.onNode(hasText("Mulai latihan") and hasAnyAncestor(pack and !hasAnyDescendant(hasText("Mulai simulasi"))))
            .performClick()
        compose.waitUntil(10_000) {
            compose.onAllNodesWithText(correctAnswer).fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText(correctAnswer).performClick()
        compose.onNodeWithText("Lanjut").performClick()
        if (recreate) compose.activityRule.scenario.recreate()
        compose.waitUntil(10_000) {
            compose.onAllNodesWithText("Soal 2 dari 4").fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText("Soal 2 dari 4").assertIsDisplayed()
        compose.onNodeWithText("Lanjut").performClick()
        compose.onNodeWithText("Lanjut").performClick()
        compose.onNodeWithText("Selesai").performClick()
        compose.onNodeWithText("Kumpulkan Sekarang").performClick()
        compose.waitUntil(10_000) {
            compose.onAllNodesWithText("1 dari 4 benar (25%)").fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText("Tinjauan latihan").assertIsDisplayed()
    }
}
