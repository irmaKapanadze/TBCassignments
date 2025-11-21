package com.example.homework3.presentation.chats

sealed interface HomeSideEffect {
    data class ShowError(val message: String) : HomeSideEffect
}