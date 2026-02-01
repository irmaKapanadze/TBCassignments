package com.example.homework3.data.remote.mapper

import com.example.homework3.data.remote.model.FieldDto
import com.example.homework3.domain.model.Field

fun FieldDto.toDomain(): Field {
    return Field(
        this.fieldId,
        this.hint,
        this.fieldType,
        this.keyboard,
        this.required,
        this.isActive,
        this.icon
    )
}