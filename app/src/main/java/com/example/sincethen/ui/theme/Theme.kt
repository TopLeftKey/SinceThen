package com.example.sincethen.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import com.example.sincethen.data.ThemeMode

private val DarkScheme = darkColorScheme(primary = Gunmetal, secondary = Gunmetal)
private val LightScheme = lightColorScheme(primary = Gunmetal, secondary = Gunmetal)

@Composable
fun SinceThenTheme(themeMode: ThemeMode, content: @Composable () -> Unit) {
    val dark = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
    }
    MaterialTheme(colorScheme = if (dark) DarkScheme else LightScheme, typography = Typography(), content = content)
}
