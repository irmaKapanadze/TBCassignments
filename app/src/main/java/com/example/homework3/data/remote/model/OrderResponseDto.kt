package com.example.homework3.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class OrderResponseDto(
    val orders: List<OrderDto>
)