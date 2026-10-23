package com.danish.data.feed.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PostResponseDto(
    val posts: List<PostDto>,
    val total: Int,
    val skip: Int,
    val limit: Int
)
