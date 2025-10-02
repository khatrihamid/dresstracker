package com.hamid.satindress.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hamid.satindress.data.DataRepository
import com.hamid.satindress.data.ProfitCalculator
import com.hamid.satindress.data.entities.ClothBatch
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReportsViewModel @Inject constructor(
    private val repository: DataRepository,
    private val profitCalculator: ProfitCalculator
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReportsUiState())
    val uiState: StateFlow<ReportsUiState> = _uiState.asStateFlow()

    val allBatches: StateFlow<List<ClothBatch>> = repository.getAllBatches()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun getBatchProfitSummary(batchId: Long): Flow<com.hamid.satindress.data.BatchProfitSummary> {
        return profitCalculator.getBatchProfitSummary(batchId)
    }

    suspend fun calculateProfitForCreatedSet(createdSetId: Long): com.hamid.satindress.data.ProfitCalculation? {
        return try {
            profitCalculator.calculateProfitForCreatedSet(createdSetId)
        } catch (e: Exception) {
            _uiState.value = _uiState.value.copy(
                errorMessage = e.message ?: "Failed to calculate profit"
            )
            null
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class ReportsUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

