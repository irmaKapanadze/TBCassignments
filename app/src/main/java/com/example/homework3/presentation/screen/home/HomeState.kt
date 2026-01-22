package com.example.homework3.presentation.screen.home

import com.example.homework3.presentation.screen.home.model.OrderUi

data class HomeState(
    val orders: List<OrderUi> = emptyList(),
    val isLoading:Boolean=false,
    val statuses: List<String> = listOf("Pending", "Delivered", "Canceled"),
    val selectedStatus: String = "Pending",
    val showBottomSheet:Boolean=false,
    val selectedOrder:String="",
    val tempSelectedStatus: String = ""
)
