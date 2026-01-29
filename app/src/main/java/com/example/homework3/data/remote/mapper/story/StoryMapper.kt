package com.example.homework3.data.remote.mapper.story

import com.example.homework3.data.remote.model.story.StoryDto
import com.example.homework3.domain.model.story.Story

fun StoryDto.toDomain(): Story {
    return Story(
        this.id,
        this.title,
        this.photo
    )
}