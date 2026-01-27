package com.example.homework3.ui.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)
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
    secondary = White,
    onSecondary = Purple40,
    secondaryContainer = White,
    onSecondaryContainer = LightGray,
    surface = Color.Transparent
)
val backgroundGradient = Brush.linearGradient(
    colors = listOf(
        Color(0xFF22343C),
        Color(0xFF1F2E35)
    ),
    start = Offset(0f, 0f),
    end = Offset(0f, Float.POSITIVE_INFINITY)
)
