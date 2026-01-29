package com.example.homework3.presentation.screen.favorites.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.homework3.presentation.screen.favorites.FavoritesScreen
import kotlinx.serialization.Serializable

@Serializable
data object FavoritesTabRoute

fun NavGraphBuilder.favoritesNavGraph(){
    composable<FavoritesTabRoute>{
        FavoritesScreen()
    }
}