package com.example.tbc_projects.data.mapper

import com.example.tbc_projects.data.models.UserDto
import com.example.tbc_projects.domain.models.User

fun UserDto.toDomain(): User {
    return User(
        name = this.name,
        email = this.email,
        gender = this.gender,
        password = this.password
    )
}