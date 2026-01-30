package com.imanolortiz.pokedex.presentation.pokemon_list

import com.imanolortiz.pokedex.domain.models.Pokemon

data class PokemonListState(
    val pokemons: List<Pokemon> = emptyList(),
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val error: String? = null,
    val canLoadMore: Boolean = true,
    val offset: Int = 0,
    val limit: Int = 20
)
