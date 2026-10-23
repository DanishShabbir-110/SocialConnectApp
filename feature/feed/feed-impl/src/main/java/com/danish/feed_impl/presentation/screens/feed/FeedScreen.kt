package com.danish.feed_impl.presentation.screens.feed

import androidx.compose.runtime.Composable
import androidx.paging.compose.LazyPagingItems
import com.danish.domain.feed.model.Post
import com.danish.feed_impl.presentation.components.FeedContent
import com.danish.navigation.Navigator
import com.danish.shared.base.BaseEffectsOfBaseViewModel
import com.danish.shared.base.BaseScreen
import kotlinx.coroutines.flow.Flow

@Composable
fun FeedScreen(
    state: FeedUiState,
    posts: LazyPagingItems<Post>,
    effects: Flow<FeedEffect>,
    baseEffects: Flow<BaseEffectsOfBaseViewModel>,
    onEvent: (FeedEvent) -> Unit,
    navigator: Navigator
) {
    BaseScreen(
        state = state,
        effects = effects,
        baseEffects = baseEffects,
        onEvent = onEvent,
        navigator = navigator
    ){ _, _ ->
        FeedContent(posts = posts)
    }
}
