package com.example.gamesapp.presentation.viewmodels

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamesapp.domain.usecase.GetGameDetailsUseCase
import com.example.gamesapp.presentation.uiState.GameDetailsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GameDetailsViewModel @Inject constructor(
    private val getGameDetails: GetGameDetailsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(GameDetailsUiState())
    val state = _state.asStateFlow()

    private val gameId: Int = checkNotNull(
        savedStateHandle["id"]
    )

    init {
        loadGameDetails()
    }

    private fun loadGameDetails() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            runCatching {
                getGameDetails(gameId)
            }.onSuccess { game ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        data = game
                    )
                }
            }.onFailure { throwable ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = throwable.message ?: "Something went wrong"
                    )
                }
            }
        }
    }

    fun retry() {
        loadGameDetails()
    }
}