package org.example.project.features.mainscreen.impl

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen

internal class MainScreen : Screen {
    @Composable
    override fun Content() {
        Text(text = "MainScreen")
    }

}