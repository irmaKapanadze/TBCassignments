package com.example.homework3.presentation.authentication.splash_fragment

import com.example.homework3.data.auth.storage.AuthDataStore
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.asSharedFlow

class SplashFragmentRepository(private val authDataStore: AuthDataStore) {
    private val _navigationEffect = MutableSharedFlow<SplashSideEffect>()
    val navigationEffect = _navigationEffect.asSharedFlow()
    suspend fun checkUserAndEmitEffect() {
        delay(2000L)
        val token = authDataStore.readToken().firstOrNull()
        if (!token.isNullOrBlank()) {
            _navigationEffect.emit(SplashSideEffect.NavigateToHome)
        } else {
            _navigationEffect.emit(SplashSideEffect.NavigateToLogin)
        }
    }
}