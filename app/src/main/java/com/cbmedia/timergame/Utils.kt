package com.cbmedia.timergame

import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlin.time.Duration
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Instant
import kotlin.time.toJavaInstant

fun Instant.toUKFormat(): String = this.toJavaInstant().atZone(ZoneId.systemDefault()).format(
    DateTimeFormatter.ofPattern("d MMM yyyy"))

fun formatKotlinDuration(minutes: Long): String {
    val duration = minutes.minutes
    val days = duration.inWholeDays
    val hours = duration.inWholeHours % 24
    val minutes = duration.inWholeMinutes % 60

    return when {
        days > 0 -> "${days}d ${hours}h ${minutes}m"
        hours > 0 -> "${hours}h ${minutes}m"
        else -> "${minutes}m"
    }
}
