package com.imanolortiz.pokedex.data.datasource

import com.imanolortiz.pokedex.data.dto.PokemonDetailDto
import com.imanolortiz.pokedex.data.dto.PokemonListResponseDto
import com.imanolortiz.pokedex.data.errors.DataError
import com.imanolortiz.pokedex.data.errors.Result
import com.imanolortiz.pokedex.data.networking.get
import io.ktor.client.HttpClient

interface PokemonDatasource {
    suspend fun getPokemons(offset: Int, limit: Int): Result<PokemonListResponseDto, DataError.Remote>
    suspend fun getPokemonDetail(id: Int): Result<PokemonDetailDto, DataError.Remote>
}

class PokemonDatasourceImpl(
    private val httpClient: HttpClient
) : PokemonDatasource {

    override suspend fun getPokemons(offset: Int, limit: Int): Result<PokemonListResponseDto, DataError.Remote> {
        return httpClient.get<PokemonListResponseDto>(
            route = "pokemon",
            queryParams = mapOf("offset" to offset, "limit" to limit)
        )
    }

    override suspend fun getPokemonDetail(id: Int): Result<PokemonDetailDto, DataError.Remote> {
        return httpClient.get<PokemonDetailDto>(route = "pokemon/$id")
    }
}
