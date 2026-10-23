package com.danish.feed_impl.presentation.screens

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import androidx.paging.compose.collectAsLazyPagingItems
import com.danish.feed_impl.presentation.navigation.FeedRoute
import com.danish.feed_impl.presentation.screens.feed.FeedScreen
import com.danish.feed_impl.presentation.screens.feed.FeedViewModel
import com.danish.navigation.Navigator
import org.koin.compose.viewmodel.koinViewModel

fun EntryProviderScope<NavKey>.feedEntry(navigator: Navigator){
    entry<FeedRoute.Feed> {
        val viewModel: FeedViewModel= koinViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        val posts=viewModel.posts.collectAsLazyPagingItems()

        FeedScreen(
            state = uiState,
            effects = viewModel.effects,
            baseEffects = viewModel.baseEffects,
            posts = posts,
            onEvent = viewModel::onEvent,
            navigator = navigator
        )
    }
}