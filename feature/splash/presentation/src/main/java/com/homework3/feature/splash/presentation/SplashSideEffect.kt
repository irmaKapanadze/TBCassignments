package com.homework3.feature.splash.presentation

sealed interface SplashSideEffect {
    data object NavigateToHome: SplashSideEffect
}