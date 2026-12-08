package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.LearningHistoryItem
import com.example.data.model.LocalLearningProgress
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.learningDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "rantai_ternak_local_progress"
)

class ProgressDataStore(private val context: Context) {

    private object Keys {
        val COMPLETED_CHAPTERS = stringSetPreferencesKey("completed_chapters")
        val BEST_QUIZ_SCORE = intPreferencesKey("best_quiz_score")
        val LAST_QUIZ_SCORE = intPreferencesKey("last_quiz_score")
        val QUIZ_ATTEMPTS = intPreferencesKey("quiz_attempts")
        val BEST_EVAL_SCORE = intPreferencesKey("best_eval_score")
        val LAST_EVAL_SCORE = intPreferencesKey("last_eval_score")
        val EVAL_ATTEMPTS = intPreferencesKey("eval_attempts")
        val BEST_SIM_SCORE = intPreferencesKey("best_sim_score")
        val SIM_RUNS = intPreferencesKey("sim_runs")
        val COMPLETED_CASES = stringSetPreferencesKey("completed_cases")
        val CASE_NOTES_JSON = stringPreferencesKey("case_notes_json")
        val REFLECTIONS_JSON = stringPreferencesKey("reflections_json")
        val PARTICIPANT_NAME = stringPreferencesKey("participant_name")
        val CUSTOM_VIDEOS_JSON = stringPreferencesKey("custom_videos_json")
        val HISTORY_JSON = stringPreferencesKey("history_json")
    }

    val progressFlow: Flow<LocalLearningProgress> = context.learningDataStore.data.map { prefs ->
        LocalLearningProgress(
            completedChapterIds = prefs[Keys.COMPLETED_CHAPTERS] ?: emptySet(),
            bestQuizScore = prefs[Keys.BEST_QUIZ_SCORE],
            lastQuizScore = prefs[Keys.LAST_QUIZ_SCORE],
            quizAttempts = prefs[Keys.QUIZ_ATTEMPTS] ?: 0,
            bestEvaluationScore = prefs[Keys.BEST_EVAL_SCORE],
            lastEvaluationScore = prefs[Keys.LAST_EVAL_SCORE],
            evaluationAttempts = prefs[Keys.EVAL_ATTEMPTS] ?: 0,
            bestSimulationScore = prefs[Keys.BEST_SIM_SCORE],
            simulationRuns = prefs[Keys.SIM_RUNS] ?: 0,
            completedCaseStudyIds = prefs[Keys.COMPLETED_CASES] ?: emptySet(),
            caseStudyNotes = decodeMap(prefs[Keys.CASE_NOTES_JSON]),
            reflectionAnswers = decodeMap(prefs[Keys.REFLECTIONS_JSON]),
            participantName = prefs[Keys.PARTICIPANT_NAME] ?: "",
            customVideoUrls = decodeMap(prefs[Keys.CUSTOM_VIDEOS_JSON]),
            history = decodeHistory(prefs[Keys.HISTORY_JSON])
        )
    }

