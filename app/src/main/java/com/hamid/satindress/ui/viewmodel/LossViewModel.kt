package com.hamid.satindress.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hamid.satindress.data.DataRepository
import com.hamid.satindress.data.entities.LossRecord
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LossViewModel @Inject constructor(
    private val repository: DataRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LossUiState())
    val uiState: StateFlow<LossUiState> = _uiState.asStateFlow()

    val allLosses: StateFlow<List<LossRecord>> = repository.getAllLosses()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun getLossesByCreatedSet(createdSetId: Long): Flow<List<LossRecord>> {
        return repository.getLossesByCreatedSet(createdSetId)
    }

    fun addLoss(loss: LossRecord) {
        viewModelScope.launch {
            try {
                repository.insertLoss(loss)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to add loss record"
                )
            }
        }
    }

    fun updateLoss(loss: LossRecord) {
        viewModelScope.launch {
            try {
                repository.updateLoss(loss)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to update loss record"
                )
            }
        }
    }

    fun deleteLoss(loss: LossRecord) {
        viewModelScope.launch {
            try {
                repository.deleteLoss(loss)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to delete loss record"
                )
            }
        }
    }

    suspend fun getTotalLossSetsForCreatedSet(createdSetId: Long): Int {
        return repository.getTotalLossSetsForCreatedSet(createdSetId) ?: 0
    }

    suspend fun getTotalLossMetersForCreatedSet(createdSetId: Long): Double {
        return repository.getTotalLossMetersForCreatedSet(createdSetId) ?: 0.0
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class LossUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

