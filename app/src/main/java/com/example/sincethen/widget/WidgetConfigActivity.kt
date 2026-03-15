package com.example.sincethen.widget

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.sincethen.R
import com.example.sincethen.data.SinceThenDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WidgetConfigActivity : AppCompatActivity() {
    private var appWidgetId = AppWidgetManager.INVALID_APPWIDGET_ID

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setResult(Activity.RESULT_CANCELED)
        setContentView(R.layout.activity_widget_config)

        appWidgetId = intent?.extras?.getInt(AppWidgetManager.EXTRA_APPWIDGET_ID, AppWidgetManager.INVALID_APPWIDGET_ID)
            ?: AppWidgetManager.INVALID_APPWIDGET_ID
        if (appWidgetId == AppWidgetManager.INVALID_APPWIDGET_ID) { finish(); return }

        val spinner = findViewById<Spinner>(R.id.eventSpinner)
        val darkSwitch = findViewById<Switch>(R.id.darkSwitch)
        val saveButton = findViewById<Button>(R.id.saveWidgetButton)

        lifecycleScope.launch {
            val events = withContext(Dispatchers.IO) { SinceThenDatabase.get(this@WidgetConfigActivity).eventDao().getAll() }
            val adapter = ArrayAdapter(this@WidgetConfigActivity, android.R.layout.simple_spinner_item, events.map { it.title })
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinner.adapter = adapter

            saveButton.setOnClickListener {
                val i = spinner.selectedItemPosition
                if (i !in events.indices) {
                    Toast.makeText(this@WidgetConfigActivity, R.string.add_event_before_widget, Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                WidgetPrefs.save(this@WidgetConfigActivity, appWidgetId, events[i].id, darkSwitch.isChecked)
                WidgetUpdater.updateAll(this@WidgetConfigActivity)
                setResult(Activity.RESULT_OK, intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId))
                finish()
            }
        }
    }
}
