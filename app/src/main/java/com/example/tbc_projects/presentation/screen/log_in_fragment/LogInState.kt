package com.example.tbc_projects.presentation.screen.log_in_fragment

data class LogInState(
    val isLoading: Boolean = false,
    val success: Boolean = false,
    val error: String? = null,
)