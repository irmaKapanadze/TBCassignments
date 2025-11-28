package com.example.homework3.presentation.user_info.user_info_input

sealed interface UiSideEffects {
    data object NavigateToDisplayScreen : UiSideEffects
    data class ShowSnackBar(val message: String) : UiSideEffects
}