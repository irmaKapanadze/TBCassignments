package com.example.tbc_projects.presentation.screen.category

sealed class CategorySideEffect {
    data class ShowError(val message: String) : CategorySideEffect()
}