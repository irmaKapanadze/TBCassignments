package com.example.homework3.presentation.screen.splash.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.homework3.presentation.screen.home.navigation.HomeTabRoute
import com.example.homework3.presentation.screen.splash.SplashScreen
import kotlinx.serialization.Serializable

@Serializable
data object SplashRoute

fun NavGraphBuilder.splashNavGraph(
    navController: NavController,
) {
    composable<SplashRoute> {
        SplashScreen(
            onNavigateHome = {
                navController.navigate(HomeTabRoute) {
                    popUpTo(SplashRoute) { inclusive = true }
                }
            }
        )
    }
}