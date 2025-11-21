package com.example.homework3.presentation.authentication.home_page_fragment

import com.example.homework3.data.network.models.UserDto

data class HomeState(
    val isLoading: Boolean = false,
    val users: List<UserDto> = emptyList()
)