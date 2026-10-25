package com.danish.data.feed.remote.dto

import com.danish.domain.feed.model.Comment
import com.danish.domain.feed.model.CommentUser
import kotlinx.serialization.Serializable
@Serializable
data class PostCommentsResponseDto(
    val comments: List<PostCommentDto>,
    val total: Int,
    val skip: Int,
    val limit: Int
)
@Serializable
data class PostCommentDto(
    val id: Int,
    val body: String,
    val postId: Int,
    val likes: Int,
    val user: CommentUserDto
)

@Serializable
data class CommentUserDto(
    val id: Int,
    val username: String,
    val fullName: String
)

fun PostCommentDto.toDomain(): Comment{
    return Comment(
        id = id,
        body = body,
        postId = postId,
        likes = likes,
        user= CommentUser(
            id = user.id,
            username = user.username,
            fullName = user.fullName
        )
    )
}


fun PostCommentsResponseDto.toDomain(): List<Comment>{
    return comments.map { it.toDomain() }
}
