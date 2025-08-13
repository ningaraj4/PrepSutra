package com.example.prepsutra.presentation.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prepsutra.domain.model.NewsArticle
import com.example.prepsutra.domain.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject
import java.util.Date

data class NewsUiState(
    val newsArticles: List<NewsArticleData> = emptyList(),
    val categories: List<String> = listOf("All", "Politics", "Economy", "International", "Science", "Environment", "Current Affairs"),
    val selectedCategoryIndex: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class NewsViewModel @Inject constructor(
    private val newsRepository: NewsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(NewsUiState())
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    fun loadNews() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val selectedCategory = if (_uiState.value.selectedCategoryIndex == 0) {
                    null // All categories
                } else {
                    _uiState.value.categories[_uiState.value.selectedCategoryIndex]
                }
                
                newsRepository.getNews(selectedCategory).collect { articles ->
                    _uiState.value = _uiState.value.copy(
                        newsArticles = articles.map { it.toNewsArticleData() },
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load news"
                )
            }
        }
    }

    fun selectCategory(index: Int) {
        _uiState.value = _uiState.value.copy(selectedCategoryIndex = index)
        loadNews()
    }

    fun toggleBookmark(articleId: String) {
        viewModelScope.launch {
            try {
                newsRepository.toggleBookmark(articleId)
                // Update the UI state
                val updatedArticles = _uiState.value.newsArticles.map { article ->
                    if (article.id == articleId) {
                        article.copy(isBookmarked = !article.isBookmarked)
                    } else {
                        article
                    }
                }
                _uiState.value = _uiState.value.copy(newsArticles = updatedArticles)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to bookmark article"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

// Extension function to convert domain model to UI data
private fun NewsArticle.toNewsArticleData(): NewsArticleData {
    return NewsArticleData(
        id = this.id,
        title = this.title,
        aiSummary = this.aiSummary,
        category = this.category,
        source = this.source,
        publishedAt = this.publishedAt,
        imageUrl = this.imageUrl,
        relevanceScore = this.relevanceScore,
        readingTime = this.readingTime,
        upscSubjects = this.upscRelevance.subjects,
        isBookmarked = this.isBookmarked
    )
}
