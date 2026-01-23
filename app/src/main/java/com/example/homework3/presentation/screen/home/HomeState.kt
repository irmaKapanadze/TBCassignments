package com.example.homework3.presentation.screen.home

import com.example.homework3.presentation.screen.home.model.MessageUi

data class HomeState(
    val messages: List<MessageUi> = emptyList(),
    val isLoading:Boolean=false,
    val searchQuery: String = ""
)
