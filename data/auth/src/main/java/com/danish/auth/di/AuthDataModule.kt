package com.danish.auth.di

import com.danish.auth.remote.api.AuthApi
import com.danish.auth.remote.api.AuthApiImpl
import com.danish.auth.repository.AuthRepository
import com.danish.auth.repository.AuthRepositoryImpl
import org.koin.dsl.module

val authDataModule = module {
    single<AuthApi> {
        AuthApiImpl(get())
    }
    single<AuthRepository> {
        AuthRepositoryImpl(get(),get())
    }
}