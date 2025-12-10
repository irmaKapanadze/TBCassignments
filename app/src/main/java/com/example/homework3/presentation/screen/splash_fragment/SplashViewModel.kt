package com.example.homework3.presentation.screen.splash_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class SplashViewModel : ViewModel() {
    private val _sideEffect = MutableSharedFlow<SplashSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()
    private var job: Job? = null
    fun onEvent(event: SplashEvent) {
        when (event) {
            SplashEvent.StartSplash -> startSplash()
        }
    }

    private fun startSplash() {
        job = viewModelScope.launch {
            delay(2000L)
            _sideEffect.emit(SplashSideEffect.NavigateToHome)
        }
    }

    fun onStopSplash() {
        job?.cancel()
    }
}
