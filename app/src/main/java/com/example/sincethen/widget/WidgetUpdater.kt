package com.example.sincethen.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.example.sincethen.MainActivity
import com.example.sincethen.R
import com.example.sincethen.data.EventEntity
import com.example.sincethen.data.SinceThenDatabase
import com.example.sincethen.util.ElapsedFormatter
import com.example.sincethen.util.TimeFormatters
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object WidgetUpdater {
    fun refreshAll(context: Context) {
        context.sendBroadcast(Intent("com.example.sincethen.ACTION_REFRESH_WIDGETS").setPackage(context.packageName))
    }

    fun updateAll(context: Context) {
        val manager = AppWidgetManager.getInstance(context)
        val smallIds = manager.getAppWidgetIds(ComponentName(context, SinceThenWidgetSmallProvider::class.java))
        val largeIds = manager.getAppWidgetIds(ComponentName(context, SinceThenWidgetLargeProvider::class.java))
        CoroutineScope(Dispatchers.IO).launch {
            val dao = SinceThenDatabase.get(context).eventDao()
            smallIds.forEach { updateSmall(context, manager, it, dao.getById(WidgetPrefs.eventId(context, it))) }
            largeIds.forEach { updateLarge(context, manager, it, dao.getById(WidgetPrefs.eventId(context, it))) }
        }
    }

    private fun clickIntent(context: Context): PendingIntent =
        PendingIntent.getActivity(context, 0, Intent(context, MainActivity::class.java), PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)

    private fun updateSmall(context: Context, manager: AppWidgetManager, widgetId: Int, event: EventEntity?) {
        val views = RemoteViews(context.packageName, R.layout.widget_small)
        applyTheme(views, WidgetPrefs.darkMode(context, widgetId))
        if (event == null) {
            views.setTextViewText(R.id.widgetTitle, context.getString(R.string.no_event_selected))
            views.setTextViewText(R.id.widgetElapsed, context.getString(R.string.tap_to_open))
        } else {
            views.setTextViewText(R.id.widgetTitle, event.title)
            views.setTextViewText(R.id.widgetElapsed, ElapsedFormatter.format(event))
        }
        views.setOnClickPendingIntent(R.id.widgetRoot, clickIntent(context))
        manager.updateAppWidget(widgetId, views)
    }

    private fun updateLarge(context: Context, manager: AppWidgetManager, widgetId: Int, event: EventEntity?) {
        val views = RemoteViews(context.packageName, R.layout.widget_large)
        applyTheme(views, WidgetPrefs.darkMode(context, widgetId))
        if (event == null) {
            views.setTextViewText(R.id.widgetTitle, context.getString(R.string.no_event_selected))
            views.setTextViewText(R.id.widgetElapsed, context.getString(R.string.tap_to_open))
            views.setTextViewText(R.id.widgetWhen, "")
        } else {
            views.setTextViewText(R.id.widgetTitle, event.title)
            views.setTextViewText(R.id.widgetElapsed, ElapsedFormatter.format(event))
            views.setTextViewText(R.id.widgetWhen, context.getString(R.string.since_value, TimeFormatters.formatEpoch(event.epochMillis)))
        }
        views.setOnClickPendingIntent(R.id.widgetRoot, clickIntent(context))
        manager.updateAppWidget(widgetId, views)
    }

    private fun applyTheme(views: RemoteViews, dark: Boolean) {
        views.setInt(R.id.widgetRoot, "setBackgroundResource", if (dark) R.drawable.widget_bg_dark else R.drawable.widget_bg_light)
        val textColor = if (dark) android.graphics.Color.WHITE else android.graphics.Color.BLACK
        views.setTextColor(R.id.widgetTitle, textColor)
        views.setTextColor(R.id.widgetElapsed, textColor)
        runCatching { views.setTextColor(R.id.widgetWhen, textColor) }
    }
}
