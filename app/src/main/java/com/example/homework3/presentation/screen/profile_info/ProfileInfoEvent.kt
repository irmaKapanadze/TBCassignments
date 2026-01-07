package com.example.homework3.presentation.screen.profile_info

sealed interface ProfileInfoEvent {
    data object LogOut: ProfileInfoEvent
    data object OnBackClicked: ProfileInfoEvent
}