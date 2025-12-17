package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.mappers

import com.example.tbc_projects.domain.models.Style
import com.example.tbc_projects.presentation.util.displayName
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.StyleUi

fun Style.toUi(
    isSelected: Boolean
): StyleUi {
    return StyleUi(
        style = this,
        title = displayName(),
        isSelected = isSelected
    )
}