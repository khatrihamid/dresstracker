package com.hamid.satindress.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hamid.satindress.data.DataRepository
import com.hamid.satindress.data.entities.ProcessingRecord
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProcessingViewModel(private val repo: DataRepository) : ViewModel() {

    val activeProcessing: StateFlow<List<ProcessingRecord>> =
        repo.getActiveProcessing()
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun startProcessing(record: ProcessingRecord) {
        viewModelScope.launch {
            repo.insertProcessing(record)
        }
    }

    fun completeProcessing(record: ProcessingRecord) {
        viewModelScope.launch {
            // set endDate, cycleDays based on startDate and current time
            repo.updateProcessing(record)
        }
    }
}
