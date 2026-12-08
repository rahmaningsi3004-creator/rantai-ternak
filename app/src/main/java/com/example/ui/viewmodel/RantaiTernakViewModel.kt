package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.ProgressDataStore
import com.example.data.model.LocalLearningProgress
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RantaiTernakViewModel(application: Application) : AndroidViewModel(application) {

    private val progressDataStore = ProgressDataStore(application.applicationContext)

    val progress: StateFlow<LocalLearningProgress> = progressDataStore.progressFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = LocalLearningProgress()
    )

    fun toggleChapterCompleted(chapterId: String, chapterTitle: String) {
        viewModelScope.launch {
            progressDataStore.toggleChapterCompleted(chapterId, chapterTitle)
        }
    }

    fun markChapterCompleted(chapterId: String, chapterTitle: String) {
        viewModelScope.launch {
            progressDataStore.markChapterCompleted(chapterId, chapterTitle)
        }
    }

    fun recordQuizResult(scorePercent: Int, correctCount: Int, totalCount: Int) {
        viewModelScope.launch {
            progressDataStore.recordQuizResult(scorePercent, correctCount, totalCount)
        }
    }

    fun recordEvaluationResult(scorePercent: Int, correctCount: Int, totalCount: Int) {
        viewModelScope.launch {
            progressDataStore.recordEvaluationResult(scorePercent, correctCount, totalCount)
        }
    }

    fun recordSimulationResult(efficiencyScore: Int) {
        viewModelScope.launch {
            progressDataStore.recordSimulationResult(efficiencyScore)
        }
    }

    fun saveCaseStudyNote(caseId: String, caseTitle: String, note: String) {
        viewModelScope.launch {
            progressDataStore.saveCaseStudyNote(caseId, caseTitle, note)
        }
    }

    fun saveReflections(answers: Map<String, String>) {
        viewModelScope.launch {
            progressDataStore.saveReflections(answers)
        }
    }

    fun saveParticipantName(name: String) {
        viewModelScope.launch {
            progressDataStore.saveParticipantName(name)
        }
    }

    fun updateVideoUrl(videoId: String, newUrl: String) {
        viewModelScope.launch {
            progressDataStore.updateVideoUrl(videoId, newUrl)
        }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            progressDataStore.resetAllProgress()
        }
    }
}
