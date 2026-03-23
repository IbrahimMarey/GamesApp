package com.example.gamesapp.data.remote

import com.example.gamesapp.common.utils.Constants
import com.example.gamesapp.data.dto.GameDetailsDto
import com.example.gamesapp.data.dto.GamesResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GamesApi {

    @GET("games")
    suspend fun getGames(
        @Query("key") key: String = Constants.API_KEY,
        @Query("genres") genre: String,
        @Query("page") page: Int,
        @Query("page_size") pageSize: Int
    ): GamesResponseDto

    @GET("games/{id}")
    suspend fun getGameDetails(
        @Path("id") id: Int,
        @Query("key") apiKey: String = Constants.API_KEY
    ): GameDetailsDto
}