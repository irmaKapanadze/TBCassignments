package com.homework3.feature.field.field.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object HomeTabRoute

fun NavGraphBuilder.homeNavGraph() {
    composable<HomeTabRoute> {
        _root_ide_package_.com.homework3.feature.field.field.presentation.HomeScreen()
    }
}