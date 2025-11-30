package com.example.homework3.presentation.authentication.users_fragment

sealed interface UsersSideEffect {
    data class ShowError(val message: String) : UsersSideEffect
}