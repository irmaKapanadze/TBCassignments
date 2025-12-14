package com.example.tbc_projects.presentation.screen.home_fragment

sealed class HomeEvent {
    data object ClickOnLogIn : HomeEvent()
    data object ClickOnRegister : HomeEvent()
}