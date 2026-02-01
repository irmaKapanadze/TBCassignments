package com.example.homework3.presentation.screen.home.mapper


import com.example.homework3.domain.model.Field
import com.example.homework3.presentation.screen.home.model.field.FieldType
import com.example.homework3.presentation.screen.home.model.field.FieldUi
import com.example.homework3.presentation.screen.home.model.keyboard.Keyboard

fun Field.toPresentation(): FieldUi {
    return FieldUi(
        this.fieldId,
        this.hint,
        fieldType =FieldType.from(this.fieldType),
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