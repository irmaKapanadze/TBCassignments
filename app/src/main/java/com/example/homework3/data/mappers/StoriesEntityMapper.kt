package com.example.homework3.data.mappers

import com.example.homework3.data.room.entity.StoriesEntity
import com.example.homework3.domain.models.Story

fun StoriesEntity.toDomain(): Story{
    return Story(
        id = this.id,
        title = this.title,
        cover = this.cover
    )
}