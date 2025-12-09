package com.example.homework3.data.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("stories")
data class StoriesEntity(
    @PrimaryKey(true) val id: Int,
    val title: String,
    val cover: String,
)