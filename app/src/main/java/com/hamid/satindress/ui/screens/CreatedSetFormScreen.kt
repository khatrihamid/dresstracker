package com.hamid.satindress.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.hamid.satindress.data.entities.ClothBatch
import com.hamid.satindress.data.entities.CreatedSet
import com.hamid.satindress.data.entities.SetTemplate
import com.hamid.satindress.ui.viewmodel.PurchaseViewModel
import com.hamid.satindress.ui.viewmodel.TemplateViewModel
import java.text.NumberFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreatedSetFormScreen(
    purchaseViewModel: PurchaseViewModel,
    templateViewModel: TemplateViewModel,
    batch: ClothBatch,
    onNavigateBack: () -> Unit,
    onSaveSuccess: () -> Unit
) {
    val batches by purchaseViewModel.batches.collectAsState()
    val templates by templateViewModel.templates.collectAsState()
    val uiState by templateViewModel.uiState.collectAsState()
    
    var selectedTemplate by remember { mutableStateOf<SetTemplate?>(null) }
    var setsToCreate by remember { mutableStateOf("") }
    var availableMeters by remember { mutableStateOf(0.0) }
    var consumedMeters by remember { mutableStateOf(0.0) }
    var remainingMeters by remember { mutableStateOf(0.0) }
    
    // Filter templates by cloth type
    val compatibleTemplates = templates.filter { it.clothType == batch.clothType }
    
    // Calculate available meters (total purchased - already consumed)
    LaunchedEffect(batch.batchId) {
        // This would need to be implemented in the repository
        // For now, we'll use the total purchased meters
        availableMeters = batch.metersPurchased
    }
    
    // Calculate consumed and remaining meters
    LaunchedEffect(selectedTemplate, setsToCreate) {
        val template = selectedTemplate
        val sets = setsToCreate.toIntOrNull() ?: 0
        
        if (template != null && sets > 0) {
            consumedMeters = template.metersPerSet * sets
            remainingMeters = availableMeters - consumedMeters
        } else {
            consumedMeters = 0.0
            remainingMeters = availableMeters
        }
    }
    
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault())
    
    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let {
            // Handle error - could show snackbar
            templateViewModel.clearError()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Sets from Batch") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Batch Info Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Batch Information",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                    )
                    Text(text = "Supplier: ${batch.supplierName}")
                    Text(text = "Cloth Type: ${batch.clothType}")
                    Text(text = "Available Meters: ${availableMeters}")
                    Text(text = "Rate: ${currencyFormat.format(batch.ratePerMeter)}/m")
                }
            }
            
            // Template Selection
            ExposedDropdownMenuBox(
                expanded = false,
                onExpandedChange = { }
            ) {
                OutlinedTextField(
                    value = selectedTemplate?.name ?: "",
                    onValueChange = { },
                    label = { Text("Select Template") },
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = false) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = false,
                    onDismissRequest = { }
                ) {
                    compatibleTemplates.forEach { template ->
                        DropdownMenuItem(
                            text = { Text(template.name) },
                            onClick = { selectedTemplate = template }
                        )
                    }
                }
            }
            
            // Sets to Create
            OutlinedTextField(
                value = setsToCreate,
                onValueChange = { setsToCreate = it },
                label = { Text("Number of Sets to Create") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
            
            // Calculation Summary
            if (selectedTemplate != null && setsToCreate.isNotBlank()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Calculation Summary",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                        )
                        Text(text = "Template: ${selectedTemplate!!.name}")
                        Text(text = "Meters per Set: ${selectedTemplate!!.metersPerSet}")
                        Text(text = "Sets to Create: $setsToCreate")
                        Text(text = "Total Meters Needed: $consumedMeters")
                        Text(
                            text = "Remaining Meters: $remainingMeters",
                            color = if (remainingMeters < 0) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                        )
                        
                        if (remainingMeters < 0) {
                            Text(
                                text = "⚠️ Not enough meters available!",
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Save Button
            Button(
                onClick = {
                    val template = selectedTemplate
                    val sets = setsToCreate.toIntOrNull() ?: 0
                    
                    if (template != null && sets > 0 && remainingMeters >= 0) {
                        val createdSet = CreatedSet(
                            batchId = batch.batchId,
                            templateId = template.templateId,
                            setsCreated = sets,
                            metersConsumed = consumedMeters,
                            leftoverMetersAfterCreation = remainingMeters,
                            createdDate = System.currentTimeMillis()
                        )
                        
                        // This would need to be implemented in the repository
                        // templateViewModel.createSet(createdSet)
                        onSaveSuccess()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedTemplate != null && 
                        setsToCreate.toIntOrNull() != null && 
                        setsToCreate.toIntOrNull()!! > 0 &&
                        remainingMeters >= 0
            ) {
                Text("Create Sets")
            }
        }
    }
}

