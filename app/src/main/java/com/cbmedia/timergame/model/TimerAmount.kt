package com.cbmedia.timergame.model

import kotlin.time.Duration

data class TimerAmount (
    val timeAmount: Int,
    val timeUnit: TimerUnit
)

enum class TimerUnit(
    val label: String,
    val minutesMultiplier: Long
) {
    MINUTES(label = "Minutes", minutesMultiplier = 1),
    HOURS(label = "Hours", minutesMultiplier = 60),
    DAYS(label = "Days", minutesMultiplier = 60 * 24)
}