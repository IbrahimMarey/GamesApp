package com.example.gamesapp.data.repository

import com.example.gamesapp.data.mapper.toDomain
import com.example.gamesapp.data.remote.GamesApi
import com.example.gamesapp.domain.model.Game
import com.example.gamesapp.domain.model.GameDetails
import com.example.gamesapp.domain.repository.GamesRepository
import javax.inject.Inject

class GamesRepositoryImpl @Inject constructor(
    private val api: GamesApi
) : GamesRepository {

    override suspend fun getGames(
        page: Int,
        genre: String,
        pageSize: Int
        ): List<Game> {
            val response = api.getGames(
                genre = genre,
                page = page,
                pageSize = 20
            )
            return response.results.map { it.toDomain() }
    }

    override suspend fun getGameDetails(id: Int): GameDetails {
        return api.getGameDetails(id).toDomain()
    }
}