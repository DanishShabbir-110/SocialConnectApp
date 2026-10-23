package com.danish.feed_impl.presentation.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.danish.feed_impl.presentation.screens.feedEntry
import com.danish.navigation.Navigator

fun EntryProviderScope<NavKey>.addFeedScreen(navigator: Navigator) {
    feedEntry(navigator = navigator)
}