package com.example.homework3.presentation.screen.home

sealed interface HomeSideEffect {
    data class ShowMessage(val message:String): HomeSideEffect
}