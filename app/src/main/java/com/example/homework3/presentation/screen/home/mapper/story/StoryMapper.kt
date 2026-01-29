package com.example.homework3.presentation.screen.home.mapper.story

import com.example.homework3.domain.model.story.Story
import com.example.homework3.presentation.screen.home.model.story.StoryUi

fun Story.toPresentation(): StoryUi{
    return StoryUi(
        this.id,
        this.title,
        this.photo
    )
}