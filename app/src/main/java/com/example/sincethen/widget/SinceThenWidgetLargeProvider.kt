package com.example.sincethen.widget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent

class SinceThenWidgetLargeProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) = WidgetUpdater.updateAll(context)
    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == "com.example.sincethen.ACTION_REFRESH_WIDGETS") WidgetUpdater.updateAll(context)
    }
    override fun onDeleted(context: Context, appWidgetIds: IntArray) { appWidgetIds.forEach { WidgetPrefs.delete(context, it) } }
}
