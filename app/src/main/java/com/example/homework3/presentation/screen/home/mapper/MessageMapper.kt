package com.example.homework3.presentation.screen.home.mapper

import com.example.homework3.domain.model.Message
import com.example.homework3.domain.model.MessageResponse
import com.example.homework3.presentation.screen.home.model.MessageResponseUi
import com.example.homework3.presentation.screen.home.model.MessageUi

fun Message.toUi(): MessageUi {
    return MessageUi(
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

fun MessageResponse.toUi(): MessageResponseUi {
    return MessageResponseUi(
        this.messages.map {
            it.toUi()
        }
    )
}