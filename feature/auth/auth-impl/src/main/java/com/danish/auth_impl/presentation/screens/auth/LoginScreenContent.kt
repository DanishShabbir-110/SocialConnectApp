package com.danish.auth_impl.presentation.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.danish.designsystem.components.AppButton
import com.danish.designsystem.components.AppText
import com.danish.designsystem.components.AppTextField
import com.danish.designsystem.theme.AppShape
import com.danish.designsystem.theme.AppTextStyle
import com.danish.designsystem.theme.AppTheme
import com.danish.designsystem.theme.SocialConnectTheme

@Composable
fun LoginScreenContent(
    state: LoginState,
    onEvent: (LoginEvent) -> Unit
) {
    val colors= AppTheme.colors
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(64.dp))

        Icon(
            imageVector = Icons.Default.People,
            contentDescription = null,
            tint = colors.primary,
            modifier = Modifier.size(64.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))
        AppText(
            text = "SocialConnect",
            style = AppTextStyle.Display,
            color = colors.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        AppText(
            text = "Connect with friends and share moments",
            style = AppTextStyle.BodySmall,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(48.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = AppShape.ExtraLarge,
            colors = CardDefaults.cardColors(
                containerColor = colors.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {

                AppText(
                    text = "Welcome Back!",
                    style = AppTextStyle.Display
                )

                Spacer(modifier = Modifier.height(8.dp))

                AppText(
                    text = "Login to continue to your account",
                    style = AppTextStyle.BodySmall
                )

                Spacer(modifier = Modifier.height(28.dp))

                // Username
                AppTextField(
                    value = state.userName,
                    onValueChange = {
                        onEvent(LoginEvent.UsernameChanged(it))
                    },
                    label = "Username",
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !state.isLoading,
                    leadingIcon = Icons.Default.Person
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Password
                AppTextField(
                    value = state.password,
                    onValueChange = {
                        onEvent(LoginEvent.PasswordChanged(it))
                    },
                    label = "Password",
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !state.isLoading,
                    isPassword = true,
                    passwordVisible = state.isPasswordVisible,
                    onPasswordVisibilityChange = {
                        onEvent(LoginEvent.TogglePasswordVisibility)
                    },
                    leadingIcon = Icons.Default.Lock
                )

                // Error Message
                state.errorMessage?.let { error ->

                    Spacer(modifier = Modifier.height(12.dp))

                    AppText(
                        text = error,
                        style = AppTextStyle.Caption,
                        color = colors.error
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                // Login Button
                AppButton(
                    text = "Login",
                    onClick = {
                        onEvent(LoginEvent.LoginClicked)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    isLoading = state.isLoading
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        AppText(
            text = "Connect • Share • Explore",
            style = AppTextStyle.Caption,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

    }
}


@Preview(
    name = "Login Light",
    showBackground = true
)
@Composable
private fun LoginLightPreview() {
    SocialConnectTheme(darkTheme = false) {
        LoginScreenContent(
            state = LoginState(),
            onEvent = {}
        )
    }
}
