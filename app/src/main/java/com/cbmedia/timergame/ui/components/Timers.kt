package com.cbmedia.timergame.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import kotlin.time.Clock
import kotlin.time.Duration
import kotlin.time.Duration.Companion.ZERO
import kotlin.time.Instant

@Composable
fun remainingTimeUntilNextRoll(
    lastUpdatedAt: Instant,
    intervalTime: Duration,
): Duration {
    val nextRollAt = lastUpdatedAt + intervalTime
    var currentTime by remember { mutableStateOf(Clock.System.now()) }

    LaunchedEffect(nextRollAt) {
        while (true) {
            currentTime = Clock.System.now()
            val remaining = nextRollAt - currentTime
            if (remaining <= ZERO) break
            delay(minOf(1_000L, remaining.inWholeMilliseconds))
        }
        currentTime = Clock.System.now()
    }

    return (nextRollAt - currentTime).coerceAtLeast(ZERO)
}

@Composable
fun remainingTotalTime(
    createdAt: Instant,
): Duration {
    var currentTime by remember { mutableStateOf(Clock.System.now()) }

    LaunchedEffect(createdAt) {
        while (true) {
            currentTime = Clock.System.now()
            val totalTime = currentTime - createdAt
            delay(1_000L)
        }
    }

    return currentTime - createdAt
}
