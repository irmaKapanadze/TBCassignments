package com.example.homework3.presentation.screen.home

sealed interface HomeSideEffect {
    data class ShowError(
        val message: String
    ) : HomeSideEffect
    data object  NavigateToHome: HomeSideEffect
}