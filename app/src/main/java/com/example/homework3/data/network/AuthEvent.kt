package com.example.homework3.data.network


sealed class AuthEvent {
    data class LogIn(val email:String,val password:String):AuthEvent()
}