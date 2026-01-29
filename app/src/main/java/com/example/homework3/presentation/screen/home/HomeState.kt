package com.example.homework3.presentation.screen.home

import com.example.homework3.presentation.screen.home.model.post.PostUi
import com.example.homework3.presentation.screen.home.model.story.StoryUi

data class HomeState (
    val stories: List<StoryUi> = emptyList(),
    val posts: List<PostUi> = emptyList(),
    val isLoading:Boolean =false,
    val comment:String=""
)