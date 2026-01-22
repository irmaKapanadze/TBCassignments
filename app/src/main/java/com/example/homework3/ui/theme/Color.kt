package com.example.homework3.ui.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
val Black=Color(0xFF000000)

val White=Color(0xFFFFFFFF)
val LightGray = Color(0xFFE0E0E0)
val Green=Color(0xFF45E1A1)
val AppColors = lightColorScheme(
    background = White,
    onBackground = Black,
    primary = Black,
    onPrimary = White,
    outline = Black,
    primaryContainer = Green,
    onPrimaryContainer = White,
    secondary = Black,
    onSecondary = LightGray,
    surfaceVariant = Color.Transparent
)

