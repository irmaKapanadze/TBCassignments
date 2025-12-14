package com.example.tbc_projects.presentation.screen.register_fragment

sealed class RegisterEvent {
    data class Submit(
        val name: String,
        val email: String,
        val gender: String,
        val password: String,
    ) : RegisterEvent()
    data object OnBackClick: RegisterEvent()
    data object OnSwitchClick:RegisterEvent()
}