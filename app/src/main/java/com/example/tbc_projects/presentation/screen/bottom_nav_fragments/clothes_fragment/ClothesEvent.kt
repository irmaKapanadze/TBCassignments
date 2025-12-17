package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment

import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.CategoryUi
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.StyleUi

sealed class ClothesEvent {
    data object Load : ClothesEvent()
    data class CategoryClicked(
        val categoryUi: CategoryUi
    ) : ClothesEvent()
    data class StyleClicked(
        val styleUi: StyleUi
    ) : ClothesEvent()
    data object ClearFilters : ClothesEvent()
    object LogoutClicked : ClothesEvent()
}