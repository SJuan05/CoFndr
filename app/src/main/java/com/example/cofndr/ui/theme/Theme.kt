package com.example.cofndr.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = CoFndrBlue,
    onPrimary = Color.White,
    secondary = CoFndrPurple,
    background = CoFndrBackground,
    surface = CoFndrCardWhite,
    onBackground = CoFndrDark,
    onSurface = CoFndrDark,
    outline = CoFndrBorder
)

@Composable
fun CoFndrTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}
