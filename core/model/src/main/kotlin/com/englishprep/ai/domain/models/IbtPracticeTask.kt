package com.englishprep.ai.domain.models

enum class IbtPracticeTask(val section: ExamSection, val label: String) {
    COMPLETE_WORDS(ExamSection.READING, "Complete the Words"),
    DAILY_LIFE(ExamSection.READING, "Read in Daily Life"),
    ACADEMIC_PASSAGE(ExamSection.READING, "Read an Academic Passage"),
    BUILD_SENTENCE(ExamSection.WRITING, "Build a Sentence"),
    EMAIL(ExamSection.WRITING, "Write an Email"),
    DISCUSSION(ExamSection.WRITING, "Write for an Academic Discussion"),
    LISTEN_REPEAT(ExamSection.SPEAKING, "Listen and Repeat"),
    INTERVIEW(ExamSection.SPEAKING, "Take an Interview");

    fun matches(question: QuestionItem): Boolean {
        if (question.section != section) return false

        // Legacy bundled packs already carry these format markers in their prompts.
        return when (this) {
            COMPLETE_WORDS -> question.taskType == TaskType.FILL_BLANK
            DAILY_LIFE -> question.passageId != null && question.prompt.startsWith("Read in Daily Life")
            ACADEMIC_PASSAGE -> question.passageId != null && question.prompt.startsWith("Academic Passage ")
            BUILD_SENTENCE -> question.taskType == TaskType.SENTENCE_BUILD
            EMAIL -> question.taskType == TaskType.WRITING_RESPONSE && question.prompt.startsWith("Email — ")
            DISCUSSION -> question.taskType == TaskType.WRITING_RESPONSE && question.prompt.startsWith("Academic Discussion — ")
            LISTEN_REPEAT -> question.taskType == TaskType.LISTEN_REPEAT
            INTERVIEW -> question.taskType == TaskType.SPEAKING_RESPONSE &&
                question.prompt.startsWith("Take an Interview ")
        }
    }
}
