package com.example.homework3.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class OrderDto(
    val orderNumber:Int,
    val trackingNumber:String,
    val status:String,
    val quantity:Int,
    val date:Long,
    val subtotal: Int
)