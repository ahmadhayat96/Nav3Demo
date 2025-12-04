package com.example.nav3demo.ui.screens

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun HomeScreenContent(onNavigateToDetail: (String) -> Unit, onNavigateToSettings: () -> Unit) {
    SimpleEntryScreen(title = "Home", content = {
        Button(onClick = { onNavigateToDetail("Android") }) {
            Text("Open Detail")
        }
        Button(onClick = onNavigateToSettings) {
            Text("Settings")
        }
    })
}
