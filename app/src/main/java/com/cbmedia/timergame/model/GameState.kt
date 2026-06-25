package com.cbmedia.timergame.model

import kotlin.time.Instant

class GameState (
    val remainingRolls: Int,
    val status: GameStatus,
    val lastUpdatedAt: Instant
)
