package com.danish.auth.remote.dto

import com.danish.auth.model.AuthUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CurrentUserResponseDto(
    @SerialName("id") val id: Int,
    @SerialName("username") val username: String,
    @SerialName("firstName") val firstName: String,
    @SerialName("lastName") val lastName: String,
    @SerialName("email") val email: String,
    @SerialName("image") val image: String? = null
)

fun CurrentUserResponseDto.toDomain(): AuthUser{
    return AuthUser(
        id = id,
        userName = username,
        firstName = firstName,
        lastName = lastName,
        email = email,
        image = image
    )
}