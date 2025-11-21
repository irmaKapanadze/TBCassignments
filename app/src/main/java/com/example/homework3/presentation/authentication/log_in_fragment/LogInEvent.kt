package com.example.homework3.presentation.authentication.log_in_fragment

sealed class LogInEvent {
    data class LogIn(val email: String, val password: String, val rememberMe: Boolean) :
        LogInEvent()
}