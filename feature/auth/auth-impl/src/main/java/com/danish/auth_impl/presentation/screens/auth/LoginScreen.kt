package com.danish.auth_impl.presentation.screens.auth

import androidx.compose.runtime.Composable
import com.danish.auth_impl.presentation.components.LoginScreenContent
import com.danish.navigation.Navigator
import com.danish.shared.base.BaseEffectsOfBaseViewModel
import com.danish.shared.base.BaseScreen
import kotlinx.coroutines.flow.Flow

@Composable
fun LoginScreen(
    state: LoginState,
    effects: Flow<LoginEffect>,
    baseEffects: Flow<BaseEffectsOfBaseViewModel>,
    onEvent: (LoginEvent) -> Unit,
    navigator: Navigator,
    onEffect: suspend (LoginEffect) -> Unit
) {
    BaseScreen(
        state = state,
        effects = effects,
        baseEffects = baseEffects,
        onEvent = onEvent,
        onEffect = onEffect,
        navigator = navigator
    ){state, onEvent ->
        LoginScreenContent(
            state = state,
            onEvent = onEvent
        )
    }
}