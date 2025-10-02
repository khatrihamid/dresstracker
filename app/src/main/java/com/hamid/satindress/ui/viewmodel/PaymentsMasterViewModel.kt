package com.hamid.satindress.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hamid.satindress.data.DataRepository
import com.hamid.satindress.data.entities.Payment
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PaymentsMasterViewModel @Inject constructor(
    private val repository: DataRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PaymentsMasterUiState())
    val uiState: StateFlow<PaymentsMasterUiState> = _uiState.asStateFlow()

    val allPayments: StateFlow<List<Payment>> = repository.getAllPayments()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val workerPayments: StateFlow<List<Payment>> = repository.getPaymentsByPartyType("WORKER")
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val supplierPayments: StateFlow<List<Payment>> = repository.getPaymentsByPartyType("SUPPLIER")
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun getPaymentsForWorker(workerName: String): Flow<List<Payment>> {
        return repository.getPaymentsForWorker(workerName)
    }

    fun getDistinctWorkerNames(): Flow<List<String>> {
        return flow {
            emit(repository.getDistinctPartyNames("WORKER"))
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun addPayment(payment: Payment) {
        viewModelScope.launch {
            try {
                repository.insertPayment(payment)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to add payment"
                )
            }
        }
    }

    fun updatePayment(payment: Payment) {
        viewModelScope.launch {
            try {
                repository.updatePayment(payment)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to update payment"
                )
            }
        }
    }

    fun deletePayment(payment: Payment) {
        viewModelScope.launch {
            try {
                repository.deletePayment(payment)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to delete payment"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class PaymentsMasterUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

