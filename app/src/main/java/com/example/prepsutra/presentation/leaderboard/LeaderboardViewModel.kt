package com.example.prepsutra.presentation.leaderboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prepsutra.domain.model.Leaderboard
import com.example.prepsutra.domain.model.LeaderboardEntry
import com.example.prepsutra.domain.repository.LeaderboardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LeaderboardUiState(
    val leaderboardEntries: List<LeaderboardEntryData> = emptyList(),
    val userRank: UserRankData? = null,
    val leaderboardTypes: List<String> = listOf("Overall", "Quiz", "Mock Test", "Study Time", "Streak"),
    val leaderboardPeriods: List<String> = listOf("Daily", "Weekly", "Monthly", "All Time"),
    val selectedTypeIndex: Int = 0,
    val selectedPeriodIndex: Int = 3, // All Time by default
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class LeaderboardViewModel @Inject constructor(
    private val leaderboardRepository: LeaderboardRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LeaderboardUiState())
    val uiState: StateFlow<LeaderboardUiState> = _uiState.asStateFlow()

    fun loadLeaderboard() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val type = _uiState.value.leaderboardTypes[_uiState.value.selectedTypeIndex]
                val period = _uiState.value.leaderboardPeriods[_uiState.value.selectedPeriodIndex]
                
                leaderboardRepository.getLeaderboard(type, period).collect { leaderboard ->
                    val entries = leaderboard.entries.map { it.toLeaderboardEntryData() }
                    val userRank = leaderboard.userRank?.let { rank ->
                        UserRankData(
                            rank = rank,
                            points = entries.find { it.isCurrentUser }?.points ?: 0,
                            streak = entries.find { it.isCurrentUser }?.streak ?: 0
                        )
                    }
                    
                    _uiState.value = _uiState.value.copy(
                        leaderboardEntries = entries,
                        userRank = userRank,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load leaderboard"
                )
            }
        }
    }

    fun selectType(index: Int) {
        _uiState.value = _uiState.value.copy(selectedTypeIndex = index)
        loadLeaderboard()
    }

    fun selectPeriod(index: Int) {
        _uiState.value = _uiState.value.copy(selectedPeriodIndex = index)
        loadLeaderboard()
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

// Extension function to convert domain model to UI data
private fun LeaderboardEntry.toLeaderboardEntryData(): LeaderboardEntryData {
    return LeaderboardEntryData(
        rank = this.rank,
        userId = this.userId,
        userName = this.userName,
        userAvatar = this.userAvatar,
        points = this.points,
        streak = this.streak,
        accuracy = this.accuracy,
        isCurrentUser = this.isCurrentUser
    )
}
