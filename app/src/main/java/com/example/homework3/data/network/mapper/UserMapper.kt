package com.example.homework3.data.network.mapper

import com.example.homework3.data.network.models.UserDto
import com.example.homework3.data.room_database.entity.UserEntity

fun UserDto.toEntity(): UserEntity {
    return UserEntity(
        id = this.id,
        fullName = this.fullName,
        email = this.email,
        activationStatus = this.activationStatus,
        lastActiveDescription = this.lastActiveDescription,
        lastActiveEpoch = this.lastActiveEpoch,
        profileImageUrl = this.profileImageUrl
    )
}
