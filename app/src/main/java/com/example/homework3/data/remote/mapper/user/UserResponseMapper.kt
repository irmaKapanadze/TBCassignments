package com.example.homework3.data.remote.mapper.user

import com.example.homework3.data.remote.model.user.UserResponseDto
import com.example.homework3.domain.model.user.UserResponse

fun UserResponseDto.toDomain(): UserResponse {
    return UserResponse(
        page = this.page,
        perPage = this.perPage,
        total = this.total,
        totalPages = this.totalPages,
        data = this.data.map { it.toDomain() }
    )
}
