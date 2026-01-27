package com.example.homework3

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework3.presentation.screen.favorites.FavoritesScreen
import com.example.homework3.presentation.screen.home.HomeScreen
import com.example.homework3.presentation.screen.messages.MessagesScreen
import kotlinx.serialization.Serializable

@Serializable
data object HomeTabRoute

@Serializable
data object MessagesTabRoute

@Serializable
data object FavoritesTabRoute


@Composable
fun HomeRootNavigation(
    snackBarHostState: SnackbarHostState,
) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController)
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = HomeTabRoute,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable<HomeTabRoute> {
                HomeScreen(snackBarHostState = snackBarHostState)
            }
            composable<MessagesTabRoute> {
                MessagesScreen()
            }
            composable<FavoritesTabRoute> {
                FavoritesScreen()
            }
        }
    }
}
