package com.example.homework3.presentation.screen.splash

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.DatastoreKeys
import com.example.homework3.domain.usecase.datastore.GetPreferencesUseCase
import com.example.homework3.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(private val userTokenUseCase: GetPreferencesUseCase) :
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
            userTokenUseCase(
                DatastoreKeys.USER_TOKEN,
                ""
            ).collect { token ->

                if (token.isNotEmpty()) {
                    emitSideEffect(SplashSideEffect.NavigateToHome)
                } else {
                    emitSideEffect(SplashSideEffect.NavigateToMenu)
                }
            }
        }
    }

    private fun stopSplash() {
        job?.cancel()
    }
}