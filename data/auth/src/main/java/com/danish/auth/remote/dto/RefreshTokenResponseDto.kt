package com.danish.auth.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class RefreshTokenResponseDto(
    val accessToken:String,
    val refreshToken:String
)
