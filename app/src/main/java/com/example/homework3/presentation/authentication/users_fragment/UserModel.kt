package com.example.homework3.presentation.authentication.users_fragment

data class UserModel(
    val page:Int,
    val perPage:Int,
    val total:Int,
    val totalPages:Int,
    val data:List<User>
){
    data class User(
        val id:Int,
        val email:String,
        val firstName:String,
        val lastName:String,
        val avatar:String?
    )
}