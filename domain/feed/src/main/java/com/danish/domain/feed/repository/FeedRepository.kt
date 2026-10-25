package com.danish.domain.feed.repository

import com.danish.domain.feed.model.Comment
import com.danish.domain.feed.model.Post

interface FeedRepository {
    suspend fun getPosts(limit: Int, skip: Int): List<Post>
    suspend fun getCommentsByPostId(postId: Int): List<Comment>
}