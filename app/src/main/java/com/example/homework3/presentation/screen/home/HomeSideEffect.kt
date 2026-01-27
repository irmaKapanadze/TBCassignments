package com.example.homework3.presentation.screen.home

sealed interface HomeSideEffect {
    data class ShowError(val error:String): HomeSideEffect
}