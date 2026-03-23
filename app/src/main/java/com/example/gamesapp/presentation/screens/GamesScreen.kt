package com.example.gamesapp.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.gamesapp.domain.model.Game
import com.example.gamesapp.presentation.uiState.GamesUiState
import com.example.gamesapp.presentation.viewmodels.GamesViewModel
import com.example.gamesapp.common.utils.GenreUi
import com.example.gamesapp.common.theme.SelectedDefaultColor

@Composable
fun GamesScreen(
    viewModel: GamesViewModel,
    onClick: (Int) -> Unit
) {
    val state by viewModel.state.collectAsState()
    val listState = rememberLazyListState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(horizontal = 16.dp)
    ) {

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.searchQuery,
            onValueChange = viewModel::search,
            label = { Text("Search games") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors().copy(
                focusedTextColor = SelectedDefaultColor,
                focusedLabelColor = SelectedDefaultColor,
                focusedIndicatorColor = SelectedDefaultColor,
                cursorColor = SelectedDefaultColor
            )
        )
        Spacer(modifier = Modifier.height(12.dp))

        GenreChips(
            selectedGenre = state.selectedGenre,
            onGenreSelected = viewModel::selectGenre
        )

        Spacer(modifier = Modifier.height(12.dp))

        when {
            state.isLoading -> {
                FullScreenLoader()
            }

            state.error != null && state.games.isEmpty() -> {
                ErrorState(
                    message = state.error!!,
                    onRetry = { viewModel.loadGames() }
                )
            }

            state.games.isEmpty() -> {
                EmptyState()
            }

            else -> {
                GamesList(
                    state = state,
                    listState = listState,
                    onClick = onClick,
                    onLoadMore = { viewModel.loadGames() }
                )
            }
        }
    }
}

@Composable
fun GamesList(
    state: GamesUiState,
    listState: LazyListState,
    onClick: (Int) -> Unit,
    onLoadMore: () -> Unit
) {
    LazyColumn(
        state = listState,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(state.games.size) { index ->
            GameItem(state.games[index], onClick)
        }

        if (state.isPaginating) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
    }

    LaunchedEffect(listState) {
        snapshotFlow {
            listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
        }.collect { lastIndex ->
            if (lastIndex == state.games.lastIndex) {
                onLoadMore()
            }
        }
    }
}

@Composable
fun GameItem(
    game: Game,
    onClick: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(game.id) },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {

            AsyncImage(
                model = game.image,
                contentDescription = game.name,
                modifier = Modifier.size(100.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.fillMaxWidth()) {
                Text(text = game.name)
                Text(text = "⭐ ${game.rating}")
            }
        }
    }
}

@Composable
fun FullScreenLoader() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorState(
    message: String,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(message)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onRetry) {
            Text("Retry")
        }
    }
}

@Composable
fun EmptyState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("No games found 🎮")
    }
}

@Composable
fun GenreChips(
    selectedGenre: String,
    onGenreSelected: (String) -> Unit
) {
    val genres = remember {
        listOf(
            GenreUi("Action", "action"),
            GenreUi("RPG", "role-playing-games-rpg"),
            GenreUi("Shooter", "shooter"),
            GenreUi("Adventure", "adventure"),
            GenreUi("Sports", "sports"),
            GenreUi("Racing", "racing"),
            GenreUi("Strategy", "strategy"),
            GenreUi("Simulation", "simulation"),
            GenreUi("Puzzle", "puzzle"),
            GenreUi("Arcade", "arcade"),
            GenreUi("Platformer", "platformer"),
            GenreUi("Fighting", "fighting"),
            GenreUi("Family", "family"),
            GenreUi("Casual", "casual"),
            GenreUi("Indie", "indie"),
            GenreUi("Massively Multiplayer", "massively-multiplayer")
        )
    }

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(genres.size) { index ->

            val isSelected = genres[index].slug == selectedGenre

            FilterChip(
                selected = isSelected,
                onClick = { onGenreSelected(genres[index].slug) },
                label = { Text(genres[index].name) },
                colors = FilterChipDefaults.filterChipColors().copy(
                    selectedLabelColor = Color.White,
                    disabledLabelColor = Color.DarkGray,
                    selectedContainerColor = SelectedDefaultColor
                )
            )
        }
    }
}