package com.example.homework3.data.remote.model.login

import kotlinx.serialization.Serializable

@Serializable
data class LogInResponseDto (
    val token:String
)