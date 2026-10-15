package com.danish.auth.model

data class AuthSession(
    val user: AuthUser,
    val accessToken: String,
    val refreshToken:String
)
