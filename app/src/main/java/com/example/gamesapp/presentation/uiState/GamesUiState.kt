package com.example.gamesapp.presentation.uiState

import com.example.gamesapp.domain.model.Game

data class GamesUiState(
    val games: List<Game> = emptyList(),
    val isLoading: Boolean = false,
    val isPaginating: Boolean = false,
    val error: String? = null,
    val endReached: Boolean = false,
    val searchQuery: String = "",
    val selectedGenre: String = "action"
)