package com.example.homework3.addresses.add_user_fragment


data class GameItem (
    val id:Int,
    var type:ItemType=ItemType.EMPTY
)
enum class ItemType {
    X,
    O,
    EMPTY
}