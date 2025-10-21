package com.example.homework3.manager

import com.example.homework3.screen.users.Users

object DataManager {
    val userList = mutableListOf<Users>()
    var active_count = 0
    var removed_count = 0
    var lastOperationSuccess: Boolean? = null

}