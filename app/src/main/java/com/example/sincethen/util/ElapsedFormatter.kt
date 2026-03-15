package com.example.sincethen.util

import com.example.sincethen.data.DisplayMode
import com.example.sincethen.data.EventEntity
import java.time.Duration
import java.time.Instant
import java.time.ZoneId
import java.time.temporal.ChronoUnit
import kotlin.math.max

object ElapsedFormatter {
    fun format(event: EventEntity, nowMillis: Long = System.currentTimeMillis()): String {
        val duration = Duration.ofMillis(max(0L, nowMillis - event.epochMillis))
        return when (event.displayMode) {
            DisplayMode.TOTAL_SECONDS -> "${duration.seconds} seconds"
            DisplayMode.TOTAL_MINUTES -> "${duration.toMinutes()} minutes"
            DisplayMode.TOTAL_HOURS -> "${duration.toHours()} hours"
            DisplayMode.TOTAL_DAYS -> "${duration.toDays()} days"
            DisplayMode.TOTAL_WEEKS -> "${duration.toDays() / 7} weeks"
            DisplayMode.MINUTES_SECONDS -> {
                val totalSeconds = duration.seconds
                "${totalSeconds / 60}m : ${totalSeconds % 60}s"
            }
            DisplayMode.HOURS_MINUTES_SECONDS -> {
                val s = duration.seconds
                "${s / 3600}h : ${(s % 3600) / 60}m : ${s % 60}s"
            }
            DisplayMode.DAYS_HOURS_MINUTES_SECONDS -> {
                val s = duration.seconds
                "${s / 86400}d : ${(s % 86400) / 3600}h : ${(s % 3600) / 60}m : ${s % 60}s"
            }
            DisplayMode.YEARS_DAYS_HOURS_MINUTES_SECONDS,
            DisplayMode.CUSTOM -> breakdown(
                startMillis = event.epochMillis,
                nowMillis = nowMillis,
                showYears = event.showYears,
                showDays = event.showDays,
                showHours = event.showHours,
                showMinutes = event.showMinutes,
                showSeconds = event.showSeconds
            )
        }
    }

    private fun breakdown(
        startMillis: Long,
        nowMillis: Long,
        showYears: Boolean,
        showDays: Boolean,
        showHours: Boolean,
        showMinutes: Boolean,
        showSeconds: Boolean
    ): String {
        val zone = ZoneId.systemDefault()
        val end = Instant.ofEpochMilli(nowMillis).atZone(zone)
        var cursor = Instant.ofEpochMilli(startMillis).atZone(zone)

        val years = ChronoUnit.YEARS.between(cursor, end).coerceAtLeast(0)
        cursor = cursor.plusYears(years)
        val days = ChronoUnit.DAYS.between(cursor, end).coerceAtLeast(0)
        cursor = cursor.plusDays(days)
        val hours = ChronoUnit.HOURS.between(cursor, end).coerceAtLeast(0)
        cursor = cursor.plusHours(hours)
        val minutes = ChronoUnit.MINUTES.between(cursor, end).coerceAtLeast(0)
        cursor = cursor.plusMinutes(minutes)
        val seconds = ChronoUnit.SECONDS.between(cursor, end).coerceAtLeast(0)

        val parts = buildList {
            if (showYears) add("${years}y")
            if (showDays) add("${days}d")
            if (showHours) add("${hours}h")
            if (showMinutes) add("${minutes}m")
            if (showSeconds) add("${seconds}s")
        }
        return if (parts.isEmpty()) "0s" else parts.joinToString(" : ")
    }
}
