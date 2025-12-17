package com.example.tbc_projects.presentation.util

import com.example.tbc_projects.domain.models.Style

fun Style.displayName(): String = when (this) {
    Style.CASUAL->"Casual"
    Style.COZY->"Cozy"
    Style.FORMAL->"Formal"
    Style.SMART_CASUAL->"Smart casual"
    Style.CLASSIC->"Classic"
    Style.ELEGANT -> "Elegant"
    Style.STREET -> "Street"
    Style.SPORTY-> "Sporty"
    Style.URBAN -> "Urban"
    Style.FEMININE -> "Feminine"
}