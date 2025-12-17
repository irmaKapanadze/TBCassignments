package com.example.tbc_projects.data.mapper

import com.example.tbc_projects.domain.models.Style

fun String.toStyle(): Style? =
    runCatching {
        Style.valueOf(this.uppercase())
    }.getOrNull()