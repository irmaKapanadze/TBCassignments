package com.homework3.feature.splash.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.homework3.feature.field.field.presentation.navigation.HomeTabRoute
import kotlinx.serialization.Serializable

@Serializable
data object SplashRoute

fun NavGraphBuilder.splashNavGraph(
    navController: NavController,
) {
    composable<SplashRoute> {
        _root_ide_package_.com.homework3.feature.splash.presentation.SplashScreen(
            onNavigateHome = {
                navController.navigate(HomeTabRoute) {
                    popUpTo(SplashRoute) { inclusive = true }
                }
            }
        )
    }
}