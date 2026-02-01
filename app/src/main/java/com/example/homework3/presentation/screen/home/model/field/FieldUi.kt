package com.example.homework3.presentation.screen.home.model.field

import com.example.homework3.presentation.screen.home.model.keyboard.Keyboard

data class FieldUi (
    val fieldId: Int,

    val hint: String,

    val fieldType: FieldType,

    val keyboard: Keyboard?= null,

    val required: Boolean,

    val isActive: Boolean,

    val icon: String? = null
)