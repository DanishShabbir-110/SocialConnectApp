package com.danish.data.feed.remote.api

import com.danish.data.feed.remote.dto.PostAuthorDto
import com.danish.data.feed.remote.dto.PostCommentsResponseDto
import com.danish.data.feed.remote.dto.PostResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class PostApiImpl(private val client: HttpClient) : PostApi {
    override suspend fun getPosts(
        limit: Int,
        skip: Int
    ): PostResponseDto {
        return client.get(POSTS_ENDPOINT) {
            parameter(LIMIT_QUERY_PARAMETER, limit)
            parameter(SKIP_QUERY_PARAMETER, skip)
        }.body()
    }

    override suspend fun getUserById(userId: Int): PostAuthorDto {
        return client.get("$GET_USER_BY_ID_ENDPOINT/$userId").body()
    }

    override suspend fun getCommentsByPostId(postId: Int): PostCommentsResponseDto {
        return client.get("$POSTS_ENDPOINT/$postId/$GET_COMMENTS_BY_POST_ID_ENDPOINT").body()
    }

    private companion object {
        const val POSTS_ENDPOINT = "posts"
        const val GET_USER_BY_ID_ENDPOINT = "users"
        const val GET_COMMENTS_BY_POST_ID_ENDPOINT = "comments"
        const val LIMIT_QUERY_PARAMETER = "limit"
        const val SKIP_QUERY_PARAMETER = "skip"
    }
}