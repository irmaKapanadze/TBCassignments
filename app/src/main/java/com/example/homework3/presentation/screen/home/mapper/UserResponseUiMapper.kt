package com.example.homework3.presentation.screen.home.mapper

import com.example.homework3.domain.model.user.UserResponse
import com.example.homework3.presentation.screen.home.model.UserResponseUi

fun UserResponse.toPresentation(): UserResponseUi{
    return UserResponseUi(
        page = this.page,
        perPage = this.perPage,
        total = this.total,
        totalPages = this.totalPages
    )
}