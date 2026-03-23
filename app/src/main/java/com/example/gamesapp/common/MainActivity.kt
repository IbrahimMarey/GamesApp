package com.example.gamesapp.common

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.gamesapp.common.navigation.AppNavGraph
import com.example.gamesapp.common.theme.GamesAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GamesAppTheme {
                AppNavGraph()
            }
        }
    }
}