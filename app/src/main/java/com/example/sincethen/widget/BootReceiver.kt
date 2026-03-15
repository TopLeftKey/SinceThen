package com.example.sincethen.widget

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        WidgetScheduler.schedule(context)
        WidgetUpdater.updateAll(context)
    }
}
