package com.example.homework3.domain.model

data class Order(
    val orderNumber:Int,
    val trackingNumber:String,
    val status:String,
    val quantity:Int,
    val date:Long,
    val subtotal: Int
)