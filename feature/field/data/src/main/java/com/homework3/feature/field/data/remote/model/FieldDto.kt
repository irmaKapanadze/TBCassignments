package com.homework3.feature.field.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FieldDto(
    @SerialName("field_id")
    val fieldId: Int,

    val hint: String,

    @SerialName("field_type")
    val fieldType: String,

    val keyboard: String?=null,

    val required: Boolean,

    @SerialName("is_active")
    val isActive: Boolean,

    val icon: String? = null
)