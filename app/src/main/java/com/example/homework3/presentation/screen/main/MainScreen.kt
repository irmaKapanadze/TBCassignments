package com.example.homework3.presentation.screen.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework3.R
import com.example.homework3.presentation.screen.profile.ProfileScreen
import kotlinx.serialization.Serializable

@Serializable
data object ProfileRoute

@Composable
fun MainScreen() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = {
                        navController.navigate(ProfileRoute) {
                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(Icons.Default.Person, contentDescription = null)
                    },
                    label = { Text(stringResource(R.string.profile)) }
                )
            }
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
