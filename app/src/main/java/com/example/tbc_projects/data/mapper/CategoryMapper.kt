package com.example.tbc_projects.data.mapper

import com.example.tbc_projects.domain.models.Category

fun String.toCategory(): Category =Category.valueOf(this.uppercase())