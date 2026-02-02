package com.homework3.feature.field.field.presentation

sealed interface HomeEvent {
    data object LoadScreen:HomeEvent
    data class OnFieldValueChange(
        val fieldId: Int,
        val value: String
    ) : HomeEvent
    data object OnSubmit : HomeEvent
}