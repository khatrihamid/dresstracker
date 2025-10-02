package com.hamid.satindress.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hamid.satindress.data.DataRepository
import com.hamid.satindress.data.entities.Sale
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SalesViewModel @Inject constructor(
    private val repository: DataRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SalesUiState())
    val uiState: StateFlow<SalesUiState> = _uiState.asStateFlow()

    val allSales: StateFlow<List<Sale>> = repository.getAllSales()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val pendingSales: StateFlow<List<Sale>> = repository.getSalesByStatus("PENDING")
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun getSalesByCreatedSet(createdSetId: Long): Flow<List<Sale>> {
        return repository.getSalesByCreatedSet(createdSetId)
    }

    fun addSale(sale: Sale) {
        viewModelScope.launch {
            try {
                repository.insertSale(sale)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to add sale"
                )
            }
        }
    }

    fun updateSale(sale: Sale) {
        viewModelScope.launch {
            try {
                repository.updateSale(sale)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to update sale"
                )
            }
        }
    }

    fun deleteSale(sale: Sale) {
        viewModelScope.launch {
            try {
                repository.deleteSale(sale)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to delete sale"
                )
            }
        }
    }

    fun markSaleAsReceived(sale: Sale) {
        val updatedSale = sale.copy(status = "RECEIVED")
        updateSale(updatedSale)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class SalesUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

