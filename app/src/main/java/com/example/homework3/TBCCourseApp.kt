package com.example.homework3

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.homework3.presentation.screen.home.HomeScreen
import com.example.homework3.presentation.screen.login.LogInScreen
import com.example.homework3.presentation.screen.menu.MenuScreen
import com.example.homework3.presentation.screen.register.RegisterScreen
import com.example.homework3.presentation.screen.register_step2.RegisterStep2Screen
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

@Serializable
data class RegisterStep2Route(val email: String, val password: String)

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
            HomeScreen(onLogOutClick = {
                navController.navigate(MenuRoute) {
                    popUpTo(HomeRoute) {
                        inclusive = true
                    }
                    launchSingleTop = true
                }
            })
        }
        composable<MenuRoute> {
            MenuScreen({
                navController.navigate(LogInRoute)
            }, {
                navController.navigate(RegisterRoute)
            }
            )
        }
        composable<RegisterRoute> {
            RegisterScreen(
                onRegisterClick = { email, password ->
                    navController.navigate(RegisterStep2Route(email, password))
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        composable<RegisterStep2Route> { backStackEntry ->
            val args = backStackEntry.toRoute<RegisterStep2Route>()
            RegisterStep2Screen(
                email = args.email,
                password = args.password,
                onBackClick = {
                    navController.popBackStack()
                },
                onRegisterClick = {
                    navController.navigate(LogInRoute)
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