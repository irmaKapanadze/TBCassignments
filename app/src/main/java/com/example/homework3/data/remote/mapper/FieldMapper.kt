package com.example.homework3.data.remote.mapper

import com.example.homework3.data.remote.model.FieldDto
import com.example.homework3.domain.model.Field

fun FieldDto.toDomain(): Field {
    return Field(
        fieldId = fieldId,
        hint = hint,
        fieldType = fieldType,
        keyboard = keyboard,
        required = required,
        isActive = isActive,
        icon = icon
    )
}
