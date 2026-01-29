package com.example.homework3.data.remote.model.post

import kotlinx.serialization.Serializable

@Serializable
data class PostDto (
    val id:Int,
    val avatar:String,
    val author:String,
    val date:Long,
    val description:String,
    val photos:List<String>,
    val comments:Int,
    val likes:Int
)