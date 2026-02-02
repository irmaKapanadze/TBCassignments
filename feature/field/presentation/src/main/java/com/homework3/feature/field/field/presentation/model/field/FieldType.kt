package com.homework3.feature.field.field.presentation.model.field

enum class FieldType {
    INPUT,
    CHOOSER;

    companion object {
        fun from(value: String): FieldType =
            when (value.lowercase()) {
                "chooser" -> CHOOSER
                else -> INPUT
            }
    }
}