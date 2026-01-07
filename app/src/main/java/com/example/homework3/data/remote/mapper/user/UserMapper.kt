package com.example.homework3.data.remote.mapper.user

import com.example.homework3.data.remote.model.user.UserDto
import com.example.homework3.data.remote.model.user.UserResponseDto
import com.example.homework3.domain.model.user.User
import com.example.homework3.domain.model.user.UserResponse

fun UserDto.toDomain(): User {
    return User(
        id = this.id,
        email = this.email,
        firstName = this.firstName,
        lastName = this.lastName,
        avatar = this.avatar
    )
}