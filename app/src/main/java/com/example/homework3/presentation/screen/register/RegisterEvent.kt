package com.example.homework3.presentation.screen.register

import com.example.homework3.presentation.screen.register.model.RegisterRequestUi

sealed interface RegisterEvent {
    data class OnRegisterClicked(val requestUi: RegisterRequestUi) : RegisterEvent
    data object OnBackClicked : RegisterEvent
}