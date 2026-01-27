package com.example.homework3.presentation.screen.profile

sealed interface ProfileSideEffect {
    data object OpenGallery : ProfileSideEffect
    object OpenCamera : ProfileSideEffect
    object RequestCameraPermission : ProfileSideEffect
}
