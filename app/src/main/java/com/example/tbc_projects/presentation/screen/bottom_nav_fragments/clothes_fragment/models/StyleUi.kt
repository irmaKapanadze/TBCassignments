package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models

import com.example.tbc_projects.domain.models.Style

data class StyleUi(
    val style: Style,
    val title: String,
    val isSelected: Boolean
)