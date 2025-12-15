package com.example.tbc_projects.presentation.screen.splash_fragment

import androidx.lifecycle.viewModelScope
import com.example.tbc_projects.domain.util.LocationChecker
import com.example.tbc_projects.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val locationChecker: LocationChecker,
) : BaseViewModel<SplashState, SplashEvent, SplashSideEffect>(
    SplashState()
) {
    private var job: Job? = null
    fun onEvent(event: SplashEvent) {
        when (event) {
            SplashEvent.StartSplash -> startSplash()
            SplashEvent.ReturnedFromSettings -> checkLocation()
            SplashEvent.Paused -> pauseInternal()
        }
    }

    private fun startSplash() {
        job?.cancel()
        job = viewModelScope.launch {
            delay(2000L)
            if (locationChecker.isLocationEnabled()) {
                sendSideEffect(SplashSideEffect.NavigateToHome)
            } else {
                sendSideEffect(SplashSideEffect.OpenLocationSettings)
            }
        }
    }

    private fun checkLocation() {
        if (locationChecker.isLocationEnabled()) {
            sendSideEffect(SplashSideEffect.NavigateToHome)
        } else {
            sendSideEffect(SplashSideEffect.OpenLocationSettings)
        }
    }

    private fun pauseInternal() {
        job?.cancel()
        job = null
    }
}
