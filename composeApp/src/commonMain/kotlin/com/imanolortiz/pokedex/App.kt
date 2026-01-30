package com.imanolortiz.pokedex

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.imanolortiz.pokedex.navigation.AppNavigation
import com.imanolortiz.pokedex.theme.PokedexTheme

@Composable
fun App() {
    val navController = rememberNavController()

    PokedexTheme {
        AppNavigation(navController)
    }
}
