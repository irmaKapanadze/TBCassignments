package com.example.tbc_projects.data.local.room.converters

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromStringList(list: List<String>?): String? {
        return list?.joinToString("|")
    }
    @TypeConverter
    fun toStringList(value: String?): List<String> {
        return value
            ?.takeIf { it.isNotBlank() }
            ?.split("|")
            ?: emptyList()
    }
}