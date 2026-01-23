package com.example.homework3.presentation.screen.home

import com.example.homework3.domain.model.Message

fun testOrder(
    trackingNumber: String,
    status: String,
): Message {
    return Message(
        trackingNumber = trackingNumber,
        status = status,
        date = System.currentTimeMillis(),
        orderNumber = 150,
        quantity = 1,
        subtotal = 78
    )
}
