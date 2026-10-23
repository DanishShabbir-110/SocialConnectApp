package com.danish.domain.feed.model

data class Post(
    val id: Int,
    val title: String,
    val body: String,
    val tags: List<String>,
    val reactions: PostReactions,
    val views: Int,
    val userId: Int,
    val author: PostAuthor? = null
)
