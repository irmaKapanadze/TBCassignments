package com.example.homework3.presentation.extensions

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Long.toPostDateFormat(): String {
    val date = Date(this)
    val formatter = SimpleDateFormat("dd MMMM 'at' h.mm a", Locale.ENGLISH)
    return formatter.format(date)
}