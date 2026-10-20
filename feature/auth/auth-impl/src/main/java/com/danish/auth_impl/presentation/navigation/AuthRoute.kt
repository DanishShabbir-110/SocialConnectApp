package com.danish.auth_impl.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface AuthRoute: NavKey {
    @Serializable
    data object Auth: AuthRoute
}