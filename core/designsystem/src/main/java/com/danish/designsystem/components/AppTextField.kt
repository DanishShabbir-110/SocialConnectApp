package com.danish.designsystem.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import com.danish.designsystem.theme.AppShape
import com.danish.designsystem.theme.AppTextStyle
import com.danish.designsystem.theme.AppTheme.colors

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onPasswordVisibilityChange: () -> Unit = {},
    leadingIcon: ImageVector? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            AppText(
                text = label,
                style = AppTextStyle.BodySmall
            )
        },
        modifier = modifier,
        enabled = enabled,
        singleLine = true,
        shape = AppShape.Large,
        textStyle = AppTextStyle.Body,
        leadingIcon = leadingIcon?.let { icon ->
            {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = colors.onSurface
                )
            }
        },
        trailingIcon = if (isPassword) {
            {
                IconButton(onClick = onPasswordVisibilityChange) {
                    Icon(
                        imageVector = if (passwordVisible) {
                            Icons.Default.Visibility
                        } else {
                            Icons.Default.VisibilityOff
                        },
                        contentDescription = "Toggle password visibility",
                        tint = colors.onSurface
                    )
                }
            }
        } else null,
        visualTransformation = if (isPassword && !passwordVisible) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = colors.onSurface,
            unfocusedTextColor = colors.onSurface,
            disabledTextColor = colors.onSurface.copy(alpha = 0.65f),

            focusedContainerColor = colors.surface,
            unfocusedContainerColor = colors.surface,
            disabledContainerColor = colors.surface,

            focusedBorderColor = colors.primary,
            unfocusedBorderColor = colors.onSurface.copy(alpha = 0.35f),
            disabledBorderColor = colors.onSurface.copy(alpha = 0.25f),

            focusedLabelColor = colors.primary,
            unfocusedLabelColor = colors.onSurface,
            disabledLabelColor = colors.onSurface.copy(alpha = 0.65f),

            focusedLeadingIconColor = colors.onSurface,
            unfocusedLeadingIconColor = colors.onSurface,
            disabledLeadingIconColor = colors.onSurface.copy(alpha = 0.65f),

            focusedTrailingIconColor = colors.onSurface,
            unfocusedTrailingIconColor = colors.onSurface,
            disabledTrailingIconColor = colors.onSurface.copy(alpha = 0.65f),

            cursorColor = colors.primary
        )
    )
}