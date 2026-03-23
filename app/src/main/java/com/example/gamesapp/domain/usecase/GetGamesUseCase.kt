package com.example.gamesapp.domain.usecase

import com.example.gamesapp.domain.model.Game
import com.example.gamesapp.domain.repository.GamesRepository
import javax.inject.Inject

class GetGamesUseCase @Inject constructor(
    private val repo: GamesRepository
) {
    suspend operator fun invoke(
        page: Int,
        genre: String,
        pageSize: Int = 20
    ): List<Game> {
        return repo.getGames(
            page = page,
            genre = genre,
            pageSize = pageSize
        )
    }
}