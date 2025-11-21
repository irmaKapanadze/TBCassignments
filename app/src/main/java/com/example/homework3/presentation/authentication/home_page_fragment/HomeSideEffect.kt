package com.example.homework3.presentation.authentication.home_page_fragment

sealed interface HomeSideEffect {
    data class ShowError(val message: String) : HomeSideEffect
}