package com.example.sincethen.util

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

object TimeFormatters {
    private val formatter = DateTimeFormatter.ofPattern("MMM d, yyyy h:mm a").withZone(ZoneId.systemDefault())
    fun formatEpoch(epochMillis: Long): String = formatter.format(Instant.ofEpochMilli(epochMillis))
}
