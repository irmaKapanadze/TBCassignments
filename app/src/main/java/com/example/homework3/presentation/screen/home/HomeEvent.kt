package com.example.homework3.presentation.screen.home

sealed interface HomeEvent {
    data object OnScreenStart : HomeEvent
    data class OnSearchFullName(val fullName:String): HomeEvent
}

