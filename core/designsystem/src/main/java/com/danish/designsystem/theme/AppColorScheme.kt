package com.danish.designsystem.theme

import androidx.compose.ui.graphics.Color

data class AppColorScheme(
    val primary: Color,
    val onPrimary: Color,
    val background: Color,
    val surface: Color,
    val onSurface: Color,
    val error: Color
)

val LightAppColors = AppColorScheme(
    primary = AppColor.PurplePrimary,
    onPrimary = AppColor.LightOnPrimary,
    background = AppColor.LightBackground,
    surface = AppColor.LightSurface,
    onSurface = AppColor.LightOnSurface,
    error = AppColor.LightError
)

val DarkAppColors = AppColorScheme(
    primary = AppColor.PurplePrimaryDark,
    onPrimary = AppColor.DarkOnPrimary,
    background = AppColor.DarkBackground,
    surface = AppColor.DarkSurface,
    onSurface = AppColor.DarkOnSurface,
    error = AppColor.DarkError
)