package com.example.prepsutra.presentation.pyq

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prepsutra.domain.model.PreviousYearQuestion
import com.example.prepsutra.domain.model.PYQAnalytics
import com.example.prepsutra.domain.repository.PYQRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PYQUiState(
    val pyqQuestions: List<PYQQuestionData> = emptyList(),
    val analytics: PYQAnalyticsData? = null,
    val filters: List<String> = listOf("All", "By Subject", "By Year", "By Exam", "Bookmarked", "Attempted"),
    val selectedFilterIndex: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class PYQViewModel @Inject constructor(
    private val pyqRepository: PYQRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PYQUiState())
    val uiState: StateFlow<PYQUiState> = _uiState.asStateFlow()

    fun loadPYQs() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Load analytics first
                pyqRepository.getPYQAnalytics("current_user_id").collect { analytics ->
                    _uiState.value = _uiState.value.copy(
                        analytics = analytics?.toPYQAnalyticsData()
                    )
                }
                
                // Load questions based on selected filter
                val questionsFlow = when (_uiState.value.selectedFilterIndex) {
                    0 -> pyqRepository.getAllPYQs()
                    4 -> pyqRepository.getBookmarkedPYQs()
                    5 -> pyqRepository.getAttemptedPYQs()
                    else -> pyqRepository.getAllPYQs()
                }
                
                questionsFlow.collect { questions ->
                    _uiState.value = _uiState.value.copy(
                        pyqQuestions = questions.map { it.toPYQQuestionData() },
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load PYQs"
                )
            }
        }
    }

    fun selectFilter(index: Int) {
        _uiState.value = _uiState.value.copy(selectedFilterIndex = index)
        loadPYQs()
    }

    fun toggleBookmark(questionId: String) {
        viewModelScope.launch {
            try {
                pyqRepository.toggleBookmark(questionId)
                // Update the UI state
                val updatedQuestions = _uiState.value.pyqQuestions.map { question ->
                    if (question.id == questionId) {
                        question.copy(isBookmarked = !question.isBookmarked)
                    } else {
                        question
                    }
                }
                _uiState.value = _uiState.value.copy(pyqQuestions = updatedQuestions)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to bookmark question"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

// Extension functions to convert domain models to UI data
private fun PYQAnalytics.toPYQAnalyticsData(): PYQAnalyticsData {
    return PYQAnalyticsData(
        totalQuestions = this.totalQuestions,
        attemptedQuestions = this.attemptedQuestions,
        correctAnswers = this.correctAnswers,
        accuracy = this.accuracy
    )
}

private fun PreviousYearQuestion.toPYQQuestionData(): PYQQuestionData {
    return PYQQuestionData(
        id = this.id,
        questionText = this.questionText,
        year = this.year,
        exam = this.exam,
        paper = this.paper,
        subject = this.subject,
        difficulty = this.difficulty,
        marks = this.marks,
        timeToSolve = this.timeToSolve,
        isBookmarked = this.isBookmarked,
        isAttempted = this.isAttempted,
        isCorrect = this.isCorrect
    )
}
