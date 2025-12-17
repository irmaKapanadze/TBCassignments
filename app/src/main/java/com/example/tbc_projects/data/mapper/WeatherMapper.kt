package com.example.tbc_projects.data.mapper

import com.example.tbc_projects.domain.models.Weather

fun String.toWeather(): Weather? =
    runCatching {
        Weather.valueOf(this.uppercase())
    }.getOrNull()