package com.example.homework3.presentation.screen.home_fragment.mappers

import com.example.homework3.domain.models.Post
import com.example.homework3.presentation.screen.home_fragment.models.PostPresentation

fun Post.toPresentation1(): PostPresentation {
    return PostPresentation(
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