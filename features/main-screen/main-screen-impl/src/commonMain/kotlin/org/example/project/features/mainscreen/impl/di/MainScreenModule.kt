package org.example.project.features.mainscreen.impl.di

import org.example.project.features.mainscreen.api.MainScreenApi
import org.example.project.features.mainscreen.impl.MainScreenApiImpl
import org.koin.dsl.module

val mainScreenModule = module {
    single<MainScreenApi> {
        MainScreenApiImpl()
    }
}