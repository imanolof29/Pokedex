package com.imanolortiz.pokedex.presentation.pokemon_detail

import com.imanolortiz.pokedex.domain.models.PokemonDetail

data class PokemonDetailState(
    val pokemon: PokemonDetail? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentId: Int = 1,
)