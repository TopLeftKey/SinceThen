package com.example.sincethen.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.settingsDataStore by preferencesDataStore("settings")

class SettingsRepository(private val context: Context) {
    private val THEME = stringPreferencesKey("theme")
    private val WIDGET_THEME = stringPreferencesKey("widget_theme")

    val themeMode: Flow<ThemeMode> = context.settingsDataStore.data.map {
        ThemeMode.valueOf(it[THEME] ?: ThemeMode.SYSTEM.name)
    }

    val widgetThemeMode: Flow<WidgetThemeMode> = context.settingsDataStore.data.map {
        WidgetThemeMode.valueOf(it[WIDGET_THEME] ?: WidgetThemeMode.DARK.name)
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.settingsDataStore.edit { it[THEME] = mode.name }
    }

    suspend fun setWidgetThemeMode(mode: WidgetThemeMode) {
        context.settingsDataStore.edit { it[WIDGET_THEME] = mode.name }
    }
}
