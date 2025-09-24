package com.kgfriend.park_control

import androidx.compose.runtime.remember
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.kgfriend.park_control.data.CashierStateManager
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport(document.body!!) {
        val stateManager = remember { CashierStateManager() }
        OperatorApp(stateManager)
    }
}