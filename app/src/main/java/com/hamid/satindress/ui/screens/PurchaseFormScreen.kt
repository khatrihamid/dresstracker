package com.hamid.satindress.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.hamid.satindress.data.entities.ClothBatch
import com.hamid.satindress.ui.viewmodel.PurchaseViewModel
import java.text.NumberFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PurchaseFormScreen(
    viewModel: PurchaseViewModel,
    batch: ClothBatch? = null,
    onNavigateBack: () -> Unit,
    onSaveSuccess: () -> Unit
) {
    val isEditing = batch != null
    val clothTypes by viewModel.clothTypes.collectAsState()
    val uiState by viewModel.uiState.collectAsState()
    
    var supplierName by remember { mutableStateOf(batch?.supplierName ?: "") }
    var clothType by remember { mutableStateOf(batch?.clothType ?: "") }
    var customClothType by remember { mutableStateOf("") }
    var showCustomClothType by remember { mutableStateOf(false) }
    var metersPurchased by remember { mutableStateOf(batch?.metersPurchased?.toString() ?: "") }
    var ratePerMeter by remember { mutableStateOf(batch?.ratePerMeter?.toString() ?: "") }
    var paymentStatus by remember { mutableStateOf(batch?.paymentStatus ?: "PENDING") }
    var showDatePicker by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf(batch?.purchaseDate ?: System.currentTimeMillis()) }
    
    val totalCost = remember(metersPurchased, ratePerMeter) {
        try {
            val meters = metersPurchased.toDoubleOrNull() ?: 0.0
            val rate = ratePerMeter.toDoubleOrNull() ?: 0.0
            meters * rate
        } catch (e: Exception) {
            0.0
        }
    }
    
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault())
    
    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let {
            // Handle error - could show snackbar
            viewModel.clearError()
        }
    }
    
    LaunchedEffect(Unit) {
        if (!isEditing) {
            // For new purchases, set today's date
            selectedDate = System.currentTimeMillis()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Edit Purchase" else "Add Purchase") },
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
            // Supplier Name
            OutlinedTextField(
                value = supplierName,
                onValueChange = { supplierName = it },
                label = { Text("Supplier Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            // Cloth Type Dropdown
            ExposedDropdownMenuBox(
                expanded = showCustomClothType,
                onExpandedChange = { showCustomClothType = !showCustomClothType }
            ) {
                OutlinedTextField(
                    value = if (showCustomClothType) customClothType else clothType,
                    onValueChange = { 
                        if (showCustomClothType) {
                            customClothType = it
                        } else {
                            clothType = it
                        }
                    },
                    label = { Text("Cloth Type") },
                    readOnly = !showCustomClothType,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showCustomClothType) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = showCustomClothType,
                    onDismissRequest = { showCustomClothType = false }
                ) {
                    clothTypes.forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type) },
                            onClick = {
                                clothType = type
                                showCustomClothType = false
                            }
                        )
                    }
                    DropdownMenuItem(
                        text = { Text("+ Add Custom Type") },
                        onClick = {
                            showCustomClothType = true
                            customClothType = ""
                        }
                    )
                }
            }
            
            // Purchase Date
            OutlinedTextField(
                value = java.text.SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                    .format(Date(selectedDate)),
                onValueChange = { },
                label = { Text("Purchase Date") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = {
                    TextButton(onClick = { showDatePicker = true }) {
                        Text("Select")
                    }
                }
            )
            
            // Meters Purchased
            OutlinedTextField(
                value = metersPurchased,
                onValueChange = { metersPurchased = it },
                label = { Text("Meters Purchased") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true
            )
            
            // Rate per Meter
            OutlinedTextField(
                value = ratePerMeter,
                onValueChange = { ratePerMeter = it },
                label = { Text("Rate per Meter") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true
            )
            
            // Total Cost (Auto-calculated)
            OutlinedTextField(
                value = currencyFormat.format(totalCost),
                onValueChange = { },
                label = { Text("Total Cost") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                colors = OutlinedTextFieldDefaults.colors(
                    disabledTextColor = MaterialTheme.colorScheme.onSurface,
                    disabledBorderColor = MaterialTheme.colorScheme.outline
                )
            )
            
            // Payment Status
            ExposedDropdownMenuBox(
                expanded = false,
                onExpandedChange = { }
            ) {
                OutlinedTextField(
                    value = paymentStatus,
                    onValueChange = { },
                    label = { Text("Payment Status") },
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
                    listOf("PAID", "PENDING").forEach { status ->
                        DropdownMenuItem(
                            text = { Text(status) },
                            onClick = { paymentStatus = status }
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Save Button
            Button(
                onClick = {
                    val finalClothType = if (showCustomClothType && customClothType.isNotBlank()) {
                        customClothType
                    } else {
                        clothType
                    }
                    
                    val newBatch = ClothBatch(
                        batchId = batch?.batchId ?: 0,
                        supplierName = supplierName.trim(),
                        clothType = finalClothType.trim(),
                        purchaseDate = selectedDate,
                        metersPurchased = metersPurchased.toDoubleOrNull() ?: 0.0,
                        ratePerMeter = ratePerMeter.toDoubleOrNull() ?: 0.0,
                        totalCost = totalCost,
                        paymentStatus = paymentStatus
                    )
                    
                    if (isEditing) {
                        viewModel.updateBatch(newBatch)
                    } else {
                        viewModel.addBatch(newBatch)
                    }
                    onSaveSuccess()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = supplierName.isNotBlank() && 
                        (clothType.isNotBlank() || (showCustomClothType && customClothType.isNotBlank())) &&
                        metersPurchased.toDoubleOrNull() != null && 
                        metersPurchased.toDoubleOrNull()!! > 0 &&
                        ratePerMeter.toDoubleOrNull() != null && 
                        ratePerMeter.toDoubleOrNull()!! > 0
            ) {
                Text(if (isEditing) "Update Purchase" else "Save Purchase")
            }
        }
    }
    
    // Date Picker Dialog
    if (showDatePicker) {
        // For now, we'll use a simple approach
        // In a real app, you'd use a proper date picker
        AlertDialog(
            onDismissRequest = { showDatePicker = false },
            title = { Text("Select Date") },
            text = { Text("Date picker implementation needed") },
            confirmButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("OK")
                }
            }
        )
    }
}

