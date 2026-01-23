package com.example.homework3.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class MessageDto(
    val id:Int,
    val image:String,
    val owner:String,
    val lastMessage:String,
    val lastActive:String,
    val unreadMessages:Int,
    val isTyping:Boolean,
    val lasteMessageType:String
)