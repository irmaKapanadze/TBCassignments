package com.example.homework3.domain.model.post


data class Post (
    val id:Int,
    val avatar:String,
    val author:String,
    val date:Long,
    val description:String,
    val photos:List<String>,
    val comments:Int,
    val likes:Int
)