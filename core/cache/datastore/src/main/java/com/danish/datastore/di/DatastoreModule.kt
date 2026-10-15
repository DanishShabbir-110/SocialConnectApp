package com.danish.datastore.di

import com.danish.datastore.core.SessionStorage
import com.danish.datastore.core.SessionStorageImpl
import org.koin.dsl.module

val datastoreModule= module {
    single<SessionStorage> {
        SessionStorageImpl(get())
    }
}