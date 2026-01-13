package com.example.homework3.presentation.screen.home

import android.net.Uri

sealed interface HomeEvent {
    data object OnAddPictureClick : HomeEvent
    data object OnPickFromCamera : HomeEvent
    data object OnPickFromGallery : HomeEvent
    data object OnUploadClick : HomeEvent
    data class OnImagePicked(val uri: Uri) : HomeEvent
}
