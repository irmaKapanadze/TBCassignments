package com.example.homework3.presentation.screen.login

sealed interface LogInSideEffect {
    data object NavigateToHome : LogInSideEffect
    data object NavigateToRegister : LogInSideEffect
    data class ShowError(val errorMessage: String) : LogInSideEffect
}