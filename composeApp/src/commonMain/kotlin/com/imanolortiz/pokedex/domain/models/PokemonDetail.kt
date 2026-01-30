package com.imanolortiz.pokedex.domain.models

data class PokemonDetail(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val baseExperience: Int?,
    val types: List<String>,
    val abilities: List<PokemonAbility>,
    val stats: List<PokemonStat>,
    val imageUrl: String?,
    val moves: List<String>,
)

data class PokemonAbility(
    val name: String,
    val isHidden: Boolean,
)

data class PokemonStat(
    val name: String,
    val baseStat: Int,
)
