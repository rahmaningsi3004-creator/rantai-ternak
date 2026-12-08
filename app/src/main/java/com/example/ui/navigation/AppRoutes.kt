package com.example.ui.navigation

object AppRoutes {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val GUIDE_OBJECTIVES = "guide_objectives"
    const val MATERIALS = "materials"
    const val CHAPTER_DETAIL = "chapter_detail/{chapterId}"
    const val CONCEPT_MAP = "concept_map"
    const val VIDEOS = "videos"
    const val SIMULATION = "simulation"
    const val CASE_STUDIES = "case_studies"
    const val QUIZ = "quiz"
    const val EVALUATION = "evaluation"
    const val REFLECTION = "reflection"
    const val CERTIFICATE = "certificate"

    fun chapterDetailRoute(chapterId: String): String = "chapter_detail/$chapterId"
}
