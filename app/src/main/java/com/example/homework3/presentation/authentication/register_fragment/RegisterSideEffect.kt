package com.example.homework3.presentation.authentication.register_fragment

sealed interface RegisterSideEffect {
    data class NavigateToLogIn(val email: String, val password: String) : RegisterSideEffect
    data class ShowError(val message: String) : RegisterSideEffect
}