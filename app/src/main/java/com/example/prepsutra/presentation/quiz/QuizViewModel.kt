package com.example.prepsutra.presentation.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prepsutra.domain.model.Question
import com.example.prepsutra.domain.model.Resource
import com.example.prepsutra.domain.repository.QuestionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val questionRepository: QuestionRepository
) : ViewModel() {

    private val _quizState = MutableStateFlow(QuizState())
    val quizState: StateFlow<QuizState> = _quizState.asStateFlow()

    fun loadQuestions(categoryId: String, limit: Int = 10) {
        viewModelScope.launch {
            _quizState.value = _quizState.value.copy(isLoading = true)
            
            when (val result = questionRepository.getRandomQuestions(categoryId, limit)) {
                is Resource.Success -> {
                    _quizState.value = _quizState.value.copy(
                        isLoading = false,
                        questions = result.data ?: emptyList(),
                        currentQuestionIndex = 0,
                        error = null
                    )
                }
                is Resource.Error -> {
                    _quizState.value = _quizState.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
                is Resource.Loading -> {
                    _quizState.value = _quizState.value.copy(isLoading = true)
                }
            }
        }
    }

    fun selectAnswer(answerIndex: Int) {
        _quizState.value = _quizState.value.copy(selectedAnswer = answerIndex)
    }

    fun submitAnswer() {
        val state = _quizState.value
        val currentQuestion = state.questions.getOrNull(state.currentQuestionIndex)
        
        if (currentQuestion != null && state.selectedAnswer != -1) {
            val isCorrect = currentQuestion.correctAnswer == state.selectedAnswer
            val newScore = if (isCorrect) state.score + 1 else state.score
            
            // Submit answer to repository
            viewModelScope.launch {
                questionRepository.submitAnswer(
                    questionId = currentQuestion.id,
                    userAnswer = state.selectedAnswer,
                    timeSpent = System.currentTimeMillis() - state.questionStartTime
                )
            }
            
            if (state.currentQuestionIndex < state.questions.size - 1) {
                // Move to next question
                _quizState.value = state.copy(
                    currentQuestionIndex = state.currentQuestionIndex + 1,
                    selectedAnswer = -1,
                    score = newScore,
                    questionStartTime = System.currentTimeMillis()
                )
            } else {
                // Quiz completed
                _quizState.value = state.copy(
                    score = newScore,
                    isCompleted = true
                )
            }
        }
    }

    fun toggleBookmark() {
        val state = _quizState.value
        val currentQuestion = state.questions.getOrNull(state.currentQuestionIndex)
        
        if (currentQuestion != null) {
            viewModelScope.launch {
                questionRepository.toggleBookmark(currentQuestion.id)
            }
            
            // Update local state
            val updatedQuestions = state.questions.toMutableList()
            updatedQuestions[state.currentQuestionIndex] = currentQuestion.copy(
                isBookmarked = !currentQuestion.isBookmarked
            )
            
            _quizState.value = state.copy(questions = updatedQuestions)
        }
    }

    fun resetQuiz() {
        _quizState.value = QuizState()
    }

    fun retakeQuiz(categoryId: String) {
        resetQuiz()
        loadQuestions(categoryId)
    }
}

data class QuizState(
    val isLoading: Boolean = false,
    val questions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val selectedAnswer: Int = -1,
    val score: Int = 0,
    val isCompleted: Boolean = false,
    val questionStartTime: Long = System.currentTimeMillis(),
    val error: String? = null
)
