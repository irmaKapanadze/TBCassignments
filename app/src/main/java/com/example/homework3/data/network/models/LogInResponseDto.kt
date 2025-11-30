package com.example.homework3.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class LogInResponseDto(
    val token: String
)