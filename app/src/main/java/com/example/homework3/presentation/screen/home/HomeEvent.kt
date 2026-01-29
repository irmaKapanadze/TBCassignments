package com.example.homework3.presentation.screen.home

sealed interface HomeEvent {
    data object LoadScreen:HomeEvent
    data class OnCommentChange(val comment:String): HomeEvent
}