package com.danish.auth.remote.dto

import com.danish.auth.model.AuthSession
import com.danish.auth.model.AuthUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginResponseDto(
    @SerialName("id") val id: Int,
    @SerialName("username") val username: String,
    @SerialName("firstName") val firstName: String,
    @SerialName("lastName") val lastName: String,
    @SerialName("email") val email: String,
    @SerialName("image") val image: String?=null,
    @SerialName("accessToken") val accessToken: String,
    @SerialName("refreshToken") val refreshToken: String
)

fun LoginResponseDto.toDomain(): AuthSession {
    return AuthSession(
        user = AuthUser(
            id = id,
            userName = username,
            firstName = firstName,
            lastName = lastName,
            email = email,
            image = image
        ),
        accessToken = accessToken,
        refreshToken = refreshToken
    )
}