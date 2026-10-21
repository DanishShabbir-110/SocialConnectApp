package com.danish.feed_impl.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface FeedRoute: NavKey {
    @Serializable
    data object Feed: FeedRoute
}