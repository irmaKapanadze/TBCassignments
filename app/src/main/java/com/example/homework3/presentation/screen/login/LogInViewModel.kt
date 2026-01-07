package com.example.homework3.presentation.screen.login

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.datastore.PreferencesKey
import com.example.homework3.domain.use_case.datastore.SetPreferencesUseCase
import com.example.homework3.domain.use_case.login.LogInUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.login.mapper.toDomain
import com.example.homework3.presentation.screen.login.model.LogInRequestUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LogInViewModel @Inject constructor(
    private val logInUseCase: LogInUseCase,
    private val setPreferencesUseCase: SetPreferencesUseCase,
) : BaseViewModel<LogInState, LogInEvent, LogInSideEffect>(LogInState()) {
    private var currentEmail = ""
    private var currentPassword = ""
    override fun onEvent(event: LogInEvent) {
        when (event) {
            is LogInEvent.OnLogInClicked -> login(event.request)
            is LogInEvent.OnEmailChanged -> onEmailChanged(event.email)
            is LogInEvent.OnPasswordChanged -> onPasswordChanged(event.password)
            is LogInEvent.OnRememberMeChanged -> {
                updateState {
                    copy(rememberMe = event.checked)
                }
            }

            LogInEvent.OnRegisterClicked -> emitSideEffect(LogInSideEffect.NavigateToRegister)
        }
    }

    private fun onEmailChanged(email: String) {
        updateButtonState(email = email, password = currentPassword)
    }

    private fun onPasswordChanged(password: String) {
        updateButtonState(email = currentEmail, password = password)
    }

    private fun updateButtonState(email: String, password: String) {
        currentEmail = email
        currentPassword = password
        updateState {
            copy(
                isLogInEnabled = email.isNotBlank() && password.isNotBlank()
            )
        }
    }

    private fun login(request: LogInRequestUi) {
        viewModelScope.launch {
            logInUseCase(request.toDomain()).collect { resource ->
                when (resource) {
                    is Resource.Loader -> updateState { copy(isLoading = resource.isLoading) }
                    is Resource.Success -> {
                        val token = resource.data.token
                        setPreferencesUseCase(
                            PreferencesKey.USER_EMAIL,
                            request.email
                        )
                        if (state.value.rememberMe) {
                            setPreferencesUseCase(
                                PreferencesKey.AUTH_TOKEN,
                                token
                            )
                        }
                        emitSideEffect(LogInSideEffect.NavigateToHome)
                    }

                    is Resource.Error -> emitSideEffect(LogInSideEffect.ShowError(resource.errorMessage))
                }
            }
        }
    }
}