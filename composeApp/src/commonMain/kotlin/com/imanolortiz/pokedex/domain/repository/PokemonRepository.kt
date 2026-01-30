package com.imanolortiz.pokedex.domain.repository

import com.imanolortiz.pokedex.data.errors.DataError
import com.imanolortiz.pokedex.data.errors.Result
import com.imanolortiz.pokedex.domain.models.Pokemon
import com.imanolortiz.pokedex.domain.models.PokemonDetail

interface PokemonRepository {
    suspend fun getPokemons(offset: Int, limit: Int): Result<List<Pokemon>, DataError.Remote>
    suspend fun getPokemonDetail(id: Int): Result<PokemonDetail, DataError.Remote>
}
