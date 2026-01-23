package com.example.homework3.presentation.screen.home.model

data class MessageUi (
    val id:Int,
    val image:String,
    val owner:String,
    val lastMessage:String,
    val lastActive:String,
    val unreadMessages:Int,
    val isTyping:Boolean,
    val lasteMessageType:String
)