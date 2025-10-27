package com.example.homework3.addresses

import androidx.annotation.DrawableRes

data class Address(
    @DrawableRes var icon: Int, var address: String, val generalAddress: String,
    var isSelected: Boolean = false
)