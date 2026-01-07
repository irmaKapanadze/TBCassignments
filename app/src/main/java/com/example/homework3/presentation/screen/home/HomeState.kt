package com.example.homework3.presentation.screen.home

import com.example.homework3.presentation.screen.home.model.UserUi

data class HomeState(
    val users: List<UserUi> = emptyList(),
    val isLoading: Boolean = false
)
