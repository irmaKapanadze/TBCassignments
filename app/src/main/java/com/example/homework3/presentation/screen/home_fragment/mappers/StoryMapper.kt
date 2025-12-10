package com.example.homework3.presentation.screen.home_fragment.mappers

import com.example.homework3.domain.models.Story
import com.example.homework3.presentation.screen.home_fragment.models.StoryPresentation

fun Story.toPresentation(): StoryPresentation {
    return StoryPresentation(
        id = this.id,
        title = this.title,
        cover = this.cover
    )
}