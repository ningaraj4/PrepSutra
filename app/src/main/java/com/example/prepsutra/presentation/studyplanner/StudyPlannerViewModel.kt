package com.example.prepsutra.presentation.studyplanner

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prepsutra.domain.model.StudyPlan
import com.example.prepsutra.domain.repository.StudyPlanRepository
import com.example.prepsutra.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

data class StudyPlannerUiState(
    val studyPlans: List<StudyPlanData> = emptyList(),
    val activePlan: StudyPlanData? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class StudyPlannerViewModel @Inject constructor(
    private val studyPlanRepository: StudyPlanRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(StudyPlannerUiState())
    val uiState: StateFlow<StudyPlannerUiState> = _uiState.asStateFlow()

    fun loadStudyPlans() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Load all study plans
                studyPlanRepository.getStudyPlansByUser("current_user_id").collect { plans ->
                    val planData = plans.map { it.toStudyPlanData() }
                    val activePlan = planData.find { it.isActive }
                    
                    _uiState.value = _uiState.value.copy(
                        studyPlans = planData, // Fixed: Use planData instead of plans
                        activePlan = activePlan,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load study plans"
                )
            }
        }
    }

    fun activateStudyPlan(planId: String) {
        viewModelScope.launch {
            try {
                // First, deactivate all active plans
                val activePlans = studyPlanRepository.getStudyPlansByUser("current_user_id")
                    .first()
                    .filter { it.isActive }
                
                // Deactivate all active plans
                activePlans.forEach { plan ->
                    studyPlanRepository.updateStudyPlan(plan.copy(isActive = false))
                }
                
                // Then activate the selected plan
                val currentPlan = studyPlanRepository.getStudyPlansByUser("current_user_id")
                    .first()
                    .find { it.id == planId }
                    ?: throw Exception("Study plan not found")
                
                studyPlanRepository.updateStudyPlan(currentPlan.copy(isActive = true))
                loadStudyPlans() // Refresh the list
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to activate study plan"
                )
            }
        }
    }

    fun deleteStudyPlan(planId: String) {
        viewModelScope.launch {
            try {
                when (val result = studyPlanRepository.deleteStudyPlan(planId)) {
                    is Resource.Success -> loadStudyPlans() // Refresh the list
                    is Resource.Error -> _uiState.value = _uiState.value.copy(
                        error = result.message ?: "Failed to delete study plan"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to delete study plan"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

// Extension function to convert domain model to UI data
private fun StudyPlan.toStudyPlanData(): StudyPlanData {
    return StudyPlanData(
        id = this.id,
        title = this.title,
        description = this.description,
        targetExamDate = this.targetExamDate,
        dailyStudyHours = this.dailyStudyHours,
        progress = this.progress,
        isActive = this.isActive,
        subjectCount = this.subjects.size,
        goalCount = this.goals.size,
        totalQuestions = this.totalQuestions,
        currentProgress = (this.progress * 100).toInt(),
        isCompleted = this.progress >= 1.0f,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}
