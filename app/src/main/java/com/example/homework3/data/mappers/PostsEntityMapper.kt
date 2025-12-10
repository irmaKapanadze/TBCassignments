package com.example.homework3.data.mappers

import com.example.homework3.data.room.entity.PostsEntity
import com.example.homework3.domain.models.Post

fun PostsEntity.toDomain(): Post {
    return Post(
        id = this.id,
        avatar = this.avatar,
        postDate = this.postDate,
        firstName = this.firstName,
        lastName = this.lastName,
        images = this.images,
        commentsCount = this.commentsCount,
        likesCount = this.likesCount,
        postDesc = this.postDesc,
        canComment = this.canComment,
        canPostPhoto = this.canPostPhoto
    )
}