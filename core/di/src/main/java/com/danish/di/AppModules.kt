package com.danish.di

import com.danish.auth.di.authDataModule
import com.danish.auth_impl.di.authModule
import com.danish.data.feed.di.feedDataModule
import com.danish.datastore.di.datastoreModule
import com.danish.feed_impl.di.feedModule
import com.danish.network.di.networkModule
import org.koin.dsl.module

val appModules= module {
    includes(
        networkModule,
        authDataModule,
        feedDataModule,
        datastoreModule,
        authModule,
        feedModule
    )
}