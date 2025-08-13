package com.example.prepsutra.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prepsutra.domain.model.Category
import com.example.prepsutra.domain.model.Resource
import com.example.prepsutra.domain.model.User
import com.example.prepsutra.domain.repository.AuthRepository
import com.example.prepsutra.domain.repository.CategoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DashboardUiState(
    val user: User? = null,
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val totalQuestions: Int = 0,
    val completedQuizzes: Int = 0,
    val currentStreak: Int = 0,
    val totalPoints: Int = 0
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Load user data
                authRepository.getCurrentUser().collect { user ->
                    _uiState.value = _uiState.value.copy(
                        user = user,
                        totalPoints = user?.totalPoints ?: 0,
                        currentStreak = user?.currentStreak ?: 0,
                        completedQuizzes = user?.completedQuizzes ?: 0
                    )
                }
                
                // Load categories
                categoryRepository.getAllCategories().collect { categories ->
                    _uiState.value = _uiState.value.copy(
                        categories = categories,
                        totalQuestions = categories.sumOf { it.questionCount },
                        isLoading = false
                    )
                }
                
                // Sync categories in background
                syncCategories()
                
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load dashboard data"
                )
            }
        }
    }

    private suspend fun syncCategories() {
        when (val result = categoryRepository.syncCategories()) {
            is Resource.Error -> {
                // Silently handle sync errors, user can still use cached data
            }
            is Resource.Success -> {
                // Categories automatically updated via Flow
            }
        }
    }

    fun refreshData() {
        loadDashboardData()
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
