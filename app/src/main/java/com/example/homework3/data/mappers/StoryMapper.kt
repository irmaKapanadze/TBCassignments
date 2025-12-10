package com.example.homework3.data.mappers

import com.example.homework3.data.models.StoryDto
import com.example.homework3.data.room.entity.StoriesEntity

fun StoryDto.toEntity(): StoriesEntity {
    return StoriesEntity(
        id = 0,
        title = this.title,
        cover = this.cover
    )
}