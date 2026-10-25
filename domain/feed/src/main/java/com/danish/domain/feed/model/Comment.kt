package com.danish.domain.feed.model

data class Comment(
    val id: Int,
    val body: String,
    val postId: Int,
    val likes: Int,
    val user: CommentUser
)
