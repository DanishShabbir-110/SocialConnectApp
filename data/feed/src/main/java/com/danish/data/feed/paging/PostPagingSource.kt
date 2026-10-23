package com.danish.data.feed.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.danish.domain.feed.model.Post
import com.danish.domain.feed.repository.FeedRepository
import io.ktor.utils.io.CancellationException

class PostPagingSource(private val repository: FeedRepository) : PagingSource<Int, Post>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Post> {
        val pageSize = params.loadSize
        val skip = params.key ?: 0

        return try {
            val posts = repository.getPosts(limit = pageSize, skip = skip)
            LoadResult.Page(
                data = posts,
                prevKey = null,
                nextKey = if (posts.size < pageSize) null else skip + posts.size
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Post>): Int?=null
}