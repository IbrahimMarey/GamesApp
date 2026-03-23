package com.example.gamesapp.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamesapp.domain.model.Game
import com.example.gamesapp.domain.usecase.GetGamesUseCase
import com.example.gamesapp.presentation.uiState.GamesUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GamesViewModel @Inject constructor(
    private val getGames: GetGamesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(GamesUiState())
    val state = _state.asStateFlow()

    private var currentPage = 1
    private var allGames = mutableListOf<Game>()

    init {
        loadGames()
    }

    fun loadGames() {
        if (_state.value.isLoading || _state.value.isPaginating || _state.value.endReached) return

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = currentPage == 1,
                    isPaginating = currentPage > 1,
                    error = null
                )
            }

            runCatching {
                getGames(
                    page = currentPage,
                    genre = _state.value.selectedGenre
                )
            }.onSuccess { newGames ->

                if (newGames.isEmpty()) {
                    _state.update { it.copy(endReached = true) }
                    return@onSuccess
                }

                allGames.addAll(newGames)

                _state.update {
                    it.copy(
                        isLoading = false,
                        isPaginating = false,
                        games = filterGames(it.searchQuery),
                        error = null
                    )
                }

                currentPage++
            }.onFailure { error ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        isPaginating = false,
                        error = error.message ?: "Something went wrong"
                    )
                }
            }
        }
    }

    fun search(query: String) {
        _state.update {
            it.copy(
                searchQuery = query,
                games = filterGames(query)
            )
        }
    }

    private fun filterGames(query: String): List<Game> {
        return if (query.isBlank()) {
            allGames
        } else {
            allGames.filter {
                it.name.contains(query, ignoreCase = true)
            }
        }
    }

    fun selectGenre(genre: String) {
        if (genre == _state.value.selectedGenre) return

        currentPage = 1
        allGames.clear()

        _state.update {
            it.copy(
                selectedGenre = genre,
                games = emptyList(),
                endReached = false
            )
        }

        loadGames()
    }
}