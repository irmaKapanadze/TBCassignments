package com.example.homework3

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework3.presentation.screen.menu.MenuScreen
import kotlinx.serialization.Serializable

@Serializable
data object SplashRoute
@Serializable
data object MenuRoute
@Serializable
data object LogInRoute
@Serializable
data object RegisterRoute
@Serializable
data object RegisterStep2Route
@Composable
fun TBCAppTheme(){
    val navController= rememberNavController()
    NavHost(navController, MenuRoute) {
        composable<MenuRoute> {
            MenuScreen({},{})
        }
    }
}