@file:OptIn(ExperimentalMaterial3Api::class)

package com.hamid.satindress.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.hamid.satindress.data.entities.Receipt
import com.hamid.satindress.data.entities.Sale
import com.hamid.satindress.ui.viewmodel.SalesViewModel
import java.text.NumberFormat
import java.util.*

@Composable
fun ReceiptEntryDialog(
    viewModel: SalesViewModel,
    sale: Sale,
    onDismiss: () -> Unit,
    onSave: () -> Unit
) {
    var amountReceived by remember { mutableStateOf("") }
    var paymentMode by remember { mutableStateOf("CASH") }
    var notes by remember { mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()

    val currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault())
    val remainingAmount = sale.totalAmount - (amountReceived.toDoubleOrNull() ?: 0.0)

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let {
            // Handle error - could show snackbar
            viewModel.clearError()
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Record Receipt",
                    style = MaterialTheme.typography.headlineSmall
                )

                // Sale Info
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Sale Details",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                        )
                        Text(text = "Customer: ${sale.customerName}")
                        Text(text = "Qty: ${sale.qtySold}")
                        Text(text = "Total: ${currencyFormat.format(sale.totalAmount)}")
                    }
                }

                OutlinedTextField(
                    value = amountReceived,
                    onValueChange = { amountReceived = it },
                    label = { Text("Amount Received") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )

                // Payment Mode Dropdown
                ExposedDropdownMenuBox(
                    expanded = false,
                    onExpandedChange = { }
                ) {
                    OutlinedTextField(
                        value = paymentMode,
                        onValueChange = { },
                        label = { Text("Payment Mode") },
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
                        listOf("CASH", "UPI", "BANK_TRANSFER", "CHEQUE").forEach { mode ->
                            DropdownMenuItem(
                                text = { Text(mode) },
                                onClick = { paymentMode = mode }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes (Optional)") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 3
                )

                if (remainingAmount > 0) {
                    Text(
                        text = "Remaining: ${currencyFormat.format(remainingAmount)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel")
                    }

                    Button(
                        onClick = {
                            // Create receipt record
                            val receipt = Receipt(
                                partyType = "CUSTOMER",
                                partyName = sale.customerName,
                                referenceProcessId = sale.saleId,
                                amount = amountReceived.toDoubleOrNull() ?: 0.0,
                                date = System.currentTimeMillis(),
                                mode = paymentMode,
                                notes = notes.trim().takeIf { it.isNotBlank() }
                            )
                            
                            // This would need to be implemented in the repository
                            // repository.insertReceipt(receipt)
                            
                            // Mark sale as received if full amount received
                            if (remainingAmount <= 0) {
                                viewModel.markSaleAsReceived(sale)
                            }
                            
                            onSave()
                        },
                        modifier = Modifier.weight(1f),
                        enabled = amountReceived.toDoubleOrNull() != null && 
                                amountReceived.toDoubleOrNull()!! > 0
                    ) {
                        Text("Record Receipt")
                    }
                }
            }
        }
    }
}

