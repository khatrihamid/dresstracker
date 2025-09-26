package com.hamid.satindress.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding


@Composable
fun MainScreen() {
    var currentScreen by remember { mutableStateOf(Screen.Dashboard) }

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
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            when (currentScreen) {
                Screen.Dashboard -> DashboardScreen()
                Screen.Processing -> ProcessingBoardScreen()
                Screen.Payments -> PaymentsScreen()
                Screen.Receipts -> ReceiptsScreen()
            }
        }
    }
}

enum class Screen {
    Dashboard, Processing, Payments, Receipts
}
