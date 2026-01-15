package com.example.homework3.presentation.screen.home

sealed interface HomeSideEffect {
    data object NavigateToLogInPage: HomeSideEffect
    data object NavigateToRegisterPage: HomeSideEffect
}