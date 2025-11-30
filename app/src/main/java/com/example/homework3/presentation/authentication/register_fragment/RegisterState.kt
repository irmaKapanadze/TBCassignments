package com.example.homework3.presentation.authentication.register_fragment

data class RegisterState(
    val loading: Boolean = false,
    val success: RegisterUiModel? = null,
    val error: String? = null
)