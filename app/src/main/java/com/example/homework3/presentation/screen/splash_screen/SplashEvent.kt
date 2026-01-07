package com.example.homework3.presentation.screen.splash_screen

sealed interface SplashEvent {
    data object StartSplash : SplashEvent
    data object StopSplash : SplashEvent
}