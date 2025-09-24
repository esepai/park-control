package com.kgfriend.park_control

import androidx.compose.runtime.*
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.kgfriend.park_control.data.CashierStateManager

fun main() = application {
    // Shared state manager for both screens
    val stateManager = remember { CashierStateManager() }
    val state by stateManager.state

    // Persistent window states to maintain positions
    val operatorWindowState = remember {
        WindowState(
            size = DpSize(1720.dp, 1080.dp),
            position = WindowPosition(0.dp, 0.dp)
        )
    }

    val clientWindowState = remember {
        WindowState(
            size = DpSize(800.dp, 1080.dp),
            position = WindowPosition(1920.dp, 0.dp) // Position on second screen
        )
    }

    // Operator Window (Main POS Interface)
    Window(
        onCloseRequest = ::exitApplication,
        title = "POS System - Operator",
        state = operatorWindowState
    ) {
        OperatorApp(
            stateManager = stateManager,
            onOpenClientScreen = { /* Client screen will be managed by state */ },
            onCloseClientScreen = { /* Client screen will be managed by state */ }
        )
    }

    // Client Window (Customer Display)
    if (state.isClientScreenOpen) {
        Window(
            onCloseRequest = { stateManager.closeClientScreen() },
            title = "Customer Display",
            state = clientWindowState
        ) {
            ClientScreen(stateManager = stateManager)
        }
    }
}