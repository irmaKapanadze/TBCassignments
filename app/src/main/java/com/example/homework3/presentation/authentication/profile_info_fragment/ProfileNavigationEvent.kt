package com.example.homework3.presentation.authentication.profile_info_fragment

sealed class ProfileNavigationEvent {
    object NavigateToLogin : ProfileNavigationEvent()
}