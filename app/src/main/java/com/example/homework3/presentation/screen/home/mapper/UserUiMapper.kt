package com.example.homework3.presentation.screen.home.mapper

import com.example.homework3.domain.model.user.User
import com.example.homework3.presentation.screen.home.model.UserUi

fun User.toPresentation(): UserUi {
    return UserUi(
        id = this.id,
        email = this.email,
        firstName = this.firstName,
        lastName = this.lastName,
        avatar = this.avatar
    )
}