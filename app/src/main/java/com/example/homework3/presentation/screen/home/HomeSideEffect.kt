package com.example.homework3.presentation.screen.home

sealed interface HomeSideEffect {
    data object OpenPickImageBottomSheet : HomeSideEffect
    data object LaunchCamera : HomeSideEffect
    data object LaunchGallery : HomeSideEffect
    data class ShowError(val error: String) : HomeSideEffect
}