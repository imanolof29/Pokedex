package com.imanolortiz.pokedex.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.imanolortiz.pokedex.presentation.pokemon_detail.PokemonDetailScreen
import com.imanolortiz.pokedex.presentation.pokemon_list.PokemonListScreen
import kotlinx.serialization.Serializable

sealed interface AppRoutes {
    @Serializable
    data object PokemonList
    @Serializable
    data class PokemonDetail(val id: Int)
}

@Composable
fun AppNavigation(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = AppRoutes.PokemonList
    ) {
        composable<AppRoutes.PokemonList>{
            PokemonListScreen(
                onPokemonClick = { pokemon ->
                    val pokemonId = pokemon.url.trimEnd('/').substringAfterLast('/').toInt()
                    navController.navigate(AppRoutes.PokemonDetail(id = pokemonId))
                }
            )
        }
        composable<AppRoutes.PokemonDetail>{ backStackEntry ->
            val route = backStackEntry.toRoute<AppRoutes.PokemonDetail>()
            PokemonDetailScreen(
                pokemonId = route.id,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
