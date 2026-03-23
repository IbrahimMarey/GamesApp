package com.example.gamesapp.data.dto

data class GameDto(
    val id: Int,
    val name: String,
    val background_image: String,
    val released: String,
    val rating: Double
)
data class GamesResponseDto(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<GameDto>
)
