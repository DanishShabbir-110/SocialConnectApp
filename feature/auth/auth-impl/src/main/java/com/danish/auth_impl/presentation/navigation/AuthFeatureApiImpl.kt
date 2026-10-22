package com.danish.auth_impl.presentation.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.danish.auth_api.AuthFeatureApi
import com.danish.auth_impl.presentation.screens.loginEntry
import com.danish.navigation.Navigator

class AuthFeatureApiImpl: AuthFeatureApi {
    override fun authEntry(): NavKey {
        return AuthRoute.Auth
    }

    override fun entryProvider(
        navigator: Navigator,
        provider: EntryProviderScope<NavKey>,
        onLoginSuccess: () -> Unit
    ) {
       provider.loginEntry(
           navigator = navigator,
           onLoginSuccess={}
       )
    }


    override fun entryProvider(
        navigator: Navigator,
        provider: EntryProviderScope<NavKey>
    ){
       entryProvider(
           navigator = navigator,
           provider = provider,
           onLoginSuccess = {}
       )
    }
}