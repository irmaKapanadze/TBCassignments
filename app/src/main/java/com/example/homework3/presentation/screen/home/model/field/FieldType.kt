package com.example.homework3.presentation.screen.home.model.field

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