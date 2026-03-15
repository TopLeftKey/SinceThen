package com.example.sincethen.widget

import android.content.Context
import androidx.core.content.edit

object WidgetPrefs {
    private const val PREFS = "widget_prefs"
    private fun key(widgetId: Int, name: String) = "widget_${widgetId}_$name"

    fun save(context: Context, widgetId: Int, eventId: Long, darkMode: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit {
            putLong(key(widgetId, "event_id"), eventId)
            putBoolean(key(widgetId, "dark_mode"), darkMode)
        }
    }

    fun eventId(context: Context, widgetId: Int): Long =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getLong(key(widgetId, "event_id"), -1L)

    fun darkMode(context: Context, widgetId: Int): Boolean =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(key(widgetId, "dark_mode"), true)

    fun delete(context: Context, widgetId: Int) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit {
            remove(key(widgetId, "event_id"))
            remove(key(widgetId, "dark_mode"))
        }
    }
}
