package com.example.homework3.util

import androidx.room.TypeConverter

class ImagesConverter {
    @TypeConverter
    fun fromList(list: List<String>): String {
        return list.joinToString(",")
    }

    @TypeConverter
    fun toList(data: String): List<String> {
        if (data.isEmpty()) return emptyList()
        return data.split(",")
    }
}