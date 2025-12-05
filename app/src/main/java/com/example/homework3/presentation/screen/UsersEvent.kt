package com.example.homework3.presentation.screen

sealed class UsersEvent {
    object LoadUsers : UsersEvent()
    object ClearCache:UsersEvent()
}