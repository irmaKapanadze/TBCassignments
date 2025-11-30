package com.example.homework3.data.mapper

import com.example.homework3.data.network.models.RegisterRequestDto
import com.example.homework3.data.network.models.RegisterResponseDto
import com.example.homework3.domain.model.RegisterRequest
import com.example.homework3.domain.model.RegisterResponse
import com.example.homework3.presentation.authentication.register_fragment.RegisterUiModel

fun RegisterRequestDto.toDomain(): RegisterRequest{
    return RegisterRequest(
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
fun RegisterRequest.toDto(): RegisterRequestDto {
    return RegisterRequestDto(
        email = this.email,
        password = this.password
    )
}
fun RegisterResponse.toUiModel(): RegisterUiModel {
    return RegisterUiModel(
        userId = this.id,
        token = this.token
    )
}