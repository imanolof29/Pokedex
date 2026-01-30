package com.imanolortiz.pokedex.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class PokemonDto(
    val url: String,
    val name: String
)