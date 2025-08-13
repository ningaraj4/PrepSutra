package com.example.prepsutra.presentation.mocktest

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prepsutra.domain.model.MockTest
import com.example.prepsutra.domain.repository.MockTestRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MockTestUiState(
    val mockTests: List<MockTestData> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedCategory: String? = null,
    val selectedDifficulty: String? = null
)

@HiltViewModel
class MockTestViewModel @Inject constructor(
    private val mockTestRepository: MockTestRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MockTestUiState())
    val uiState: StateFlow<MockTestUiState> = _uiState.asStateFlow()

    fun loadMockTests(categoryId: String? = null) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val flow = if (categoryId != null) {
                    mockTestRepository.getMockTestsByCategory(categoryId)
                } else {
                    mockTestRepository.getAllMockTests()
                }
                
                flow.collect { mockTests ->
                    _uiState.value = _uiState.value.copy(
                        mockTests = mockTests.map { it.toMockTestData() },
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load mock tests"
                )
            }
        }
    }

    fun filterByCategory(categoryId: String?) {
        _uiState.value = _uiState.value.copy(selectedCategory = categoryId)
        loadMockTests(categoryId)
    }

    fun filterByDifficulty(difficulty: String?) {
        _uiState.value = _uiState.value.copy(selectedDifficulty = difficulty)
        // Apply difficulty filter to current list
        // Implementation depends on repository capabilities
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

// Extension function to convert domain model to UI data
private fun MockTest.toMockTestData(): MockTestData {
    return MockTestData(
        id = this.id,
        title = this.title,
        description = this.description,
        categoryName = this.categoryName,
        duration = this.duration,
        questionCount = this.questions.size,
        totalMarks = this.totalMarks,
        difficulty = this.difficulty,
        isAttempted = this.isAttempted,
        bestScore = this.bestScore,
        attemptsCount = this.attemptsCount
    )
}
