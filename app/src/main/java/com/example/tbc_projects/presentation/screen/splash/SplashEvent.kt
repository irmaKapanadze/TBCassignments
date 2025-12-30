package com.example.tbc_projects.presentation.screen.splash

sealed class SplashEvent {
    data object StartSplash : SplashEvent()
    data object OnStopSplash : SplashEvent()
}
