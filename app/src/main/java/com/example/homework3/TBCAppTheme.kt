package com.example.homework3

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework3.presentation.screen.home.HomeScreen
import com.example.homework3.presentation.screen.login.LogInScreen
import com.example.homework3.presentation.screen.menu.MenuScreen
import com.example.homework3.presentation.screen.register.RegisterScreen
import com.example.homework3.presentation.screen.splash.SplashScreen
import kotlinx.serialization.Serializable

@Serializable
data object HomeRoute

@Serializable
data object SplashRoute

@Serializable
data object MenuRoute

@Serializable
data object LogInRoute

@Serializable
data object RegisterRoute

@Composable
fun TBCAppTheme() {
    val navController = rememberNavController()
    NavHost(navController, SplashRoute) {
        composable<SplashRoute> {
            SplashScreen(
                onNavigateMenu = {
                    navController.navigate(MenuRoute){
                        popUpTo(SplashRoute) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateHome = {
                    navController.navigate(HomeRoute){
                        popUpTo(SplashRoute) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable<HomeRoute> {
            HomeScreen(
                /*onLogOutClick = {
                navController.navigate(MenuRoute) {
                    popUpTo(HomeRoute) {
                        inclusive = true
                    }
                    launchSingleTop = true
                }*/
            )
        }
        composable<MenuRoute> {
            MenuScreen({
                navController.navigate(LogInRoute)
            }, {
                navController.navigate(RegisterRoute)
            },
                {
                    navController.navigate(HomeRoute)
                }
            )
        }
        composable<RegisterRoute> {
            RegisterScreen(
                onRegisterClick = {
                    navController.navigate(LogInRoute)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        composable<LogInRoute> {
            LogInScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onLogInClick = {
                    navController.navigate(HomeRoute)
                }
            )
        }
    }
}
