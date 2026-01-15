package com.example.homework3.presentation.screen.home

sealed interface HomeEvent {
    data object OnLogInClick: HomeEvent
    data object OnRegisterClick: HomeEvent
}