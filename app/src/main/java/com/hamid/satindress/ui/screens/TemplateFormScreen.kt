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
import com.hamid.satindress.data.entities.SetTemplate
import com.hamid.satindress.ui.viewmodel.TemplateViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TemplateFormScreen(
    viewModel: TemplateViewModel,
    template: SetTemplate? = null,
    onNavigateBack: () -> Unit,
    onSaveSuccess: () -> Unit
) {
    val isEditing = template != null
    val uiState by viewModel.uiState.collectAsState()
    
    var name by remember { mutableStateOf(template?.name ?: "") }
    var clothType by remember { mutableStateOf(template?.clothType ?: "") }
    var metersPerSet by remember { mutableStateOf(template?.metersPerSet?.toString() ?: "") }
    var partsDescription by remember { mutableStateOf(template?.partsDescription ?: "") }
    
    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let {
            // Handle error - could show snackbar
            viewModel.clearError()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Edit Template" else "Add Template") },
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
            // Template Name
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Template Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            // Cloth Type
            OutlinedTextField(
                value = clothType,
                onValueChange = { clothType = it },
                label = { Text("Cloth Type") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            // Meters per Set
            OutlinedTextField(
                value = metersPerSet,
                onValueChange = { metersPerSet = it },
                label = { Text("Meters per Set") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true
            )
            
            // Parts Description (Optional)
            OutlinedTextField(
                value = partsDescription,
                onValueChange = { partsDescription = it },
                label = { Text("Parts Description (Optional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2,
                maxLines = 4
            )
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Save Button
            Button(
                onClick = {
                    val newTemplate = SetTemplate(
                        templateId = template?.templateId ?: 0,
                        name = name.trim(),
                        clothType = clothType.trim(),
                        metersPerSet = metersPerSet.toDoubleOrNull() ?: 0.0,
                        partsDescription = partsDescription.trim().takeIf { it.isNotBlank() }
                    )
                    
                    if (isEditing) {
                        viewModel.updateTemplate(newTemplate)
                    } else {
                        viewModel.addTemplate(newTemplate)
                    }
                    onSaveSuccess()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = name.isNotBlank() && 
                        clothType.isNotBlank() &&
                        metersPerSet.toDoubleOrNull() != null && 
                        metersPerSet.toDoubleOrNull()!! > 0
            ) {
                Text(if (isEditing) "Update Template" else "Save Template")
            }
        }
    }
}

