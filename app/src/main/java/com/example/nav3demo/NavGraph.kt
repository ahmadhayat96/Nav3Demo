package com.example.nav3demo

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import com.example.nav3demo.ui.screens.DetailScreenContent
import com.example.nav3demo.ui.screens.HomeScreenContent
import com.example.nav3demo.ui.screens.SettingsScreenContent

// Simple in-app navigation using a remembered stack of screens. This avoids external
// navigation libraries so the file compiles reliably in this starter project.
private sealed interface Screen {
    object Home : Screen
    data class Detail(val name: String) : Screen
    object Settings : Screen
}

@Composable
fun NavGraph() {
    val stack = remember { mutableStateListOf<Screen>(Screen.Home) }

    fun push(screen: Screen) {
        stack.add(screen)
    }

    fun pop() {
        if (stack.size > 1) stack.removeAt(stack.lastIndex)
    }

    val current = stack.last()

    when (current) {
        is Screen.Home -> HomeScreenContent(
            onNavigateToDetail = { name -> push(Screen.Detail(name)) },
            onNavigateToSettings = { push(Screen.Settings) }
        )

        is Screen.Detail -> DetailScreenContent(
            name = current.name,
            onBack = { pop() }
        )

        is Screen.Settings -> SettingsScreenContent(
            onBack = { pop() }
        )
    }
}
