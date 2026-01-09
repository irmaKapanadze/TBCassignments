package com.example.challenge.presentation.screen.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val authTokenFlow: Flow<String?>
) : ViewModel() {

    private var job: Job? = null
    private val _state = MutableStateFlow(SplashState())
    val state = _state.asStateFlow()

    private val _sideEffect = MutableSharedFlow<SplashSideEffect>()
    val sideEffect: SharedFlow<SplashSideEffect> = _sideEffect
    fun onEvent(event: SplashEvent) {
        when (event) {
            SplashEvent.OnStartSplash -> onStartSplash()
            SplashEvent.OnStopSplash -> onStopSplash()
        }
    }
    private fun onStartSplash() {
        job = viewModelScope.launch {
            _state.value = SplashState(isLoading = true)

            delay(2000L)

            val token = authTokenFlow.first()

            _state.value = SplashState(isLoading = false)

            if (token.isNullOrEmpty()) {
                _sideEffect.emit(SplashSideEffect.NavigateToLogin)
            } else {
                _sideEffect.emit(SplashSideEffect.NavigateToHome)
            }
        }
    }

    private fun onStopSplash() {
        job?.cancel()
        job = null
    }
}
data class SplashState(
    val isLoading: Boolean = false
)
sealed interface SplashEvent {
    object OnStartSplash : SplashEvent
    object OnStopSplash : SplashEvent
}
sealed interface SplashSideEffect {
    object NavigateToHome : SplashSideEffect
    object NavigateToLogin : SplashSideEffect
}


