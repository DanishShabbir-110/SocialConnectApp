package com.danish.feed_impl.presentation.screens.feed

import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.danish.data.feed.paging.PostPagingSource
import com.danish.domain.feed.repository.FeedRepository
import com.danish.shared.base.BaseEffects
import com.danish.shared.base.BaseEvents
import com.danish.shared.base.BaseStates
import com.danish.shared.base.BaseViewModel

class FeedViewModel(
    private val repository: FeedRepository
) : BaseViewModel<FeedUiState, FeedEffect, FeedEvent>(FeedUiState()) {

    val posts = Pager(
        config = PagingConfig(
            pageSize = 10,
            initialLoadSize = 20,
            prefetchDistance = 3,
            enablePlaceholders = false
        ),
        pagingSourceFactory = {
            PostPagingSource(repository = repository)
        }
    ).flow.cachedIn(viewModelScope)

    override fun onEvent(event: FeedEvent) = Unit

}


data class FeedUiState(
    override val isLoading: Boolean = false,
    override val errorMessage: String? = null
) : BaseStates

sealed class FeedEvent : BaseEvents

sealed class FeedEffect : BaseEffects