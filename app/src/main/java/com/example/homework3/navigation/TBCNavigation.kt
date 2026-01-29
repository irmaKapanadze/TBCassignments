package com.example.homework3.navigation

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.homework3.presentation.screen.favorites.navigation.FavoritesTabRoute
import com.example.homework3.presentation.screen.favorites.navigation.favoritesNavGraph
import com.example.homework3.presentation.screen.home.navigation.HomeTabRoute
import com.example.homework3.presentation.screen.home.navigation.homeNavGraph
import com.example.homework3.presentation.screen.messages.navigation.MessagesTabRoute
import com.example.homework3.presentation.screen.messages.navigation.messagesNavGraph
import com.example.homework3.presentation.screen.splash.navigation.SplashRoute
import com.example.homework3.presentation.screen.splash.navigation.splashNavGraph

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun TBCAppTheme() {
    val navController = rememberNavController()
    val backStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry.value?.destination?.route

    val showBottomBar = currentRoute in listOf(
        HomeTabRoute::class.qualifiedName,
        MessagesTabRoute::class.qualifiedName,
        FavoritesTabRoute::class.qualifiedName
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomNavigationBar(navController)
            }
        }
    ) {
        NavHost(
            navController = navController,
            startDestination = SplashRoute
        ) {
            splashNavGraph(navController)
            homeNavGraph()
            messagesNavGraph()
            favoritesNavGraph()
        }
    }
}
