package com.example.homework3.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import com.example.homework3.domain.model.FieldType

@Serializable
data class FieldDto(
    @SerialName("field_id")
    val fieldId: Int,

    val hint: String,

    @SerialName("field_type")
    val fieldType: FieldType,

    val keyboard: String? = null,

    val required: Boolean,

    @SerialName("is_active")
    val isActive: Boolean,

    val icon: String? = null
)