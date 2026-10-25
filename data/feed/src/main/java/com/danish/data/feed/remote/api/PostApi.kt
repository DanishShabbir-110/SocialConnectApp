package com.danish.data.feed.remote.api

import com.danish.data.feed.remote.dto.PostAuthorDto
import com.danish.data.feed.remote.dto.PostCommentsResponseDto
import com.danish.data.feed.remote.dto.PostResponseDto

interface PostApi {
    suspend fun getPosts(limit:Int,skip:Int): PostResponseDto
    suspend fun getUserById(userId:Int): PostAuthorDto

    suspend fun getCommentsByPostId(postId:Int): PostCommentsResponseDto
}