package com.example.homework3.presentation.screen.home

import com.example.homework3.presentation.screen.home.model.category.CategoryUi
import com.example.homework3.presentation.screen.home.model.clothing.ClothingUi

data class HomeState(
    val categories: List<CategoryUi> = emptyList(),
    val clothes: List<ClothingUi> = emptyList(),
    val selectedCategoryId: Int = 0,
    val isLoading:Boolean=false
)