    suspend fun toggleChapterCompleted(chapterId: String, chapterTitle: String) {
        context.learningDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_CHAPTERS]?.toMutableSet() ?: mutableSetOf()
            val added = if (current.contains(chapterId)) {
                current.remove(chapterId)
                false
            } else {
                current.add(chapterId)
                true
            }
            prefs[Keys.COMPLETED_CHAPTERS] = current
            if (added) {
                appendHistory(prefs, "Menyelesaikan Materi", chapterTitle)
            }
        }
    }

    suspend fun markChapterCompleted(chapterId: String, chapterTitle: String) {
        context.learningDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_CHAPTERS]?.toMutableSet() ?: mutableSetOf()
            if (current.add(chapterId)) {
                prefs[Keys.COMPLETED_CHAPTERS] = current
                appendHistory(prefs, "Menyelesaikan Materi", chapterTitle)
            }
        }
    }

    suspend fun recordQuizResult(scorePercent: Int, correctCount: Int, totalCount: Int) {
        context.learningDataStore.edit { prefs ->
            val prevBest = prefs[Keys.BEST_QUIZ_SCORE] ?: 0
            prefs[Keys.BEST_QUIZ_SCORE] = maxOf(prevBest, scorePercent)
            prefs[Keys.LAST_QUIZ_SCORE] = scorePercent
            prefs[Keys.QUIZ_ATTEMPTS] = (prefs[Keys.QUIZ_ATTEMPTS] ?: 0) + 1
            appendHistory(prefs, "Kuis Interaktif", "Skor $scorePercent ($correctCount/$totalCount benar)")
        }
    }

    suspend fun recordEvaluationResult(scorePercent: Int, correctCount: Int, totalCount: Int) {
        context.learningDataStore.edit { prefs ->
            val prevBest = prefs[Keys.BEST_EVAL_SCORE] ?: 0
            prefs[Keys.BEST_EVAL_SCORE] = maxOf(prevBest, scorePercent)
            prefs[Keys.LAST_EVAL_SCORE] = scorePercent
            prefs[Keys.EVAL_ATTEMPTS] = (prefs[Keys.EVAL_ATTEMPTS] ?: 0) + 1
            appendHistory(prefs, "Evaluasi Akhir", "Nilai $scorePercent ($correctCount/$totalCount benar)")
        }
    }

    suspend fun recordSimulationResult(efficiencyScore: Int) {
        context.learningDataStore.edit { prefs ->
            val prevBest = prefs[Keys.BEST_SIM_SCORE] ?: 0
            prefs[Keys.BEST_SIM_SCORE] = maxOf(prevBest, efficiencyScore)
            prefs[Keys.SIM_RUNS] = (prefs[Keys.SIM_RUNS] ?: 0) + 1
            appendHistory(prefs, "Simulasi Ayam Pedaging", "Skor efisiensi $efficiencyScore/100")
        }
    }

    suspend fun saveCaseStudyNote(caseId: String, caseTitle: String, note: String) {
        context.learningDataStore.edit { prefs ->
            val map = decodeMap(prefs[Keys.CASE_NOTES_JSON]).toMutableMap()
            map[caseId] = note
            prefs[Keys.CASE_NOTES_JSON] = encodeMap(map)
            val completed = prefs[Keys.COMPLETED_CASES]?.toMutableSet() ?: mutableSetOf()
            if (note.isNotBlank() && completed.add(caseId)) {
                prefs[Keys.COMPLETED_CASES] = completed
                appendHistory(prefs, "Studi Kasus", caseTitle)
            }
        }
    }

    suspend fun saveReflections(answers: Map<String, String>) {
        context.learningDataStore.edit { prefs ->
            prefs[Keys.REFLECTIONS_JSON] = encodeMap(answers)
            appendHistory(prefs, "Refleksi Pembelajaran", "Menyimpan catatan refleksi belajar")
        }
    }

    suspend fun saveParticipantName(name: String) {
        context.learningDataStore.edit { prefs ->
            prefs[Keys.PARTICIPANT_NAME] = name.trim()
        }
    }

    suspend fun updateVideoUrl(videoId: String, newUrl: String) {
        context.learningDataStore.edit { prefs ->
            val map = decodeMap(prefs[Keys.CUSTOM_VIDEOS_JSON]).toMutableMap()
            if (newUrl.isBlank()) {
                map.remove(videoId)
            } else {
                map[videoId] = newUrl.trim()
            }
            prefs[Keys.CUSTOM_VIDEOS_JSON] = encodeMap(map)
        }
    }

    suspend fun resetAllProgress() {
        context.learningDataStore.edit { prefs ->
            prefs.clear()
        }
    }

    private fun appendHistory(
        prefs: androidx.datastore.preferences.core.MutablePreferences,
        label: String,
        detail: String
    ) {
        val list = decodeHistory(prefs[Keys.HISTORY_JSON]).toMutableList()
        list.add(0, LearningHistoryItem(System.currentTimeMillis(), label, detail))
        val trimmed = list.take(15)
        val arr = JSONArray()
        trimmed.forEach { item ->
            arr.put(
                JSONObject().apply {
                    put("ts", item.timestampMillis)
                    put("label", item.activityLabel)
                    put("detail", item.detail)
                }
            )
        }
        prefs[Keys.HISTORY_JSON] = arr.toString()
    }

    private fun decodeMap(json: String?): Map<String, String> {
        if (json.isNullOrBlank()) return emptyMap()
        return try {
            val obj = JSONObject(json)
            buildMap {
                obj.keys().forEach { key ->
                    put(key, obj.optString(key, ""))
                }
            }
        } catch (_: Exception) {
            emptyMap()
        }
    }

    private fun encodeMap(map: Map<String, String>): String {
        val obj = JSONObject()
        map.forEach { (k, v) -> obj.put(k, v) }
        return obj.toString()
    }

    private fun decodeHistory(json: String?): List<LearningHistoryItem> {
        if (json.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONArray(json)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    add(
                        LearningHistoryItem(
                            timestampMillis = obj.optLong("ts", 0L),
                            activityLabel = obj.optString("label", ""),
                            detail = obj.optString("detail", "")
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }
}
