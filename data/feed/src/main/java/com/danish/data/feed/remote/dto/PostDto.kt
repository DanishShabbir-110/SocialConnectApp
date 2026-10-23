package com.danish.data.feed.remote.dto

import com.danish.domain.feed.model.Post
import com.danish.domain.feed.model.PostAuthor
import com.danish.domain.feed.model.PostReactions
import kotlinx.serialization.Serializable

@Serializable
data class PostDto(
    val id: Int,
    val title: String,
    val body: String,
    val tags: List<String> = emptyList(),
    val reactions: PostReactionsDto,
    val views: Int,
    val userId: Int
)

@Serializable
data class PostReactionsDto(
    val likes: Int,
    val dislikes: Int
)


fun PostDto.toDomain(author: PostAuthor? = null): Post{
    return Post(
        id = id,
        title = title,
        body = body,
        tags = tags,
        reactions = PostReactions(
            likes = reactions.likes,
            disLikes = reactions.dislikes
        ),
        views = views,
        userId = userId,
        author = author
    )
}