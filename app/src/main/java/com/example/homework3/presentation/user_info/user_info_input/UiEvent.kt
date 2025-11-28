package com.example.homework3.presentation.user_info.user_info_input

sealed interface UiEvent {
    data class SaveButtonClicked(val name: String, val lastName: String, val email: String) :
        UiEvent

    data object ReadDataButtonClicked : UiEvent
}