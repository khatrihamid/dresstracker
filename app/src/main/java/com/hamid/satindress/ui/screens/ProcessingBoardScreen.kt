package com.hamid.satindress.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProcessingBoardScreen() {
    Row(modifier = Modifier
        .fillMaxSize()
        .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text("SUTARANG", style = MaterialTheme.typography.titleMedium)
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(listOf("Nothing")) { item ->
                    Card(modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { /* TODO open details */ }
                    ) {
                        Text(item, modifier = Modifier.padding(12.dp))
                    }
                }
            }
        }
        Column(modifier = Modifier.weight(1f)) {
            Text("BANDAHI", style = MaterialTheme.typography.titleMedium)
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(listOf("Nothing")) { item ->
                    Card(modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { }
                    ) {
                        Text(item, modifier = Modifier.padding(12.dp))
                    }
                }
            }
        }
        Column(modifier = Modifier.weight(1f)) {
            Text("COLORING", style = MaterialTheme.typography.titleMedium)
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                items(listOf("Nothing")) { item ->
                    Card(modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { }
                    ) {
                        Text(item, modifier = Modifier.padding(12.dp))
                    }
                }
            }
        }
    }
}
