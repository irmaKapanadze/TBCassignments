package com.example.homework3.data.mapper

import androidx.room.PrimaryKey
import com.example.homework3.data.models.PostDto
import com.example.homework3.data.room.entity.PostsEntity
import com.example.homework3.domain.models.Post

fun PostDto.toEntity(): PostsEntity {
    return PostsEntity(
        id=0,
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