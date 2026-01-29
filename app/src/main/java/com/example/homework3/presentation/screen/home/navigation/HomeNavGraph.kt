package com.example.homework3.presentation.screen.home.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.homework3.presentation.screen.home.HomeScreen
import kotlinx.serialization.Serializable

@Serializable
data object HomeTabRoute

fun NavGraphBuilder.homeNavGraph() {
    composable<HomeTabRoute> {
        HomeScreen()
    }
}