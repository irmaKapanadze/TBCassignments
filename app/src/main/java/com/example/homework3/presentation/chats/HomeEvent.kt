package com.example.homework3.presentation.chats

sealed class HomeEvent {
    data class OnSearchQueryChanged(val query: String) : HomeEvent()
}