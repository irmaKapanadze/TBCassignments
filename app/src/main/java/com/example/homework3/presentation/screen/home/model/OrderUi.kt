package com.example.homework3.presentation.screen.home.model

data class OrderUi (
    val orderNumber:Int,
    val trackingNumber:String,
    val status:String,
    val quantity:Int,
    val date:Long,
    val subtotal: Int
)