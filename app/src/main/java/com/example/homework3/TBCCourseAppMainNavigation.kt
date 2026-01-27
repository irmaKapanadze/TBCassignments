package com.example.homework3

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework3.presentation.screen.home.HomeScreen
import com.example.homework3.presentation.screen.splash.SplashScreen
import kotlinx.serialization.Serializable
@Serializable
data object HomeRootRoute

@Serializable
data object SplashRoute

@Composable
fun TBCAppTheme(
    snackbarHostState: SnackbarHostState
) {
    val navController = rememberNavController()
    NavHost(navController, SplashRoute) {
        composable<SplashRoute> {
            SplashScreen(
                onNavigateHome = {
                    navController.navigate(HomeRootRoute) {
                        popUpTo(SplashRoute) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable<HomeRootRoute> {
            HomeRootNavigation(snackBarHostState = snackbarHostState)
        }
    }
}