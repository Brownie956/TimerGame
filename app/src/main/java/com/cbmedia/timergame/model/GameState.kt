package com.cbmedia.timergame.model

import kotlin.time.Instant

data class GameState(
    val remainingRolls: Int,
    val status: GameStatus,
    val lastUpdatedAt: Instant,
    val history: GameHistory,
)
