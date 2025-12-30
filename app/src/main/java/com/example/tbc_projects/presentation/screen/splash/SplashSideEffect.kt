package com.example.tbc_projects.presentation.screen.splash

sealed class SplashSideEffect {
    data object NavigateToMain : SplashSideEffect()
}
