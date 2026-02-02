package com.homework3.feature.field.field.presentation

import com.homework3.feature.field.field.presentation.model.field.FieldUi


data class HomeState (
    val isLoading:Boolean =false,
    val fieldGroups: List<List<FieldUi>> = emptyList(),
    val values: Map<Int, String> = emptyMap()
)