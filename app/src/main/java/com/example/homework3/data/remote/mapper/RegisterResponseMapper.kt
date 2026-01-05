package com.example.homework3.data.remote.mapper

import com.example.homework3.data.remote.model.RegisterResponseDto
import com.example.homework3.domain.model.RegisterResponse

fun RegisterResponseDto.toDomain(): RegisterResponse{
    return RegisterResponse(
        id=this.id,
        token=this.token
    )
}