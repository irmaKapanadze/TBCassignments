package com.example.homework3.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework3.presentation.screen.home.HomeScreen
import com.example.homework3.presentation.screen.login.LogInScreen
import com.example.homework3.presentation.screen.register.RegisterScreen
import com.example.homework3.presentation.screen.register.RegisterViewModel
import com.example.homework3.presentation.screen.register_step2.RegisterStep2Screen
import com.example.homework3.presentation.screen.splash.SplashScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }

        composable(Screen.Login.route) {
            LogInScreen(navController)
        }

        composable(Screen.Register.route) {
            RegisterScreen(navController)
        }

        composable(Screen.HomeScreen.route) {
            HomeScreen(navController)
        }

        composable(Screen.RegisterStep2.route){
            RegisterStep2Screen(navController)
        }
    }
}