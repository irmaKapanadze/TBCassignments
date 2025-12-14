package com.example.tbc_projects.presentation.screen.register_fragment

data class RegisterState(
    val isLoading:Boolean=false,
    val isSuccess:Boolean=false,
    val error:String?=null
)