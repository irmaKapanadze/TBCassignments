package com.example.homework3.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RegisterResponseDto (
    @SerialName("id")
    val id:String,
    @SerialName("token")
    val token:String
)