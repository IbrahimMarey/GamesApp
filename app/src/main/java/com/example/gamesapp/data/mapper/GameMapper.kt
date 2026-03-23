package com.example.gamesapp.data.mapper

import com.example.gamesapp.data.dto.GameDetailsDto
import com.example.gamesapp.data.dto.GameDto
import com.example.gamesapp.domain.model.Game
import com.example.gamesapp.domain.model.GameDetails

fun GameDto.toDomain() = Game(
    id = id,
    name = name,
    image = background_image,
    rating = rating
)

fun GameDetailsDto.toDomain() = GameDetails(
    id = id,
    name = name,
    image = background_image,
    description = description,
    releaseDate = released,
    rating = rating
)