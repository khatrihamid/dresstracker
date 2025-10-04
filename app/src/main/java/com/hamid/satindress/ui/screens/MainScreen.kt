@file:OptIn(ExperimentalMaterial3Api::class)

package com.hamid.satindress.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.hilt.navigation.compose.hiltViewModel

import com.hamid.satindress.ui.viewmodel.PurchaseViewModel


@Composable
fun MainScreen() {
    var currentScreen by remember { mutableStateOf(Screen.Dashboard) }
    var showPurchaseForm by remember { mutableStateOf(false) }
    var editingBatch by remember { mutableStateOf<com.hamid.satindress.data.entities.ClothBatch?>(null) }
    val purchaseViewModel: PurchaseViewModel = hiltViewModel()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Satindress Tracker") })
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Home, contentDescription = null) },
                    label = { Text("Dashboard") },
                    selected = currentScreen == Screen.Dashboard,
                    onClick = { currentScreen = Screen.Dashboard }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.ShoppingCart, contentDescription = null) },
                    label = { Text("Purchase") },
                    selected = currentScreen == Screen.Purchase,
                    onClick = { currentScreen = Screen.Purchase }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Build, contentDescription = null) },
                    label = { Text("Processing") },
                    selected = currentScreen == Screen.Processing,
                    onClick = { currentScreen = Screen.Processing }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Payments, contentDescription = null) },
                    label = { Text("Payments") },
                    selected = currentScreen == Screen.Payments,
                    onClick = { currentScreen = Screen.Payments }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.ReceiptLong, contentDescription = null) },
                    label = { Text("Receipts") },
                    selected = currentScreen == Screen.Receipts,
                    onClick = { currentScreen = Screen.Receipts }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Analytics, contentDescription = null) },
                    label = { Text("Reports") },
                    selected = currentScreen == Screen.Reports,
                    onClick = { currentScreen = Screen.Reports }
                )
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            when (currentScreen) {
                Screen.Dashboard -> DashboardScreen()
                Screen.Purchase -> {
                    if (showPurchaseForm) {
                        PurchaseFormScreen(
                            viewModel = purchaseViewModel,
                            batch = editingBatch,
                            onNavigateBack = { 
                                showPurchaseForm = false
                                editingBatch = null
                            },
                            onSaveSuccess = {
                                showPurchaseForm = false
                                editingBatch = null
                            }
                        )
                    } else {
                        PurchaseListScreen(
                            viewModel = purchaseViewModel,
                            onAddPurchase = { showPurchaseForm = true },
                            onEditPurchase = { batch ->
                                editingBatch = batch
                                showPurchaseForm = true
                            }
                        )
                    }
                }
                Screen.Processing -> ProcessingBoardScreen()
                Screen.Payments -> PaymentsScreen()
                Screen.Receipts -> ReceiptsScreen()
                Screen.Reports -> ReportsScreen()
            }
        }
    }
}

enum class Screen {
    Dashboard, Purchase, Processing, Payments, Receipts, Reports
}



