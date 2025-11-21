package com.example.homework3.data.network.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UsersListResponseDto(
    @SerialName("data")
    val data: List<UserDto>
)