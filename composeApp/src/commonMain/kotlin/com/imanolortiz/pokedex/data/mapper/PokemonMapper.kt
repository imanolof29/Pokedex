package com.imanolortiz.pokedex.data.mapper

import com.imanolortiz.pokedex.data.dto.PokemonDetailDto
import com.imanolortiz.pokedex.data.dto.PokemonDto
import com.imanolortiz.pokedex.domain.models.Pokemon
import com.imanolortiz.pokedex.domain.models.PokemonAbility
import com.imanolortiz.pokedex.domain.models.PokemonDetail
import com.imanolortiz.pokedex.domain.models.PokemonStat

fun PokemonDto.toDomain(): Pokemon {
    return Pokemon(
        name = this.name,
        url = this.url
    )
}

fun PokemonDetailDto.toDomain(): PokemonDetail {
    return PokemonDetail(
        id = id,
        name = name,
        height = height,
        weight = weight,
        baseExperience = baseExperience,
        types = types.sortedBy { it.slot }.map { it.type.name },
        abilities = abilities.sortedBy { it.slot }.map {
            PokemonAbility(name = it.ability.name, isHidden = it.isHidden)
        },
        stats = stats.map {
            PokemonStat(name = it.stat.name, baseStat = it.baseStat)
        },
        imageUrl = sprites.other?.officialArtwork?.frontDefault
            ?: sprites.other?.home?.frontDefault
            ?: sprites.frontDefault,
        moves = moves.map { it.move.name },
    )
}
