package com.example.tbc_projects.presentation.screen.home_fragment

sealed class HomeSideEffect {
    data object NavigateToLogIn : HomeSideEffect()
    data object NavigateToRegister : HomeSideEffect()
}