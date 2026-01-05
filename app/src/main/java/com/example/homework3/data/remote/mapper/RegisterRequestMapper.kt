package com.example.homework3.data.remote.mapper

import com.example.homework3.data.remote.model.RegisterRequestDto
import com.example.homework3.domain.model.RegisterRequest

fun RegisterRequest.toDto(): RegisterRequestDto {
    return RegisterRequestDto(
        email = this.email,
        password = this.password
    )
}