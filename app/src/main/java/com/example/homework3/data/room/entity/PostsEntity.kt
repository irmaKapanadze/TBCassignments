package com.example.homework3.data.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("posts")
data class PostsEntity(
    @PrimaryKey(true) val id: Int,
    val avatar: String,
    val postDate: Long,
    val firstName: String,
    val lastName: String,
    val images: List<String>,
    val commentsCount: Int,
    val likesCount: Int,
    val postDesc: String,
    val canComment: Boolean,
    val canPostPhoto: Boolean,
)