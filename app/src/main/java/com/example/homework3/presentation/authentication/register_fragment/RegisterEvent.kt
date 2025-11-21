package com.example.homework3.presentation.authentication.register_fragment

sealed class RegisterEvent {
    data class Register(val email: String, val password: String) :
        RegisterEvent()
}