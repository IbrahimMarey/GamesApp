package com.example.gamesapp.presentation.uiState

import com.example.gamesapp.domain.model.GameDetails

data class GameDetailsUiState(
    val isLoading: Boolean = false,
    val data: GameDetails? = null,
    val error: String? = null
)