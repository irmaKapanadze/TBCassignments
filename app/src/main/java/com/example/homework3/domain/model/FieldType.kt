package com.example.homework3.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class FieldType {
    @SerialName("input")
    INPUT,

    @SerialName("chooser")
    CHOOSER
}