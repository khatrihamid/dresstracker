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
import com.hamid.satindress.data.entities.CreatedSet
import com.hamid.satindress.data.entities.Sale
import com.hamid.satindress.ui.viewmodel.SalesViewModel
import java.text.NumberFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SaleFormScreen(
    viewModel: SalesViewModel,
    createdSet: CreatedSet,
    sale: Sale? = null,
    onNavigateBack: () -> Unit,
    onSaveSuccess: () -> Unit
) {
    val isEditing = sale != null
    val uiState by viewModel.uiState.collectAsState()
    
    var customerName by remember { mutableStateOf(sale?.customerName ?: "") }
    var qtySold by remember { mutableStateOf(sale?.qtySold?.toString() ?: "") }
    var unitPrice by remember { mutableStateOf(sale?.unitPrice?.toString() ?: "") }
    
    val totalAmount = remember(qtySold, unitPrice) {
        try {
            val qty = qtySold.toIntOrNull() ?: 0
            val price = unitPrice.toDoubleOrNull() ?: 0.0
            qty * price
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Edit Sale" else "Create Sale") },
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
            // Created Set Info Card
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
                        text = "Set Information",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                    )
                    Text(text = "Set ID: ${createdSet.createdSetId}")
                    Text(text = "Sets Created: ${createdSet.setsCreated}")
                    Text(text = "Available Sets: ${createdSet.setsCreated}") // This would need to be calculated
                }
            }
            
            // Customer Name
            OutlinedTextField(
                value = customerName,
                onValueChange = { customerName = it },
                label = { Text("Customer Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            // Quantity Sold
            OutlinedTextField(
                value = qtySold,
                onValueChange = { qtySold = it },
                label = { Text("Quantity Sold") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
            
            // Unit Price
            OutlinedTextField(
                value = unitPrice,
                onValueChange = { unitPrice = it },
                label = { Text("Unit Price") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true
            )
            
            // Total Amount (Auto-calculated)
            OutlinedTextField(
                value = currencyFormat.format(totalAmount),
                onValueChange = { },
                label = { Text("Total Amount") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                colors = OutlinedTextFieldDefaults.colors(
                    disabledTextColor = MaterialTheme.colorScheme.onSurface,
                    disabledBorderColor = MaterialTheme.colorScheme.outline
                )
            )
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Save Button
            Button(
                onClick = {
                    val newSale = Sale(
                        saleId = sale?.saleId ?: 0,
                        createdSetId = createdSet.createdSetId,
                        saleDate = System.currentTimeMillis(),
                        customerName = customerName.trim(),
                        qtySold = qtySold.toIntOrNull() ?: 0,
                        unitPrice = unitPrice.toDoubleOrNull() ?: 0.0,
                        totalAmount = totalAmount,
                        status = "PENDING"
                    )
                    
                    if (isEditing) {
                        viewModel.updateSale(newSale)
                    } else {
                        viewModel.addSale(newSale)
                    }
                    onSaveSuccess()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = customerName.isNotBlank() && 
                        qtySold.toIntOrNull() != null && 
                        qtySold.toIntOrNull()!! > 0 &&
                        unitPrice.toDoubleOrNull() != null && 
                        unitPrice.toDoubleOrNull()!! > 0
            ) {
                Text(if (isEditing) "Update Sale" else "Create Sale")
            }
        }
    }
}

