package com.homework3.feature.field.field.presentation.model.keyboard

enum class Keyboard {
    TEXT,
    NUMBER,
    EMAIL;

    companion object {
        fun from(value: String?): Keyboard =
            when (value?.lowercase()) {
                "number" -> NUMBER
                "email" -> EMAIL
                else -> TEXT
            }
    }
}
