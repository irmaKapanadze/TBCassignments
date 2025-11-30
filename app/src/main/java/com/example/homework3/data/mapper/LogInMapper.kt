package com.example.homework3.data.mapper

import com.example.homework3.data.network.models.LogInRequestDto
import com.example.homework3.data.network.models.LogInResponseDto
import com.example.homework3.domain.model.LogInRequest
import com.example.homework3.domain.model.LogInResponse
import com.example.homework3.presentation.authentication.log_in_fragment.LogInUiModel

fun LogInRequestDto.toDomain(): LogInRequest{
    return LogInRequest(
        email = this.email,
        password = this.password
    )
}
fun LogInResponseDto.toDomain(): LogInResponse {
    return LogInResponse(
        token = this.token
    )
}
fun LogInRequest.toDto(): LogInRequestDto {
    return LogInRequestDto(
        email = this.email,
        password = this.password
    )
}
fun LogInResponse.toUiModel(): LogInUiModel {
    return LogInUiModel(
        token = this.token
    )
}