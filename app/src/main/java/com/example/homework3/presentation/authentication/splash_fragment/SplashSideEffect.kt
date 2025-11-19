package com.example.homework3.presentation.authentication.splash_fragment

sealed interface SplashSideEffect {
    data object NavigateToHome : SplashSideEffect
    data object NavigateToLogin : SplashSideEffect
}