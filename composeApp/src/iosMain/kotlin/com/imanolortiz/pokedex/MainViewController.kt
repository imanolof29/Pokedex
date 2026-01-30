package com.imanolortiz.pokedex

import androidx.compose.ui.window.ComposeUIViewController
import com.imanolortiz.pokedex.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = { initKoin() }
) { App() }
