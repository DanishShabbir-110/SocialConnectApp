package com.danish.feed_impl.di

import com.danish.feed_api.FeedFeatureApi
import com.danish.feed_impl.presentation.navigation.FeedFeatureApiImpl
import com.danish.feed_impl.presentation.screens.feed.FeedViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val feedModule = module {
    single<FeedFeatureApi> {
        FeedFeatureApiImpl()
    }
    viewModelOf(::FeedViewModel)
}