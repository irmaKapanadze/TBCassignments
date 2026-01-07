package com.example.homework3.presentation.screen.login

import com.example.homework3.presentation.screen.login.model.LogInRequestUi

sealed interface LogInEvent {
    data class OnLogInClicked(val request: LogInRequestUi) : LogInEvent
    data object OnRegisterClicked : LogInEvent
    data class OnEmailChanged(val email: String) : LogInEvent
    data class OnPasswordChanged(val password: String) : LogInEvent
    data class OnRememberMeChanged(val checked: Boolean) : LogInEvent
}