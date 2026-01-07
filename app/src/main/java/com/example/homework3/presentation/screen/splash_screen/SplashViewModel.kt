package com.example.homework3.presentation.screen.splash_screen

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.use_case.datastore.GetPreferencesUseCase
import com.example.homework3.domain.use_case.datastore.PreferencesKey
import com.example.homework3.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val getPreferencesUseCase: GetPreferencesUseCase,
) :
    BaseViewModel<Unit, SplashEvent, SplashSideEffect>(
        initialState = Unit
    ) {
    private var job: Job? = null
    override fun onEvent(event: SplashEvent) {
        when (event) {
            SplashEvent.StopSplash -> onStopSplash()
            SplashEvent.StartSplash -> onStartSplash()
        }
    }

    private fun onStartSplash() {
        viewModelScope.launch {
            delay(2000L)
            val token = getPreferencesUseCase(
                PreferencesKey.AUTH_TOKEN,
                ""
            ).first()

            if (token.isBlank()) {
                emitSideEffect(SplashSideEffect.NavigateToLogin)
            } else {
                emitSideEffect(SplashSideEffect.NavigateToHome)
            }
        }
    }

    private fun onStopSplash() {
        job?.cancel()
    }
}
