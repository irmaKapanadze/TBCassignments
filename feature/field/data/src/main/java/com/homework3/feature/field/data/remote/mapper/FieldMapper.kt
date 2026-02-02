package com.homework3.feature.field.data.remote.mapper

import com.homework3.feature.field.data.remote.model.FieldDto
import com.homework3.feature.field.domain.model.Field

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
