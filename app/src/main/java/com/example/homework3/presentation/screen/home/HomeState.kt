package com.example.homework3.presentation.screen.home

import com.example.homework3.presentation.screen.home.model.TourUi

data class HomeState (
    val tours: List<TourUi> = emptyList(),
    val isLoading:Boolean =false,
    val currentPage: Int = 0
)