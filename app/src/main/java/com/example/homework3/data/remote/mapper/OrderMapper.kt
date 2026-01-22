package com.example.homework3.data.remote.mapper

import com.example.homework3.data.remote.model.OrderDto
import com.example.homework3.data.remote.model.OrderResponseDto
import com.example.homework3.domain.model.Order
import com.example.homework3.domain.model.OrderResponse

fun OrderDto.toDomain(): Order {
    return Order(
        this.orderNumber,
        this.trackingNumber,
        this.status,
        this.quantity,
        this.date,
        this.subtotal
    )
}

fun OrderResponseDto.toDomain(): OrderResponse {
    return OrderResponse(
        this.orders.map {
            it.toDomain()
        }
    )
}