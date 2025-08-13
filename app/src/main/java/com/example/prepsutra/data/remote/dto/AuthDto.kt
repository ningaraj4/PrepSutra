package com.example.prepsutra.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    @SerializedName("email")
    val email: String,
    @SerializedName("password")
    val password: String
)

data class RegisterRequest(
    @SerializedName("name")
    val name: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("password")
    val password: String
)

data class GoogleLoginRequest(
    @SerializedName("idToken")
    val idToken: String
)

data class AuthResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("user")
    val user: UserDto?,
    @SerializedName("token")
    val token: String?
)

data class UserDto(
    @SerializedName("_id")
    val id: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("profileImage")
    val profileImage: String?,
    @SerializedName("totalQuestions")
    val totalQuestions: Int = 0,
    @SerializedName("correctAnswers")
    val correctAnswers: Int = 0,
    @SerializedName("streak")
    val streak: Int = 0,
    @SerializedName("points")
    val points: Int = 0,
    @SerializedName("createdAt")
    val createdAt: String,
    @SerializedName("updatedAt")
    val updatedAt: String
)
