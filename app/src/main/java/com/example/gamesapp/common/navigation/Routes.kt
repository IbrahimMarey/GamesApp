package com.example.gamesapp.common.navigation

object Routes {
    const val GAMES = "games"
    const val DETAILS = "details/{id}"

    fun details(id: Int) = "details/$id"
}