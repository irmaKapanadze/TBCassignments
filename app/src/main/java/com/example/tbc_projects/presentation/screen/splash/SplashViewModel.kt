package com.example.tbc_projects.presentation.screen.splash

import androidx.lifecycle.viewModelScope
import com.example.tbc_projects.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor() :
    BaseViewModel<SplashState, SplashEvent, SplashSideEffect>(
        initialState = SplashState(isLoading = true)
    ) {
    private var job: Job? = null
    override fun onEvent(event: SplashEvent) {
        when (event) {
            SplashEvent.OnStopSplash -> onStopSplash()
            SplashEvent.StartSplash -> onStartSplash()
        }
    }

    private fun onStartSplash() {
        viewModelScope.launch {
            updateState { copy(isLoading = true) }
            delay(2000L)
            emitSideEffect(SplashSideEffect.NavigateToMain)
        }
    }

    private fun onStopSplash() {
        job?.cancel()
    }
}
