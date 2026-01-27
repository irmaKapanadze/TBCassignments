package com.example.homework3.presentation.screen.profile

import android.net.Uri

sealed interface ProfileEvent {
    data object OnEditProfilePictureClick : ProfileEvent
    data class OnImageSelected(val uri: Uri) : ProfileEvent
    object OnCameraSelected : ProfileEvent
}