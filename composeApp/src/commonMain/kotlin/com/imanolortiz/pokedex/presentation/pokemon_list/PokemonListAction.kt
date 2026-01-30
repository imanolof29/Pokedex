package com.imanolortiz.pokedex.presentation.pokemon_list

import com.imanolortiz.pokedex.domain.models.Pokemon

sealed interface PokemonListAction {
    data class OnPokemonClick(val pokemon: Pokemon): PokemonListAction
}