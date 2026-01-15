package com.example.homework3.presentation.screen.register_step2

data class RegisterStep2State (
    val username: String="",
    val age:Int?=null,
    val height:Double?=null,
    val weight: Double?=null,
    val sex:String="",
    val sleepTime:String="",
    val wakeUpTime:String="",
    val isLoading:Boolean=false
)
