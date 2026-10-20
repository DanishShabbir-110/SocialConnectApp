package com.danish.auth_impl.presentation.screens

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.danish.auth_impl.presentation.navigation.AuthRoute
import com.danish.auth_impl.presentation.screens.auth.LoginEffect
import com.danish.auth_impl.presentation.screens.auth.LoginScreen
import com.danish.auth_impl.presentation.screens.auth.LoginViewModel
import com.danish.navigation.Navigator
import org.koin.compose.viewmodel.koinViewModel

fun EntryProviderScope<NavKey>.loginEntry(navigator: Navigator,onNavigateToFeed: () -> Unit){
    entry<AuthRoute.Auth>{
        val viewModel: LoginViewModel= koinViewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        LoginScreen(
            state = uiState,
            effects= viewModel.effects,
            baseEffects = viewModel.baseEffects,
            onEvent=viewModel::onEvent,
            navigator = navigator,
            onEffect={effect->
                when(effect){
                    LoginEffect.NavigateToFeed ->{
                        onNavigateToFeed()
                    }
                }
            }
        )
    }
}