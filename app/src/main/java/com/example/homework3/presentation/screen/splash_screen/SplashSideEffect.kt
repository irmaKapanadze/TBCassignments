package com.example.homework3.presentation.screen.splash_screen

sealed interface SplashSideEffect {
    object NavigateToHome : SplashSideEffect
    object NavigateToLogin : SplashSideEffect
}
