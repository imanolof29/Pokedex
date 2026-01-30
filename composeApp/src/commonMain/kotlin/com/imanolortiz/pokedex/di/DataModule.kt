package com.imanolortiz.pokedex.di

import com.imanolortiz.pokedex.data.datasource.PokemonDatasource
import com.imanolortiz.pokedex.data.datasource.PokemonDatasourceImpl
import com.imanolortiz.pokedex.data.networking.HttpClientFactory
import com.imanolortiz.pokedex.data.repository.PokemonRepositoryImpl
import com.imanolortiz.pokedex.domain.repository.PokemonRepository
import com.imanolortiz.pokedex.presentation.pokemon_detail.PokemonDetailViewModel
import com.imanolortiz.pokedex.presentation.pokemon_list.PokemonListViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val dataModule = module {
    single { HttpClientFactory().create(get()) }
    singleOf(::PokemonDatasourceImpl).bind<PokemonDatasource>()
    singleOf(::PokemonRepositoryImpl).bind<PokemonRepository>()
    viewModelOf(::PokemonListViewModel)
    viewModelOf(::PokemonDetailViewModel)
}
