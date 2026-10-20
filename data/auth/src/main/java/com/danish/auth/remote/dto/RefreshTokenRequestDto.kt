package com.danish.auth.remote.dto

data class RefreshTokenRequestDto(
    val refreshToken:String,
    val expireInMins:Int=30
)