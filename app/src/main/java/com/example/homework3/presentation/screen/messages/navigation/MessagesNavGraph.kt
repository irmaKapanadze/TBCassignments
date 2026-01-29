package com.example.homework3.presentation.screen.messages.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.homework3.presentation.screen.messages.MessagesScreen
import kotlinx.serialization.Serializable

@Serializable
data object MessagesTabRoute

fun NavGraphBuilder.messagesNavGraph() {
    composable<MessagesTabRoute> {
        MessagesScreen()
    }
}