package com.danish.data.feed.remote.dto

import com.danish.domain.feed.model.PostAuthor
import kotlinx.serialization.Serializable

@Serializable
data class PostAuthorDto(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val username: String,
    val image: String? = null
)
fun PostAuthorDto.toDomain(): PostAuthor {
    return PostAuthor(
        id = id,
        firstName = firstName,
        lastName = lastName,
        username = username,
        image = image
    )
}
