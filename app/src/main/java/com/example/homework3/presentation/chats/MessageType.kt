package com.example.homework3.presentation.chats

import com.squareup.moshi.Json

enum class MessageType {
    @Json( name="text")
    TEXT,

    @Json(name="voice")
    VOICE,

    @Json( name="file")
    FILE
}