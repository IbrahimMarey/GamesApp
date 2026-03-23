package com.example.gamesapp.domain.usecase

import com.example.gamesapp.domain.repository.GamesRepository
import javax.inject.Inject

import android.text.Html
import com.example.gamesapp.domain.model.GameDetails

class GetGameDetailsUseCase @Inject constructor(
    private val repo: GamesRepository
) {
    suspend operator fun invoke(id: Int): GameDetails {
        val game = repo.getGameDetails(id)

        return game.copy(
            description = game.description.cleanHtml()
        )
    }
}

fun String.cleanHtml(): String {
    return Html.fromHtml(this, Html.FROM_HTML_MODE_COMPACT)
        .toString()
        .trim()
}