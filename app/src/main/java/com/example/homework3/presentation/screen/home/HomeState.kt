package com.example.homework3.presentation.screen.home

import com.example.homework3.presentation.screen.home.model.field.FieldUi

data class HomeState (
    val isLoading:Boolean =false,
    val fieldGroups: List<List<FieldUi>> = emptyList(),
    val values: Map<Int, String> = emptyMap()
)