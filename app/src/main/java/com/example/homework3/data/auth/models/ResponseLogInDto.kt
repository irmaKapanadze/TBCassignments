package com.example.homework3.data.auth.models

import kotlinx.serialization.Serializable

@Serializable
data class ResponseLogInDto(
    val token:String
)