package com.example.tbc_projects.presentation.screen.splash_fragment

sealed interface SplashEvent {
    object StartSplash : SplashEvent
    object ReturnedFromSettings : SplashEvent
    object Paused : SplashEvent
}
