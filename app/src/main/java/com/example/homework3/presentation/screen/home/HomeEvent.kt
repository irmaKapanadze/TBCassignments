package com.example.homework3.presentation.screen.home

sealed interface HomeEvent {
    object OnScreenStart : HomeEvent
    data class OnCategorySelected(
        val id:Int,
    ) : HomeEvent
    data object Logout: HomeEvent
}
