package com.example.homework3.data.remote.mapper.post

import com.example.homework3.data.remote.model.post.PostDto
import com.example.homework3.domain.model.post.Post

fun PostDto.toDomain(): Post {
    return Post(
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