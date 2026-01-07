package com.example.homework3.presentation.screen.login

data class LogInState(
    val isLoading: Boolean = false,
    val isLogInEnabled: Boolean = false,
    val errorMessage: String? = null,
    val rememberMe: Boolean = false,
)