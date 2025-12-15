package com.example.tbc_projects.presentation.screen.splash_fragment

sealed class SplashSideEffect {
    data object NavigateToLogin : SplashSideEffect()
    data object NavigateToMain : SplashSideEffect()
}