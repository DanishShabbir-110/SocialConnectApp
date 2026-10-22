package com.danish.feed_impl.presentation.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.danish.feed_api.FeedFeatureApi
import com.danish.navigation.Navigator

class FeedFeatureApiImpl: FeedFeatureApi {
    override fun feedEntry(): NavKey {
        return FeedRoute.Feed
    }

    override fun entryProvider(
        navigator: Navigator,
        provider: EntryProviderScope<NavKey>
    ) {
        provider.addFeedScreen(navigator = navigator)
    }
}