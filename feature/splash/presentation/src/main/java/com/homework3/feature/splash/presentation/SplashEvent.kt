package com.homework3.feature.splash.presentation

sealed interface SplashEvent {
    data object OnStartSplash: SplashEvent
    data object OnStopSplash:SplashEvent
}