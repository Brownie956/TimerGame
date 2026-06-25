package com.cbmedia.timergame

import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlin.time.Duration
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

fun formatCountdownDuration(duration: Duration): String {
    if (duration <= Duration.ZERO) return "0s"

    val totalSeconds = duration.inWholeSeconds
    val days = totalSeconds / 86_400
    val hours = (totalSeconds % 86_400) / 3_600
    val minutes = (totalSeconds % 3_600) / 60
    val seconds = totalSeconds % 60

    return when {
        days > 0 -> "${days}d ${hours}h ${minutes}m ${seconds}s"
        hours > 0 -> "${hours}h ${minutes}m ${seconds}s"
        minutes > 0 -> "${minutes}m ${seconds}s"
        else -> "${seconds}s"
    }
}
