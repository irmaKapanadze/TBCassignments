package com.example.homework3.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.homework3.presentation.screen.home.navigation.HomeTabRoute
import com.example.homework3.presentation.screen.home.navigation.homeNavGraph
import com.example.homework3.presentation.screen.splash.navigation.SplashRoute
import com.example.homework3.presentation.screen.splash.navigation.splashNavGraph
import com.example.homework3.ui.theme.general.TBCAppScaffold

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun TBCAppTheme() {
    val navController = rememberNavController()
    val backStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry.value?.destination?.route

    val showBottomBar = currentRoute in listOf(
        HomeTabRoute::class.qualifiedName
    )

    TBCAppScaffold(navController) {
        NavHost(
            navController = navController,
            startDestination = SplashRoute
        ) {
            splashNavGraph(navController)
            homeNavGraph()
        }
    }
}
