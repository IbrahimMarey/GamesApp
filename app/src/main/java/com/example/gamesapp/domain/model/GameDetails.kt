package com.example.gamesapp.domain.model

data class GameDetails(
    val id: Int,
    val name: String,
    val image: String,
    val rating: Double,
    val description: String,
    val releaseDate: String
)
