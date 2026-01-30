package com.imanolortiz.pokedex.presentation.pokemon_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.imanolortiz.pokedex.data.errors.Result
import com.imanolortiz.pokedex.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PokemonListViewModel(
    private val repository: PokemonRepository
) : ViewModel() {

    private val _state = MutableStateFlow(PokemonListState())
    val state = _state
        .onStart { loadPokemons() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = PokemonListState()
        )

    fun loadPokemons() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null, offset = 0)
            when (val result = repository.getPokemons(_state.value.offset, _state.value.limit)) {
                is Result.Success -> {
                    _state.value = _state.value.copy(
                        offset = result.data.size,
                        pokemons = result.data,
                        isLoading = false,
                        canLoadMore = result.data.size >= _state.value.limit
                    )
                }
                is Result.Error -> {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = "Error loading pokemons"
                    )
                }
            }
        }
    }

    fun loadMore() {
        if (_state.value.isLoadingMore || !_state.value.canLoadMore) return
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoadingMore = true)
            when (val result = repository.getPokemons(_state.value.offset, _state.value.limit)) {
                is Result.Success -> {
                    _state.value = _state.value.copy(
                        offset = _state.value.offset + result.data.size,
                        pokemons = _state.value.pokemons + result.data,
                        isLoadingMore = false,
                        canLoadMore = result.data.size >= _state.value.limit
                    )
                }
                is Result.Error -> {
                    _state.value = _state.value.copy(
                        isLoadingMore = false,
                    )
                }
            }
        }
    }
}
