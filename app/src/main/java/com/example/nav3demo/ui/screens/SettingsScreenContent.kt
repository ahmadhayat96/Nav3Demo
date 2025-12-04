package com.example.nav3demo.ui.screens

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun SettingsScreenContent(onBack: () -> Unit) {
    SimpleEntryScreen(title = "Settings", content = {
        Button(onClick = onBack) {
            Text("Back")
        }
    })
}
