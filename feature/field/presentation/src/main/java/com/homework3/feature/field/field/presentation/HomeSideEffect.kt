package com.homework3.feature.field.field.presentation

sealed interface HomeSideEffect {
    data class ShowMessage(val message:String): HomeSideEffect
}