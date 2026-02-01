package com.example.homework3.presentation.screen.home.model.keyboard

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
