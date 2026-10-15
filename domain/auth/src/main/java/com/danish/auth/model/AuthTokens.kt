package com.danish.auth.model

data class AuthTokens(
    val accessToken: String,
    val refreshToken: String
)
