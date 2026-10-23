package com.danish.data.feed.di

import com.danish.data.feed.remote.api.PostApi
import com.danish.data.feed.remote.api.PostApiImpl
import com.danish.data.feed.repository.FeedRepositoryImpl
import com.danish.domain.feed.repository.FeedRepository
import org.koin.dsl.module

val feedDataModule = module {
    single<PostApi> {
        PostApiImpl(get())
    }
    single<FeedRepository> {
        FeedRepositoryImpl(get())
    }
}