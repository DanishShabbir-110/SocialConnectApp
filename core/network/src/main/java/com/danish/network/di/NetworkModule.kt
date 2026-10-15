package com.danish.network.di

import com.danish.network.client.create
import org.koin.dsl.module

val networkModule= module {
    single {
        create()
    }
}