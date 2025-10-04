package com.hamid.satindress.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hamid.satindress.data.DataRepository
import com.hamid.satindress.data.dao.ProcessingDao
import com.hamid.satindress.data.entities.ProcessingRecord
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProcessingViewModel @Inject constructor(
    private val repository: DataRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProcessingUiState())
    val uiState: StateFlow<ProcessingUiState> = _uiState.asStateFlow()

    val sutarangProcessing: StateFlow<List<ProcessingRecord>> = repository.getActiveByStage("SUTARANG")
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val bandhaiProcessing: StateFlow<List<ProcessingRecord>> = repository.getActiveByStage("BANDAHI")
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val coloringProcessing: StateFlow<List<ProcessingRecord>> = repository.getActiveByStage("COLORING")
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )


    val completedProcessing: StateFlow<List<ProcessingRecord>> = repository.getCompletedProcessing()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )


    fun startProcessing(record: ProcessingRecord) {
        viewModelScope.launch {
            try {
                repository.insertProcessing(record)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to start processing"
                )
            }
        }
    }

    fun completeProcessing(record: ProcessingRecord) {
        viewModelScope.launch {
            try {
                val updatedRecord = record.copy(
                    status = "COMPLETED",
                    totalAmount = record.qtyReceived * record.costPerSet
                )
                repository.updateProcessing(updatedRecord)
                
                // Create payment record for worker
                // This would need to be implemented in the repository
                // repository.createPaymentForWorker(record)
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to complete processing"
                )
            }
        }
    }

    fun moveToNextStage(record: ProcessingRecord, nextStage: String) {
        viewModelScope.launch {
            try {
                val newRecord = record.copy(
                    stage = nextStage,
                    status = "PROCESSING",
                    startDate = System.currentTimeMillis(),
                    endDate = null,
                    cycleDays = null
                )
                repository.insertProcessing(newRecord)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to move to next stage"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class ProcessingUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)