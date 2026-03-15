package com.example.sincethen.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.sincethen.data.*
import com.example.sincethen.widget.WidgetUpdater
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class MainUiState(
    val events: List<EventEntity> = emptyList(),
    val nowMillis: Long = System.currentTimeMillis(),
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val widgetThemeMode: WidgetThemeMode = WidgetThemeMode.DARK
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val db = SinceThenDatabase.get(application)
    private val repository = EventRepository(db.eventDao())
    private val settings = SettingsRepository(application)

    private val nowFlow = flow {
        while (true) {
            emit(System.currentTimeMillis())
            delay(1000)
        }
    }

    val uiState: StateFlow<MainUiState> = combine(
        repository.observeAll(),
        nowFlow,
        settings.themeMode,
        settings.widgetThemeMode
    ) { events, now, themeMode, widgetTheme ->
        MainUiState(events, now, themeMode, widgetTheme)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), MainUiState())

    fun saveEvent(
        editing: EventEntity?,
        title: String,
        note: String,
        epochMillis: Long,
        displayMode: DisplayMode,
        showYears: Boolean,
        showDays: Boolean,
        showHours: Boolean,
        showMinutes: Boolean,
        showSeconds: Boolean
    ) {
        viewModelScope.launch {
            val event = if (editing != null) {
                editing.copy(
                    title = title.trim(),
                    note = note.trim(),
                    epochMillis = epochMillis,
                    displayMode = displayMode,
                    showYears = showYears,
                    showDays = showDays,
                    showHours = showHours,
                    showMinutes = showMinutes,
                    showSeconds = showSeconds,
                    updatedAt = System.currentTimeMillis()
                )
            } else {
                EventEntity(
                    title = title.trim(),
                    note = note.trim(),
                    epochMillis = epochMillis,
                    displayMode = displayMode,
                    showYears = showYears,
                    showDays = showDays,
                    showHours = showHours,
                    showMinutes = showMinutes,
                    showSeconds = showSeconds,
                    sortOrder = uiState.value.events.size
                )
            }
            if (editing == null) repository.insert(event) else repository.update(event)
            WidgetUpdater.refreshAll(getApplication())
        }
    }

    fun deleteEvent(event: EventEntity) {
        viewModelScope.launch {
            repository.delete(event)
            WidgetUpdater.refreshAll(getApplication())
        }
    }

    fun setThemeMode(mode: ThemeMode) = viewModelScope.launch { settings.setThemeMode(mode) }
    fun setWidgetThemeMode(mode: WidgetThemeMode) = viewModelScope.launch {
        settings.setWidgetThemeMode(mode)
        WidgetUpdater.refreshAll(getApplication())
    }
}
