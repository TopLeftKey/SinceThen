package com.example.sincethen.data

import androidx.room.TypeConverter

class Converters {
    @TypeConverter fun fromDisplayMode(value: DisplayMode): String = value.name
    @TypeConverter fun toDisplayMode(value: String): DisplayMode = DisplayMode.valueOf(value)
}
