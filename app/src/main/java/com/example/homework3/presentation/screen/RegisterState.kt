package com.example.homework3.presentation.screen

data class RegisterState(
    val isLoading: Boolean = false,
    val isRegisterEnabled: Boolean = false,
    val errorMessage: String? = null
)
