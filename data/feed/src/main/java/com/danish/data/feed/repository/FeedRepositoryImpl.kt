package com.danish.data.feed.repository

import com.danish.data.feed.remote.api.PostApi
import com.danish.data.feed.remote.dto.toDomain
import com.danish.domain.feed.model.Comment
import com.danish.domain.feed.model.Post
import com.danish.domain.feed.repository.FeedRepository
import com.danish.network.ApiResult
import com.danish.network.safeApiCall
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlin.coroutines.cancellation.CancellationException

class FeedRepositoryImpl(private val api: PostApi) : FeedRepository {
    override suspend fun getPosts(
        limit: Int,
        skip: Int
    ): List<Post> {
        return when (
            val result = safeApiCall {
                val response = api.getPosts(limit, skip)

                val authors = coroutineScope {
                    response.posts.map { it.userId }.distinct().map { userId ->
                        async {
                            val author = try {
                                api.getUserById(userId = userId).toDomain()
                            } catch (e: CancellationException) {
                                throw e
                            } catch (e: Exception) {
                                null
                            }
                            userId to author
                        }
                    }.awaitAll().toMap()
                }
                response.posts.map { postDto ->
                    postDto.toDomain(author = authors[postDto.userId])
                }
            }
        ) {
            is ApiResult.Error -> {
                val errorMessage = when (result.code) {
                    401 -> "Session expired. Please login again"
                    429 -> "Too many requests. Please try again later"
                    in 500..599 -> "Server error. Please try again later"
                    else -> result.message.ifBlank {
                        "Failed to load posts. Please try again"
                    }
                }
                throw FeedRequestException(
                    message = errorMessage,
                    statusCode = result.code
                )
            }

            is ApiResult.Success -> result.data
        }
    }

    override suspend fun getCommentsByPostId(postId: Int): List<Comment> {
        return when (
            val result = safeApiCall {
                api.getCommentsByPostId(postId = postId).toDomain()
            }
        ) {
            is ApiResult.Success -> result.data
            is ApiResult.Error -> {
                throw FeedRequestException(
                    message = result.message,
                    statusCode = result.code
                )
            }
        }
    }
}