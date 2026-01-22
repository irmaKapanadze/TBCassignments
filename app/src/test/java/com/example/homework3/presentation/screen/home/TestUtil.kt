package com.example.homework3.presentation.screen.home

import com.example.homework3.domain.model.Order

fun testOrder(
    trackingNumber: String,
    status: String,
): Order {
    return Order(
        trackingNumber = trackingNumber,
        status = status,
        date = System.currentTimeMillis(),
        orderNumber = 150,
        quantity = 1,
        subtotal = 78
    )
}
