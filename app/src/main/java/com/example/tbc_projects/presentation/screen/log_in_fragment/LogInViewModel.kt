package com.example.tbc_projects.presentation.screen.log_in_fragment

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.tbc_projects.domain.use_case.LogInUseCase
import com.example.tbc_projects.presentation.common.BaseViewModel
import com.example.tbc_projects.presentation.screen.register_fragment.RegisterSideEffect
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LogInViewModel @Inject constructor(
    private val logInUseCase: LogInUseCase,
) : BaseViewModel<LogInState>(LogInState()) {
    private var logInJob: Job? = null
    private val _sideEffect = Channel<LogInSideEffect>(Channel.BUFFERED)
    val sideEffect = _sideEffect.receiveAsFlow()
    fun onEvent(event: LogInEvent) {
        when (event) {
            is LogInEvent.Submit -> {
                handleSubmit(event)
            }

            is LogInEvent.OnBackClick -> {
                handleBackClick()
            }

            is LogInEvent.OnSwitchClick -> {
                handleSwitchClick()
            }
        }
    }

    private fun handleSubmit(event: LogInEvent.Submit) {
        logInJob = viewModelScope.launch {
            updateState {
                copy(isLoading = true, error = null)
            }
            val result = logInUseCase(
                email = event.email,
                password = event.password
            )
            result.onSuccess {
                Log.d("LOGIN_VM", "LOGIN SUCCESS")
                updateState {
                    copy(isLoading = false)
                }
                _sideEffect.send(LogInSideEffect.NavigateNext)
            }.onFailure { throwable ->
                Log.e("LOGIN_VM", "LOGIN FAILURE", throwable)
                updateState {
                    copy(isLoading = false)
                }
                _sideEffect.send(
                    LogInSideEffect.ShowError(
                        throwable.message ?: "Unknown error"
                    )
                )
            }
        }
    }

    private fun handleBackClick() {
        logInJob?.cancel()
        updateState { copy(isLoading = false) }
        viewModelScope.launch {
            _sideEffect.send(LogInSideEffect.NavigateBack)
        }
    }

    private fun handleSwitchClick() {
        logInJob?.cancel()
        updateState { copy(isLoading = false) }
        viewModelScope.launch {
            _sideEffect.send(LogInSideEffect.NavigateNext)
        }
    }
}