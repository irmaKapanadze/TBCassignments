package com.homework3.feature.field.domain.model

data class Field(
    val fieldId: Int,

    val hint: String,

    val fieldType: String,

    val keyboard: String? = null,

    val required: Boolean,

    val isActive: Boolean,

    val icon: String? = null,
)