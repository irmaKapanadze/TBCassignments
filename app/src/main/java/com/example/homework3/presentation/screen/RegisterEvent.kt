package com.example.homework3.presentation.screen

sealed interface RegisterEvent {
    data class OnRegisterClicked(val email:String,val username:String,val password1:String,val password2:String):RegisterEvent
    data object OnBackClicked: RegisterEvent
}