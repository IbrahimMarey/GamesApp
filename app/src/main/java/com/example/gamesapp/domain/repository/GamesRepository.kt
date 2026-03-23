package com.example.gamesapp.domain.repository

import com.example.gamesapp.domain.model.Game
import com.example.gamesapp.domain.model.GameDetails

interface GamesRepository {
    suspend fun getGames(
        page: Int,
        genre: String,
        pageSize: Int
    ): List<Game>
    suspend fun getGameDetails(id: Int): GameDetails
}