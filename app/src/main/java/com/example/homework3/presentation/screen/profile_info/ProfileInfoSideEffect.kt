package com.example.homework3.presentation.screen.profile_info

sealed interface ProfileInfoSideEffect {
    data object NavigateToLogIn : ProfileInfoSideEffect
    data object NavigateBack : ProfileInfoSideEffect
    data class ShowError(val message: String) : ProfileInfoSideEffect
}