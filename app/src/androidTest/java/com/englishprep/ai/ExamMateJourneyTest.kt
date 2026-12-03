package com.englishprep.ai

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasAnyDescendant
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ExamMateJourneyTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test fun licensedReadingPackCanResumeAndSubmitOnDevice() {
        compose.onAllNodesWithText("Latihan").onFirst().performClick()
        val list = compose.onNodeWithTag("practice-packs")
        compose.waitUntil(45_000) { compose.onAllNodes(hasText("Mulai latihan")).fetchSemanticsNodes().isNotEmpty() }
        list.performScrollToNode(hasText("Going off track"))
        val pack = hasAnyDescendant(hasText("Going off track"))
        compose.onNode(hasText("Mulai latihan") and hasAnyAncestor(pack and !hasAnyDescendant(hasText("Mulai simulasi"))))
            .performClick()
        compose.waitUntil(10_000) {
            compose.onAllNodesWithText("He purchased it online").fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText("He purchased it online").performClick()
        compose.onNodeWithText("Lanjut").performClick()
        compose.activityRule.scenario.recreate()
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
