package com.example.homework3.presentation.screen.models

import androidx.annotation.DrawableRes

data class KeypadItem(
    val id: Int,
    val digit: Int? = null,
    @DrawableRes val symbol: Int? = null,
    val type: KeypadTypes,
    val enabled: Boolean = true,
    val highlighted: Boolean = false
)