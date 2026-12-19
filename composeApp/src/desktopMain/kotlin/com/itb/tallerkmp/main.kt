package com.itb.tallerkmp

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

/** Punt d'entrada d'escriptori (JVM). Obre una finestra que arrenca App(). */
fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        state = rememberWindowState(width = 420.dp, height = 820.dp),
        title = "Taller KMP · AEA1"
    ) {
        App()
    }
}
