package com.example.homework3.presentation.screen.home

sealed interface HomeEvent {
    data object LoadTours: HomeEvent
}