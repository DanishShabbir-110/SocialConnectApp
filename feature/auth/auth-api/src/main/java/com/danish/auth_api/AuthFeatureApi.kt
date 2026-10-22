package com.danish.auth_api

import androidx.compose.runtime.ShouldPauseCallback
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.danish.navigation.FeatureApi
import com.danish.navigation.Navigator

interface AuthFeatureApi: FeatureApi {
    fun authEntry(): NavKey

    fun entryProvider(
        navigator: Navigator,
        provider: EntryProviderScope<NavKey>,
        onLoginSuccess: () -> Unit
    )
}