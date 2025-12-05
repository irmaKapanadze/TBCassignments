package com.example.homework3.data.room_database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users_table")
data class UserEntity(
    @PrimaryKey @ColumnInfo(name = "id") val id: Int,
    @ColumnInfo(name = "full_name") val fullName: String,
    @ColumnInfo(name = "email") val email: String,
    @ColumnInfo(name = "activation_status") val activationStatus: Int,
    @ColumnInfo(name = "last_active_description") val lastActiveDescription: String,
    @ColumnInfo(name = "last_active_epoch") val lastActiveEpoch: Long,
    @ColumnInfo("profile_image_url") val profileImageUrl: String?,
)