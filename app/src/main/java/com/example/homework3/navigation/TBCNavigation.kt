package com.example.homework3.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.homework3.core.design.general.TBCAppScaffold
import com.homework3.feature.field.field.presentation.navigation.HomeTabRoute
import com.homework3.feature.field.field.presentation.navigation.homeNavGraph
import com.homework3.feature.splash.presentation.navigation.SplashRoute
import com.homework3.feature.splash.presentation.navigation.splashNavGraph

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
