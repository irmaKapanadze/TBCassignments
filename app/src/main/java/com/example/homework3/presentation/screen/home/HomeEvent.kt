package com.example.homework3.presentation.screen.home

sealed interface HomeEvent {
    data object OnScreenStart : HomeEvent
    data class OnStatusSelected(
        val status: String
    ) : HomeEvent
    data class OnDetailsClick(
        val orderId: String
    ) : HomeEvent
    data object CloseBottomSheet:HomeEvent
    data class OnStatusChange(
        val orderId: String,
        val newStatus: String
    ) : HomeEvent
    data class OnTempStatusSelected(val status: String) : HomeEvent
    data object Refresh : HomeEvent
}

