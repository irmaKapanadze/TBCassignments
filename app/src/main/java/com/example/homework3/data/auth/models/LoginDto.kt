package com.example.homework3.data.auth.models

import kotlinx.serialization.Serializable

@Serializable
data class LoginDto (
    val token:String
)