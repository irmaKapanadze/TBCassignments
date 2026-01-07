package com.example.homework3.data.remote.mapper.register

import com.example.homework3.data.remote.model.register.RegisterRequestDto
import com.example.homework3.data.remote.model.register.RegisterResponseDto
import com.example.homework3.domain.model.register.RegisterRequest
import com.example.homework3.domain.model.register.RegisterResponse

fun RegisterRequest.toDto(): RegisterRequestDto {
    return RegisterRequestDto(
        email = this.email,
        password = this.password
    )
}

fun RegisterResponseDto.toDomain(): RegisterResponse {
    return RegisterResponse(
        id = this.id,
        token = this.token
    )
}