package com.naec.connect.data.network

import kotlinx.serialization.Serializable

@Serializable
data class AuthRequest(
    val email: String,
    val password: String,
    val deviceId: String? = null
)

@Serializable
data class AuthResponse(
    val accessToken: String,
    val refreshToken: String,
    val expiresIn: Long,
    val user: AuthUserResponse
)

@Serializable
data class AuthUserResponse(
    val id: String,
    val email: String,
    val name: String,
    val department: String,
    val profileImageUrl: String? = null
)

@Serializable
data class ApiResponse<T>(
    val success: Boolean,
    val data: T? = null,
    val error: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)

@Serializable
data class ErrorResponse(
    val code: String,
    val message: String,
    val details: String? = null
)
