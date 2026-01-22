package com.example.homework3.presentation.screen.home.mapper

import com.example.homework3.domain.model.Order
import com.example.homework3.domain.model.OrderResponse
import com.example.homework3.presentation.screen.home.model.OrderResponseUi
import com.example.homework3.presentation.screen.home.model.OrderUi

fun Order.toUi(): OrderUi {
    return OrderUi(
        this.orderNumber,
        this.trackingNumber,
        this.status,
        this.quantity,
        this.date,
        this.subtotal
    )
}
fun OrderResponse.toUi(): OrderResponseUi{
    return OrderResponseUi(
        this.data.map {
            it.toUi()
        }
    )
}