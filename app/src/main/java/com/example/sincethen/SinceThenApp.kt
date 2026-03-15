package com.example.sincethen

import android.app.Application
import com.example.sincethen.widget.WidgetScheduler

class SinceThenApp : Application() {
    override fun onCreate() {
        super.onCreate()
        WidgetScheduler.schedule(this)
    }
}
