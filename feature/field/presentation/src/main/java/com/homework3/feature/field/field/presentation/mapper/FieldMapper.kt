package com.homework3.feature.field.field.presentation.mapper

import com.homework3.feature.field.domain.model.Field
import com.homework3.feature.field.field.presentation.model.field.FieldType
import com.homework3.feature.field.field.presentation.model.field.FieldUi
import com.homework3.feature.field.field.presentation.model.keyboard.Keyboard

fun Field.toPresentation(): FieldUi {
    return FieldUi(
        this.fieldId,
        this.hint,
        fieldType = FieldType.from(
            this.fieldType
        ),
        keyboard = Keyboard.from(this.keyboard),
        this.required,
        this.isActive,
        this.icon
    )
}

fun FieldUi.toDomain(): Field{
    return Field(
        this.fieldId,
        this.hint,
        this.fieldType.toString().lowercase(),
        this.keyboard.toString().lowercase(),
        this.required,
        this.isActive,
        this.icon
    )
}