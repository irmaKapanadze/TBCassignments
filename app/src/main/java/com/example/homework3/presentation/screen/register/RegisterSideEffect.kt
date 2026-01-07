package com.example.homework3.presentation.screen.register

sealed interface RegisterSideEffect {
    data object NavigateToLogIn : RegisterSideEffect
    data object NavigateBack : RegisterSideEffect
    data class ShowError(val errorMessage: String) : RegisterSideEffect
}