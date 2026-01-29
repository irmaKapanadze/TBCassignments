package com.example.homework3.presentation.screen.home.mapper.post

import com.example.homework3.domain.model.post.Post
import com.example.homework3.presentation.screen.home.model.post.PostUi

fun Post.toPresentation(): PostUi {
    return PostUi(
        this.id,
        this.avatar,
        this.author,
        this.date,
        this.description,
        this.photos,
        this.comments,
        this.likes
    )
}