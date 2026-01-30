package com.imanolortiz.pokedex.presentation.pokemon_detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.imanolortiz.pokedex.data.errors.Result
import com.imanolortiz.pokedex.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class PokemonDetailViewModel(
    private val repository: PokemonRepository
) : ViewModel() {

    private val _state = MutableStateFlow(PokemonDetailState())
    val state: StateFlow<PokemonDetailState> = _state.asStateFlow()

    fun loadPokemonData(id: Int) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null, currentId = id)
            when (val result = repository.getPokemonDetail(id)) {
                is Result.Success -> {
                    _state.value = _state.value.copy(
                        pokemon = result.data,
                        isLoading = false
                    )
                }
                is Result.Error -> {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = "Error loading pokemon data: ${result.error.name}"
                    )
                }
            }
        }
    }

    fun goToPrevious() {
        val prevId = (_state.value.currentId - 1).coerceAtLeast(1)
        if (prevId != _state.value.currentId) {
            loadPokemonData(prevId)
        }
    }

    fun goToNext() {
        val nextId = _state.value.currentId + 1
        loadPokemonData(nextId)
    }
}
