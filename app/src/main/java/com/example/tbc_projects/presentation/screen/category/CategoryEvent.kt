package com.example.tbc_projects.presentation.screen.category

sealed interface CategoryEvent {
    data class OnSearchQueryChanged(val query: String) : CategoryEvent
    data object LoadCategories : CategoryEvent
}