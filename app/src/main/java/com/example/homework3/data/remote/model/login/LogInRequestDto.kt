package com.example.homework3.data.remote.model.login

import kotlinx.serialization.Serializable

@Serializable
data class LogInRequestDto(
    val email:String,
    val password:String
)