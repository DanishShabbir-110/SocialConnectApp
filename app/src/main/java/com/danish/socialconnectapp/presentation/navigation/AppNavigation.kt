package com.danish.socialconnectapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.danish.auth_api.AuthFeatureApi
import com.danish.navigation.Navigator
import org.koin.compose.koinInject

@Composable
fun AppNavigation(isLoggedIn: Boolean) {
    val authFeatureApi: AuthFeatureApi = koinInject()
    val authEntry = authFeatureApi.authEntry()

    val initialRoute=authEntry
    val navigator = remember(initialRoute) {
        Navigator(initialRoute)
    }
    val entryProvider = entryProvider {
        authFeatureApi.entryProvider(navigator = navigator, this)
    }

    NavDisplay(
        backStack = navigator.backStack,
        entryProvider = entryProvider,
        onBack = {
            navigator.navigateBack(null)
        }
    )

}