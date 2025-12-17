package com.example.tbc_projects.data.mapper

import com.example.tbc_projects.domain.models.Season

fun String.toSeason(): Season? =
    runCatching {
        Season.valueOf(this.uppercase())
    }.getOrNull()