package com.example.tbc_projects.presentation.screen.splash_fragment

sealed class SplashEvent {
    data object CheckSession : SplashEvent()
    data object OnStopSplash: SplashEvent()
}