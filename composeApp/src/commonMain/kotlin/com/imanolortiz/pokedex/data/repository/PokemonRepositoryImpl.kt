package com.imanolortiz.pokedex.data.repository

import com.imanolortiz.pokedex.data.datasource.PokemonDatasource
import com.imanolortiz.pokedex.data.errors.DataError
import com.imanolortiz.pokedex.data.errors.Result
import com.imanolortiz.pokedex.data.errors.map
import com.imanolortiz.pokedex.data.mapper.toDomain
import com.imanolortiz.pokedex.domain.models.Pokemon
import com.imanolortiz.pokedex.domain.models.PokemonDetail
import com.imanolortiz.pokedex.domain.repository.PokemonRepository

class PokemonRepositoryImpl(
    private val datasource: PokemonDatasource
) : PokemonRepository {

    override suspend fun getPokemons(offset: Int, limit: Int): Result<List<Pokemon>, DataError.Remote> {
        return datasource.getPokemons(offset, limit).map { response ->
            response.results.map { it.toDomain() }
        }
    }

    override suspend fun getPokemonDetail(id: Int): Result<PokemonDetail, DataError.Remote> {
        return datasource.getPokemonDetail(id).map { pokemon ->
            pokemon.toDomain()
        }
    }
}
