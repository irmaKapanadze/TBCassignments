package com.example.homework3.presentation.screen.home.model.post

data class PostUi (
    val id:Int,
    val avatar:String,
    val author:String,
    val date:Long,
    val description:String,
    val photos:List<String>,
    val comments:Int,
    val likes:Int
)