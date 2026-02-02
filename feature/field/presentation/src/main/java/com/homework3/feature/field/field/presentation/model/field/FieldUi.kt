package com.homework3.feature.field.field.presentation.model.field

import com.homework3.feature.field.field.presentation.model.keyboard.Keyboard

data class FieldUi (
    val fieldId: Int,

    val hint: String,

    val fieldType: FieldType,

    val keyboard: Keyboard?= null,

    val required: Boolean,

    val isActive: Boolean,

    val icon: String? = null
)