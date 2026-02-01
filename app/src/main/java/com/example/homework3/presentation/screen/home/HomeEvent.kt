package com.example.homework3.presentation.screen.home

sealed interface HomeEvent {
    data object LoadScreen:HomeEvent
    data class OnFieldValueChange(
        val fieldId: Int,
        val value: String
    ) : HomeEvent
    data object OnSubmit : HomeEvent
}