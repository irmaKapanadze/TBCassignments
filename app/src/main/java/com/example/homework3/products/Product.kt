package com.example.homework3.products
import androidx.annotation.DrawableRes
data class Product (
    val id:Long,
    @DrawableRes val modelPhoto:Int,
    val category:String,
    val name:String,
    val price:String
    ){

}