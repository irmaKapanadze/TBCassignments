package com.example.homework3.presentation.screen.register

sealed interface RegisterEvent {
    data class OnEmailChange(val email: String) : RegisterEvent
    data class OnPasswordChange(val password: String) : RegisterEvent
    data object OnBackButtonClick: RegisterEvent
    data class OnNextButtonClick(val email:String,val password:String): RegisterEvent
}

