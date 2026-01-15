package com.example.homework3.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object RegisterStep2 : Screen("register_step2")
    object HomeScreen : Screen("home")
}
