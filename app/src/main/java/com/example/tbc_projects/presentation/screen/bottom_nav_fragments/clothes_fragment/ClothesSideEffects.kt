package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment


sealed interface ClothesSideEffect {
    data object NavigateToLogin : ClothesSideEffect
}