package com.example.homework3.presentation.screen.register_step2


sealed interface RegisterStep2Event {
    data class OnUsernameChange(val username: String) : RegisterStep2Event
    data object OnBackButtonClick: RegisterStep2Event
    data class OnRegisterButtonClick(val email:String,val password:String,val username:String):
        RegisterStep2Event
}