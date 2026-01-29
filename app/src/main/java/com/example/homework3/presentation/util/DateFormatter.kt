package com.example.homework3.presentation.util

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun formatDate(timeMillis: Long): String {
    val formatter = DateTimeFormatter.ofPattern("d MMMM 'at' h:mm a")
    return Instant.ofEpochMilli(timeMillis)
        .atZone(ZoneId.systemDefault())
        .format(formatter)
}
