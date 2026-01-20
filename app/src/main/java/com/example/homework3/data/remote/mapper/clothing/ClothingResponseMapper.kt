package com.example.homework3.data.remote.mapper.clothing

import com.example.homework3.data.remote.model.clothing.ClothingResponseDto
import com.example.homework3.domain.model.clothing.ClothingResponse

fun ClothingResponseDto.toDomain(): ClothingResponse {
    return ClothingResponse(
        clothes = this.clothes.map {
            it.toDomain()
        }
    )
}