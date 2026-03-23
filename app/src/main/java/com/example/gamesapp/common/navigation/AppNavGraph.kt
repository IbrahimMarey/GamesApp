package com.example.gamesapp.common.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.gamesapp.presentation.screens.GameDetailsScreen
import com.example.gamesapp.presentation.screens.GamesScreen
import com.example.gamesapp.presentation.viewmodels.GameDetailsViewModel
import com.example.gamesapp.presentation.viewmodels.GamesViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {

    NavHost(
        navController = navController,
        startDestination = "games"
    ) {

        composable(Routes.GAMES) {

            val viewModel: GamesViewModel = hiltViewModel()

            GamesScreen(
                viewModel = viewModel,
                onClick = { gameId ->
                    navController.navigate(Routes.details(gameId))
                }
            )
        }

        composable(
            route = Routes.DETAILS,
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) {

            val viewModel: GameDetailsViewModel = hiltViewModel()

            GameDetailsScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}