package com.example.tbc_projects.presentation.screen.log_in_fragment

sealed class LogInEvent {
    data class Submit(
        val email: String,
        val password: String,
    ) : LogInEvent()

    data object OnSwitchClick : LogInEvent()
    data object OnBackClick : LogInEvent()
}


