package com.example.tbc_projects.presentation.screen.splash_fragment

import androidx.lifecycle.viewModelScope
import com.example.tbc_projects.domain.use_case.CheckUserSessionUseCase
import com.example.tbc_projects.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val checkUserSessionUseCase: CheckUserSessionUseCase,
) : BaseViewModel<SplashState>(
    initialState = SplashState(isLoading = true)
) {
    private var job: Job?=null
    fun onEvent(event: SplashEvent) {
        when (event) {
            SplashEvent.CheckSession -> checkSession()
            SplashEvent.OnStopSplash->onStopSplash()
        }
    }
    private fun checkSession() {
        viewModelScope.launch {
            updateState { copy(isLoading = true) }

            val isLoggedIn = checkUserSessionUseCase()
            delay(2000L)
            if (isLoggedIn) {
                sendSideEffect(SplashSideEffect.NavigateToMain)
            } else {
                sendSideEffect(SplashSideEffect.NavigateToLogin)
            }
        }
    }
    private fun onStopSplash(){
        job?.cancel()
    }
}