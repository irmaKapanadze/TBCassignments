package com.example.homework3.data.network.mapper

import com.example.homework3.data.room_database.entity.UserEntity
import com.example.homework3.domain.models.User

fun UserEntity.toDomain(): User {
    return User(
        id = this.id,
        fullName = this.fullName,
        email = this.email,
        activationStatus = this.activationStatus,
        lastActiveDescription = this.lastActiveDescription,
        lastActiveEpoch = this.lastActiveEpoch,
        profileImageUrl = this.profileImageUrl
    )
}