package com.example.homework3.data.remote.mapper

import com.example.homework3.data.remote.model.MessageDto
import com.example.homework3.data.remote.model.MessageResponseDto
import com.example.homework3.domain.model.Message
import com.example.homework3.domain.model.MessageResponse

fun MessageDto.toDomain(): Message {
    return Message(
        this.id,
        this.image,
        this.owner,
        this.lastMessage,
        this.lastActive,
        this.unreadMessages,
        this.isTyping,
        this.lasteMessageType
    )
}

fun MessageResponseDto.toDomain(): MessageResponse {
    return MessageResponse(
        this.messages.map {
            it.toDomain()
        }
    )
}