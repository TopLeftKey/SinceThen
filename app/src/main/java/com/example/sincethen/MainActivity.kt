package com.example.sincethen

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.sincethen.data.*
import com.example.sincethen.data.DisplayMode
import com.example.sincethen.ui.MainViewModel
import com.example.sincethen.ui.MainUiState
import com.example.sincethen.ui.theme.SinceThenTheme
import com.example.sincethen.util.ElapsedFormatter
import com.example.sincethen.util.TimeFormatters
import java.time.Instant
import java.time.ZoneId

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val state by viewModel.uiState.collectAsState()
            SinceThenTheme(state.themeMode) {
                AppScreen(
                    state = state,
                    onSaveEvent = viewModel::saveEvent,
                    onDelete = viewModel::deleteEvent,
                    onSetTheme = viewModel::setThemeMode,
                    onSetWidgetTheme = viewModel::setWidgetThemeMode
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppScreen(
    state: MainUiState,
    onSaveEvent: (EventEntity?, String, String, Long, DisplayMode, Boolean, Boolean, Boolean, Boolean, Boolean) -> Unit,
    onDelete: (EventEntity) -> Unit,
    onSetTheme: (ThemeMode) -> Unit,
    onSetWidgetTheme: (WidgetThemeMode) -> Unit
) {
    var showEditor by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<EventEntity?>(null) }
    var showSettings by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SinceThen") },
                actions = {
                    IconButton(onClick = { showSettings = true }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                editing = null
                showEditor = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { padding ->
        if (state.events.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Add your first moment and let the clock do its thing.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(state.events, key = { it.id }) { event ->
                    ElevatedCard(
                        modifier = Modifier.fillMaxWidth().clickable {
                            editing = event
                            showEditor = true
                        }
                    ) {
                        Column(Modifier.fillMaxWidth().padding(16.dp)) {
                            Text(event.title, style = MaterialTheme.typography.titleLarge)
                            Spacer(Modifier.height(8.dp))
                            Text(ElapsedFormatter.format(event, state.nowMillis), style = MaterialTheme.typography.headlineSmall)
                            Spacer(Modifier.height(6.dp))
                            Text("Since ${TimeFormatters.formatEpoch(event.epochMillis)}")
                            if (event.note.isNotBlank()) {
                                Spacer(Modifier.height(6.dp))
                                Text(event.note, style = MaterialTheme.typography.bodySmall)
                            }
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                                IconButton(onClick = { onDelete(event) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Delete")
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showEditor) {
        EventEditorDialog(
            initial = editing,
            onDismiss = { showEditor = false },
            onSave = { title, note, epoch, mode, y, d, h, m, s ->
                onSaveEvent(editing, title, note, epoch, mode, y, d, h, m, s)
                showEditor = false
            }
        )
    }

    if (showSettings) {
        SettingsDialog(
            currentTheme = state.themeMode,
            currentWidgetTheme = state.widgetThemeMode,
            onDismiss = { showSettings = false },
            onSetTheme = onSetTheme,
            onSetWidgetTheme = onSetWidgetTheme
        )
    }
}

@Composable
private fun SettingsDialog(
    currentTheme: ThemeMode,
    currentWidgetTheme: WidgetThemeMode,
    onDismiss: () -> Unit,
    onSetTheme: (ThemeMode) -> Unit,
    onSetWidgetTheme: (WidgetThemeMode) -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Settings") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("App theme")
                ThemeMode.entries.forEach { mode ->
                    FilterChip(selected = currentTheme == mode, onClick = { onSetTheme(mode) }, label = { Text(mode.name) })
                }
                Spacer(Modifier.height(8.dp))
                Text("Widget theme")
                WidgetThemeMode.entries.forEach { mode ->
                    FilterChip(selected = currentWidgetTheme == mode, onClick = { onSetWidgetTheme(mode) }, label = { Text(mode.name) })
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Done") } }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EventEditorDialog(
    initial: EventEntity?,
    onDismiss: () -> Unit,
    onSave: (String, String, Long, DisplayMode, Boolean, Boolean, Boolean, Boolean, Boolean) -> Unit
) {
    val context = LocalContext.current
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var note by remember { mutableStateOf(initial?.note ?: "") }
    var epoch by remember { mutableStateOf(initial?.epochMillis ?: System.currentTimeMillis()) }
    var displayMode by remember { mutableStateOf(initial?.displayMode ?: DisplayMode.YEARS_DAYS_HOURS_MINUTES_SECONDS) }
    var expanded by remember { mutableStateOf(false) }
    var showYears by remember { mutableStateOf(initial?.showYears ?: true) }
    var showDays by remember { mutableStateOf(initial?.showDays ?: true) }
    var showHours by remember { mutableStateOf(initial?.showHours ?: true) }
    var showMinutes by remember { mutableStateOf(initial?.showMinutes ?: true) }
    var showSeconds by remember { mutableStateOf(initial?.showSeconds ?: true) }

    fun pickDateTime() {
        val zoned = Instant.ofEpochMilli(epoch).atZone(ZoneId.systemDefault())
        DatePickerDialog(
            context,
            { _, y, m, d ->
                TimePickerDialog(
                    context,
                    { _, hour, minute ->
                        epoch = zoned.withYear(y).withMonth(m + 1).withDayOfMonth(d).withHour(hour).withMinute(minute).withSecond(0).withNano(0).toInstant().toEpochMilli()
                    },
                    zoned.hour,
                    zoned.minute,
                    false
                ).show()
            },
            zoned.year,
            zoned.monthValue - 1,
            zoned.dayOfMonth
        ).show()
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) "Add moment" else "Edit moment") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("Note") }, modifier = Modifier.fillMaxWidth())
                OutlinedButton(onClick = ::pickDateTime, modifier = Modifier.fillMaxWidth()) { Text("Date & time: ${TimeFormatters.formatEpoch(epoch)}") }

                ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                    OutlinedTextField(
                        value = displayMode.name.lowercase().replace("_", " "),
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Display mode") },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )
                    ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        DisplayMode.entries.forEach { mode ->
                            DropdownMenuItem(text = { Text(mode.name.lowercase().replace("_", " ")) }, onClick = {
                                displayMode = mode
                                expanded = false
                            })
                        }
                    }
                }

                if (displayMode == DisplayMode.CUSTOM || displayMode == DisplayMode.YEARS_DAYS_HOURS_MINUTES_SECONDS) {
                    UnitToggle("Years", showYears) { showYears = it }
                    UnitToggle("Days", showDays) { showDays = it }
                    UnitToggle("Hours", showHours) { showHours = it }
                    UnitToggle("Minutes", showMinutes) { showMinutes = it }
                    UnitToggle("Seconds", showSeconds) { showSeconds = it }
                }
            }
        },
        confirmButton = {
            TextButton(enabled = title.isNotBlank(), onClick = {
                onSave(title, note, epoch, displayMode, showYears, showDays, showHours, showMinutes, showSeconds)
            }) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
private fun UnitToggle(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(label)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
