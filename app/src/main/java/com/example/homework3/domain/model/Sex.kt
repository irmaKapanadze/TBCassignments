package com.example.homework3.domain.model

enum class Sex(val key: String) {
    MALE("male"),
    FEMALE("female"),
    OTHER("other"),
    PREFER_NOT_TO_SAY("prefer_not_to_say");

    companion object {
        fun fromKey(key: String?): Sex? =
            entries.firstOrNull { it.key == key }
    }
}