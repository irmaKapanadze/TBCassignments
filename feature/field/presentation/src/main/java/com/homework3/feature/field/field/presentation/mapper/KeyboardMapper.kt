package com.homework3.feature.field.field.presentation.mapper

import com.homework3.core.design.general.KeyboardTypeUi
import com.homework3.feature.field.field.presentation.model.keyboard.Keyboard

fun Keyboard.toUi(): KeyboardTypeUi =
    when (this) {
        Keyboard.TEXT -> KeyboardTypeUi.TEXT
        Keyboard.NUMBER -> KeyboardTypeUi.NUMBER
        Keyboard.EMAIL -> KeyboardTypeUi.EMAIL
    }