package com.example.homework3.ui.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
val Black=Color(0xFF000000)

val White=Color(0xFFFFFFFF)
val LightGray = Color(0xFF9E9E9E)
val Green=Color(0xFF45E1A1)
val Orange = Color(0xFFFF9800)
val Red = Color(0xFFE53935)
val DarkBlueGray = Color(0xFF1A282F)
val DarkBlue=Color(0xFF22343C)
val AppColors = lightColorScheme(
    background = DarkBlue,
    onBackground = Black,
    primary = Black,
    onPrimary = White,
    outline = Black,
    primaryContainer = Green,
    onPrimaryContainer = Orange,
    secondary = Black,
    onSecondary = LightGray,
    surfaceVariant = Color.Transparent,
    secondaryContainer = DarkBlueGray
)

