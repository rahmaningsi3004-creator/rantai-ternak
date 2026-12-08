package com.example.data.model

import androidx.annotation.DrawableRes

data class ChapterSection(
    val heading: String,
    val body: String,
    val bulletPoints: List<String> = emptyList()
)

data class ChapterCheckQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class LearningChapter(
    val id: String,
    val number: Int,
    val title: String,
    val subtitle: String,
    val durationMinutes: Int,
    @DrawableRes val imageRes: Int,
    val starterQuestion: String,
    val sections: List<ChapterSection>,
    val realExampleTitle: String,
    val realExampleBody: String,
    val summaryPoints: List<String>,
    val checkQuestion: ChapterCheckQuestion
)

data class SupplyChainStage(
    val stepNumber: Int,
    val id: String,
    val title: String,
    val shortLabel: String,
    val definition: String,
    val activities: List<String>,
    val actors: List<String>,
    val examples: List<String>,
    val outputs: List<String>,
    val commonProblems: List<String>,
    val solutions: List<String>
)

data class VideoCategoryItem(
    val id: String,
    val category: String,
    val title: String,
    val description: String,
    val durationLabel: String,
    val youtubeUrl: String,
    val channelName: String
)

data class SimulationOption(
    val id: String,
    val title: String,
    val description: String,
    val costScore: Int,      // Higher = lower cost / more cost-efficient (0..100)
    val timeScore: Int,      // Higher = faster/on-time (0..100)
    val qualityScore: Int,   // Higher = better product quality (0..100)
    val riskScore: Int,      // Higher = lower risk / safer (0..100)
    val feedback: String
)

data class SimulationStep(
    val id: String,
    val stepNumber: Int,
    val stageTitle: String,
    val prompt: String,
    val options: List<SimulationOption>
)

data class CaseStudy(
    val id: String,
    val commodity: String,
    val title: String,
    @DrawableRes val imageRes: Int,
    val contextSummary: String,
    val chainFlow: List<String>,
    val problem: String,
    val causes: List<String>,
    val impacts: List<String>,
    val analysisQuestions: List<String>,
    val discussionGuide: String
)

enum class QuestionDifficulty(val label: String) {
    MUDAH("Mudah"),
    SEDANG("Sedang"),
    SULIT("Sulit")
}

data class MultipleChoiceQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val difficulty: QuestionDifficulty = QuestionDifficulty.SEDANG,
    val topicTag: String = ""
)

data class ReflectionPrompt(
    val id: String,
    val question: String,
    val hint: String
)

data class LearningHistoryItem(
    val timestampMillis: Long,
    val activityLabel: String,
    val detail: String
)

data class LocalLearningProgress(
    val completedChapterIds: Set<String> = emptySet(),
    val bestQuizScore: Int? = null,
    val lastQuizScore: Int? = null,
    val quizAttempts: Int = 0,
    val bestEvaluationScore: Int? = null,
    val lastEvaluationScore: Int? = null,
    val evaluationAttempts: Int = 0,
    val bestSimulationScore: Int? = null,
    val simulationRuns: Int = 0,
    val completedCaseStudyIds: Set<String> = emptySet(),
    val caseStudyNotes: Map<String, String> = emptyMap(),
    val reflectionAnswers: Map<String, String> = emptyMap(),
    val participantName: String = "",
    val customVideoUrls: Map<String, String> = emptyMap(),
    val history: List<LearningHistoryItem> = emptyList()
) {
    val chapterProgressFraction: Float
        get() = completedChapterIds.size / 6f

    val overallReadinessPercent: Int
        get() {
            val chapterPts = (completedChapterIds.size.coerceAtMost(6) * 10) // max 60
            val quizPts = if ((bestQuizScore ?: 0) >= 60) 15 else if (quizAttempts > 0) 8 else 0
            val evalPts = if ((bestEvaluationScore ?: 0) >= 70) 15 else if (evaluationAttempts > 0) 8 else 0
            val simPts = if (simulationRuns > 0) 10 else 0
            return (chapterPts + quizPts + evalPts + simPts).coerceIn(0, 100)
        }
}
