package com.example.homework3.presentation.authentication.splash_fragment

sealed class SplashEvent() {
    data class CheckAuthentication(val repository: SplashFragmentRepository) : SplashEvent()
}
