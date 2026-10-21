package com.danish.auth_impl.di

import com.danish.auth_api.AuthFeatureApi
import com.danish.auth_impl.presentation.navigation.AuthFeatureApiImpl
import com.danish.auth_impl.presentation.screens.auth.LoginViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val authModule= module {
    viewModelOf(::LoginViewModel)
    single<AuthFeatureApi>{
        AuthFeatureApiImpl()
    }
}