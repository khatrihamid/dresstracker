package com.hamid.satindress.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hamid.satindress.data.DataRepository
import com.hamid.satindress.data.entities.SetTemplate
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TemplateViewModel @Inject constructor(
    private val repository: DataRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TemplateUiState())
    val uiState: StateFlow<TemplateUiState> = _uiState.asStateFlow()

    val templates: StateFlow<List<SetTemplate>> = repository.getAllTemplates()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addTemplate(template: SetTemplate) {
        viewModelScope.launch {
            try {
                repository.insertTemplate(template)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to add template"
                )
            }
        }
    }

    fun updateTemplate(template: SetTemplate) {
        viewModelScope.launch {
            try {
                repository.updateTemplate(template)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to update template"
                )
            }
        }
    }

    fun deleteTemplate(template: SetTemplate) {
        viewModelScope.launch {
            try {
                repository.deleteTemplate(template)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to delete template"
                )
            }
        }
    }

    fun getTemplatesByClothType(clothType: String): Flow<List<SetTemplate>> {
        return repository.getTemplatesByClothType(clothType)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class TemplateUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

