package com.example.homework3.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.homework3.presentation.screen.login.navigation.logInNavGraph
import com.example.homework3.presentation.screen.menu.navigation.menuNavGraph
import com.example.homework3.presentation.screen.register.navigation.registerNavGraph
import com.example.homework3.presentation.screen.splash.navigation.SplashRoute
import com.example.homework3.presentation.screen.splash.navigation.splashNavGraph
import kotlinx.serialization.Serializable
import com.example.homework3.presentation.screen.profile.navigation.ProfileRoute
import com.example.homework3.presentation.screen.profile.navigation.profileNavGraph

@Serializable
data object MainRoute

@Composable
fun TBCAppTheme() {
    val navController = rememberNavController()

    val showBottomBar =
        navController
            .currentBackStackEntryAsState()
            .value
            ?.destination
            ?.route == ProfileRoute::class.simpleName

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomBar(navController)
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = SplashRoute,
            modifier = Modifier.padding(padding)
        ) {
            splashNavGraph(navController)
            menuNavGraph(navController)
            logInNavGraph(navController)
            registerNavGraph(navController)
            navigation<MainRoute>(
                startDestination = ProfileRoute
            ) {
                profileNavGraph(navController)
            }
        }
    }
}
