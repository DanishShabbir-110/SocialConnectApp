package com.danish.feed_impl.di

import com.danish.feed_api.FeedFeatureApi
import com.danish.feed_impl.presentation.navigation.FeedFeatureApiImpl
import org.koin.dsl.module

val feedModule= module {
    single<FeedFeatureApi> {
        FeedFeatureApiImpl()
    }
}