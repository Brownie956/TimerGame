package com.cbmedia.timergame.model

import kotlin.time.Duration
import kotlin.time.Instant

data class Game(
    val id: Long,
    val name: String,
    val state: GameState,
    val createdDate: Instant,
    val intervalTime: Duration,
    val endedDate: Instant? = null,
)
