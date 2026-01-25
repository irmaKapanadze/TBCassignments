package com.example.homework3.presentation.screen.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework3.BottomNavigationBar
import kotlinx.serialization.Serializable

@Serializable
data object ProfileRoute

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController)
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = ProfileRoute,
            modifier = Modifier.padding(padding)
        ) {
            composable<ProfileRoute> {
                ProfileScreen()
            }
        }
    }
}
