package com.example.tbc_projects.presentation.screen.splash_fragment

sealed interface SplashSideEffect {
    object NavigateToHome : SplashSideEffect
    object OpenLocationSettings : SplashSideEffect
}