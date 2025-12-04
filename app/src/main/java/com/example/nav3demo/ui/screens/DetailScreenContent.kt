package com.example.nav3demo.ui.screens

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun DetailScreenContent(name: String, onBack: () -> Unit) {
    SimpleEntryScreen(title = "Detail for: $name", content = {
        Button(onClick = onBack) {
            Text("Back")
        }
    })
}
