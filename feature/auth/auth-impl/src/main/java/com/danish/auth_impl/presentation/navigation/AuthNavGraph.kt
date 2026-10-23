package com.danish.auth_impl.presentation.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.danish.auth_impl.presentation.screens.loginEntry
import com.danish.navigation.Navigator

fun EntryProviderScope<NavKey>.addLoginScreen(navigator: Navigator,onLoginSuccess:()-> Unit){
    loginEntry(navigator = navigator,onLoginSuccess = onLoginSuccess)
}