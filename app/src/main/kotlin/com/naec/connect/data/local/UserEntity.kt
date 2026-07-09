package com.naec.connect.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val fullName: String,
    val email: String,
    val department: String,
    val role: String,
    val profileImageUrl: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
