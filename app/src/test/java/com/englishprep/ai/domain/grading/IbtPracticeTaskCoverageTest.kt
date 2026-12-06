package com.englishprep.ai.domain.grading

import com.englishprep.ai.domain.models.IbtPracticeTask
import com.englishprep.ai.domain.models.QuestionItem
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.File

class IbtPracticeTaskCoverageTest {
    @Test
    fun everyBundledPackOffersAllEightFormatsWithoutOverlap() {
        val expectedCounts = listOf(20, 15, 15, 10, 1, 1, 7, 4)
        val parser = Json { ignoreUnknownKeys = true }
        val packs = File("src/main/assets/packs")
        for (index in 1..5) {
            val packId = "IBT26-0$index"
            val root = parser.parseToJsonElement(packs.resolve("$packId.json").readText())
                as kotlinx.serialization.json.JsonObject
            val content = checkNotNull(root["items"]) as kotlinx.serialization.json.JsonArray
            val questions = content.map { entry ->
                val fields = (entry as kotlinx.serialization.json.JsonObject).toMutableMap()
                fields["packId"] = kotlinx.serialization.json.JsonPrimitive(packId)
                parser.decodeFromJsonElement(QuestionItem.serializer(), kotlinx.serialization.json.JsonObject(fields))
            }
            val matches = IbtPracticeTask.entries.map { task -> questions.filter(task::matches) }
            assertEquals(packId, expectedCounts, matches.map(List<QuestionItem>::size))
            assertEquals(packId, matches.flatten().size, matches.flatten().distinctBy(QuestionItem::id).size)
        }
    }
}
