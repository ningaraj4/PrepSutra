package com.example.prepsutra.presentation.resources

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prepsutra.domain.model.StudyResource
import com.example.prepsutra.domain.repository.ResourceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ResourcesUiState(
    val resources: List<ResourceData> = emptyList(),
    val resourceTypes: List<String> = listOf("All", "PDF", "Video", "Audio", "Document", "Image", "Link"),
    val selectedFilterIndex: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class ResourcesViewModel @Inject constructor(
    private val resourceRepository: ResourceRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ResourcesUiState())
    val uiState: StateFlow<ResourcesUiState> = _uiState.asStateFlow()

    fun loadResources() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val resourcesFlow = if (_uiState.value.selectedFilterIndex == 0) {
                    resourceRepository.getAllResources()
                } else {
                    val type = _uiState.value.resourceTypes[_uiState.value.selectedFilterIndex]
                    resourceRepository.getResourcesByType(type)
                }
                
                resourcesFlow.collect { resources ->
                    _uiState.value = _uiState.value.copy(
                        resources = resources.map { it.toResourceData() },
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load resources"
                )
            }
        }
    }

    fun selectFilter(index: Int) {
        _uiState.value = _uiState.value.copy(selectedFilterIndex = index)
        loadResources()
    }

    fun toggleBookmark(resourceId: String) {
        viewModelScope.launch {
            try {
                resourceRepository.toggleBookmark(resourceId)
                // Update the UI state
                val updatedResources = _uiState.value.resources.map { resource ->
                    if (resource.id == resourceId) {
                        resource.copy(isBookmarked = !resource.isBookmarked)
                    } else {
                        resource
                    }
                }
                _uiState.value = _uiState.value.copy(resources = updatedResources)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to bookmark resource"
                )
            }
        }
    }

    fun downloadResource(resourceId: String) {
        viewModelScope.launch {
            try {
                resourceRepository.downloadResource(resourceId)
                // Update the UI state
                val updatedResources = _uiState.value.resources.map { resource ->
                    if (resource.id == resourceId) {
                        resource.copy(isDownloaded = true)
                    } else {
                        resource
                    }
                }
                _uiState.value = _uiState.value.copy(resources = updatedResources)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to download resource"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

// Extension function to convert domain model to UI data
private fun StudyResource.toResourceData(): ResourceData {
    return ResourceData(
        id = this.id,
        title = this.title,
        description = this.description,
        type = this.type.name,
        categoryName = this.categoryName,
        uploaderName = this.uploaderName,
        fileSize = this.fileSize,
        downloadCount = this.downloadCount,
        rating = this.rating,
        isBookmarked = this.isBookmarked,
        isDownloaded = this.isDownloaded
    )
}
