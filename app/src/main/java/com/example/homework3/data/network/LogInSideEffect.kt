package com.example.homework3.data.network

sealed interface LogInSideEffect {
    data object NavigateToHome : LogInSideEffect
    data class ShowError(val message: String) : LogInSideEffect
}


