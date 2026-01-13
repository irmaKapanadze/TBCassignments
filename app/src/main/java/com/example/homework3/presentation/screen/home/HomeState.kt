package com.example.homework3.presentation.screen.home

data class HomeState(
    val selectedImageUri: android.net.Uri? = null,
    val uploadedUrl: String? = null,
    val isLoading: Boolean = false
)