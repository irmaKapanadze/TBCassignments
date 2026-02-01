package com.example.homework3.ui.theme.local_theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.homework3.R

val LocalTypography = staticCompositionLocalOf<Typography> {
    error("LocalTypography not provided")
}

object Typography {
    val headlineLarge = TextStyle(
        fontSize = 48.sp,
        fontWeight = FontWeight.SemiBold,
        fontFamily = FontFamily(Font(R.font.comfortaa_regular))
    )

    val headlineMedium = TextStyle(
        fontSize = 32.sp,
        fontWeight = FontWeight.W900,
        fontFamily = FontFamily(Font(R.font.comfortaa_regular))
    )

    val headlineSmall = TextStyle(
        fontSize = 18.sp,
        fontWeight = FontWeight.W700,
        fontFamily = FontFamily(Font(R.font.product_sans))
    )

    val bodyLarge = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight.W700,
        fontFamily = FontFamily(Font(R.font.sfrprodisplay))
    )

    val bodyMedium = TextStyle(
        fontSize = 13.sp,
        fontWeight = FontWeight.Normal
    )
}