package org.example.project.features.mainscreen.impl

import cafe.adriel.voyager.core.screen.Screen
import org.example.project.features.mainscreen.api.MainScreenApi

internal class MainScreenApiImpl(): MainScreenApi {
    override fun mainScreen(): Screen  = MainScreen()
}