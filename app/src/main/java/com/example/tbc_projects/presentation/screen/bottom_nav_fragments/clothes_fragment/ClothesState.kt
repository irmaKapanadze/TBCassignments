package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment

import com.example.tbc_projects.domain.models.Garment
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.CategoryUi
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.GarmentUi
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.StyleUi

data class ClothesState(
    val isLoading: Boolean = false,

    val categories: List<CategoryUi> = emptyList(),
    val styles: List<StyleUi> = emptyList(),
    val allClothes: List<Garment> = emptyList(),
    val visibleClothes: List<GarmentUi> = emptyList(),
    val errorMessage: String? = null,
)