package com.example.homework3.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class MessageResponseDto(
    val messages: List<MessageDto>
)