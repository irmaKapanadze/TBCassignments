package com.example.homework3.presentation.screen

import com.example.homework3.presentation.screen.models.UserPresentation

data class UsersState(
    val users: List<UserPresentation> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
)
