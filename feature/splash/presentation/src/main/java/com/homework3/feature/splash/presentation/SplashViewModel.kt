package com.homework3.feature.splash.presentation

import androidx.lifecycle.viewModelScope
import com.homework3.core.presentation.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor() :
    BaseViewModel<Unit, SplashEvent, SplashSideEffect>(Unit) {
    private var job: Job? = null
    override fun onEvent(event: SplashEvent) {
        when (event) {
            SplashEvent.OnStartSplash -> startSplash()
            SplashEvent.OnStopSplash -> stopSplash()
        }
    }

    private fun startSplash() {
        job = viewModelScope.launch {
            delay(2000L)
            emitSideEffect(SplashSideEffect.NavigateToHome)
        }
    }


    private fun stopSplash() {
        job?.cancel()
    }
}
