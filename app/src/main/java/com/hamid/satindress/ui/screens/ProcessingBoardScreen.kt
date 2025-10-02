package com.hamid.satindress.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.hamid.satindress.data.entities.ProcessingRecord
import com.hamid.satindress.ui.viewmodel.ProcessingViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProcessingBoardScreen(
    viewModel: ProcessingViewModel = hiltViewModel()
) {
    val sutarangProcessing by viewModel.sutarangProcessing.collectAsState()
    val bandhaiProcessing by viewModel.bandhaiProcessing.collectAsState()
    val coloringProcessing by viewModel.coloringProcessing.collectAsState()
    val completedProcessing by viewModel.completedProcessing.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let {
            // Handle error - could show snackbar
            viewModel.clearError()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Processing Board") }
            )
        }
    ) { paddingValues ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // SUTARANG Column
            ProcessingColumn(
                title = "SUTARANG",
                color = Color(0xFFF59E0B), // Yellow
                processingRecords = sutarangProcessing,
                onRecordClick = { record -> /* Open details dialog */ }
            )
            
            // BANDAHI Column
            ProcessingColumn(
                title = "BANDAHI",
                color = Color(0xFFFB923C), // Orange
                processingRecords = bandhaiProcessing,
                onRecordClick = { record -> /* Open details dialog */ }
            )
            
            // COLORING Column
            ProcessingColumn(
                title = "COLORING",
                color = Color(0xFFEC4899), // Pink
                processingRecords = coloringProcessing,
                onRecordClick = { record -> /* Open details dialog */ }
            )
        }
    }
}

@Composable
fun ProcessingColumn(
    title: String,
    color: Color,
    processingRecords: List<ProcessingRecord>,
    onRecordClick: (ProcessingRecord) -> Unit
) {
    Column(
        modifier = Modifier
            .weight(1f)
            .background(
                color = color.copy(alpha = 0.1f),
                shape = MaterialTheme.shapes.medium
            )
            .padding(8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = color,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        LazyColumn(
            modifier = Modifier.fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(processingRecords) { record ->
                ProcessingCard(
                    record = record,
                    onClick = { onRecordClick(record) }
                )
            }
        }
    }
}

@Composable
fun ProcessingCard(
    record: ProcessingRecord,
    onClick: () -> Unit
) {
    val dateFormat = SimpleDateFormat("dd MMM", Locale.getDefault())
    val daysSinceStart = ((System.currentTimeMillis() - record.startDate) / (1000 * 60 * 60 * 24)).toInt()
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Set ID: ${record.createdSetId}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            
            Text(
                text = "Worker: ${record.workerName}",
                style = MaterialTheme.typography.bodySmall
            )
            
            Text(
                text = "Qty: ${record.qtySent}",
                style = MaterialTheme.typography.bodySmall
            )
            
            Text(
                text = "Days: $daysSinceStart",
                style = MaterialTheme.typography.bodySmall,
                color = if (daysSinceStart > 7) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
            )
            
            Text(
                text = "Started: ${dateFormat.format(Date(record.startDate))}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}



