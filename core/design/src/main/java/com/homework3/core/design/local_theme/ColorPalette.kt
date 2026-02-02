package com.homework3.core.design.local_theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalColors = staticCompositionLocalOf<ColorScheme> {
    error("LocalColors not provided")
}

data class ColorScheme(
    val background: Color,
    val onBackground: Color,
    val primary: Color,
    val onPrimary: Color,
    val secondary: Color,
    val surfaceVariant: Color,
    val onSecondary: Color,
    val secondaryContainer:Color,
    val accent1:Color,
    val accent2:Color
)

val DarkColors = ColorScheme(
    background = Color(0xFF22343C),
    onBackground = Color.White,
    primary = Color(0xFF30444E),
    onPrimary = Color(0xFF96A7AF),
    secondary = Color(0xFF3DD598),
    surfaceVariant = Color.Transparent,
    onSecondary = Color.White,
    secondaryContainer= Color.Black,
    accent1 = Color(0xFF5B7CFA),
    accent2 = Color(0xFF4FD1A1)
)

val LightColors = ColorScheme(
    background = Color.White,
    onBackground = Color.Black,
    primary = Color(0xFFF5F5F5),
    onPrimary = Color(0xFF7A1C36),
    secondary = Color(0xFFF6C1D1),
    surfaceVariant = Color.Transparent,
    onSecondary = Color.White,
    secondaryContainer=Color(0xFFF6C1D1),
    accent1 = Color(0xFF5B7CFA),
    accent2 = Color(0xFF4FD1A1)
)

