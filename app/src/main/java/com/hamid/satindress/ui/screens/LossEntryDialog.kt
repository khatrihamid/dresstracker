package com.hamid.satindress.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.hamid.satindress.data.entities.LossRecord
import com.hamid.satindress.ui.viewmodel.LossViewModel

@Composable
fun LossEntryDialog(
    viewModel: LossViewModel,
    createdSetId: Long,
    onDismiss: () -> Unit,
    onSave: () -> Unit
) {
    var lossSets by remember { mutableStateOf("") }
    var lossMeters by remember { mutableStateOf("") }
    var reason by remember { mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()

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
                    text = "Enter Loss Details",
                    style = MaterialTheme.typography.headlineSmall
                )

                OutlinedTextField(
                    value = lossSets,
                    onValueChange = { lossSets = it },
                    label = { Text("Loss Sets") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )

                OutlinedTextField(
                    value = lossMeters,
                    onValueChange = { lossMeters = it },
                    label = { Text("Loss Meters") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )

                OutlinedTextField(
                    value = reason,
                    onValueChange = { reason = it },
                    label = { Text("Reason for Loss") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 4
                )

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
                            val lossRecord = LossRecord(
                                createdSetId = createdSetId,
                                lossDate = System.currentTimeMillis(),
                                lossSets = lossSets.toIntOrNull() ?: 0,
                                lossMeters = lossMeters.toDoubleOrNull() ?: 0.0,
                                reason = reason.trim()
                            )
                            viewModel.addLoss(lossRecord)
                            onSave()
                        },
                        modifier = Modifier.weight(1f),
                        enabled = lossSets.toIntOrNull() != null && 
                                lossSets.toIntOrNull()!! > 0 &&
                                lossMeters.toDoubleOrNull() != null && 
                                lossMeters.toDoubleOrNull()!! > 0 &&
                                reason.isNotBlank()
                    ) {
                        Text("Save Loss")
                    }
                }
            }
        }
    }
}

