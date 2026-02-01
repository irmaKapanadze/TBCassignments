package com.example.homework3.domain.model

data class Field (
    val fieldId: Int,

    val hint: String,

    val fieldType: FieldType,

    val keyboard: String? = null,

    val required: Boolean,

    val isActive: Boolean,

    val icon: String? = null
)