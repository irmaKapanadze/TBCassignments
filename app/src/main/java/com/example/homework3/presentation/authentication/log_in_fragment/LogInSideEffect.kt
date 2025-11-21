package com.example.homework3.presentation.authentication.log_in_fragment

sealed interface LogInSideEffect {
    data object NavigateToHome : LogInSideEffect
    data class ShowError(val message: String) : LogInSideEffect
}