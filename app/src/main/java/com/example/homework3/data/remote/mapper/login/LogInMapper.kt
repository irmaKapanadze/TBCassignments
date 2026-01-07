package com.example.homework3.data.remote.mapper.login

import com.example.homework3.data.remote.model.login.LogInRequestDto
import com.example.homework3.data.remote.model.login.LogInResponseDto
import com.example.homework3.domain.model.login.LogInRequest
import com.example.homework3.domain.model.login.LogInResponse

fun LogInRequest.toDto(): LogInRequestDto {
    return LogInRequestDto(
        email = this.email,
        password = this.password
    )
}

fun LogInResponseDto.toDomain(): LogInResponse {
    return LogInResponse(
        token = this.token
    )
}