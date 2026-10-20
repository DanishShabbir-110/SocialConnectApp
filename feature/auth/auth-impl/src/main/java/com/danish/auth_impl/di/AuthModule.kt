package com.danish.auth_impl.di

import com.danish.auth_impl.presentation.screens.auth.LoginViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val authModule= module {
    viewModelOf(::LoginViewModel)
}