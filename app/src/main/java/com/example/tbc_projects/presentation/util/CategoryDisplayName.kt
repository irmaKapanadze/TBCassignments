package com.example.tbc_projects.presentation.util

import com.example.tbc_projects.domain.models.Category

fun Category.displayName(): String = when (this) {
    Category.TOP -> "Tops"
    Category.BOTTOM -> "Bottoms"
    Category.SHOES -> "Shoes"
    Category.DRESS -> "Dresses"
    Category.JACKET -> "Jacket"
}