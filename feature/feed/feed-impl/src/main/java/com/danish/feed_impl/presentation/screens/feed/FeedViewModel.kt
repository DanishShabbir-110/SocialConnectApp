package com.danish.feed_impl.presentation.screens.feed

import com.danish.shared.base.BaseEffects
import com.danish.shared.base.BaseEvents
import com.danish.shared.base.BaseStates
import com.danish.shared.base.BaseViewModel

class FeedViewModel() : BaseViewModel<FeedUiState, FeedEffect, FeedEvent>(FeedUiState()) {
    override fun onEvent(event: FeedEvent) {
        when(event){
            FeedEvent.RefreshClicked -> refreshPosts()
        }
    }

    private fun refreshPosts() {

    }

}


data class FeedUiState(
    override val isLoading: Boolean = false,
    override val errorMessage: String? = null
) : BaseStates

sealed class FeedEvent : BaseEvents {
    data object RefreshClicked : FeedEvent()
}

sealed class FeedEffect : BaseEffects