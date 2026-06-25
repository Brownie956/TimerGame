package com.cbmedia.timergame.model

import kotlinx.serialization.Serializable

@Serializable
data class GameHistory(
    val loops: List<Loop>,
) {
    val totalRolls: Int
        get() = loops.sumOf { it.rolls.size }

    val rollsSinceLastEnding: Int
        get() = loops.lastOrNull()
            ?.takeIf { it.ending == null }
            ?.rolls
            ?.size
            ?: 0

    val totalLoops: Int = loops.size

    fun appendRoll(roll: Roll): GameHistory {
        val current = loops.last()
        return copy(loops = loops.dropLast(1) + current.copy(rolls = current.rolls + roll))
    }

    fun closeLoop(ending: Ending, startNextLoop: Boolean = true): GameHistory {
        val current = loops.last()
        val closed = current.copy(ending = ending)
        val next = if (startNextLoop) listOf(Loop(emptyList(), null)) else emptyList()
        return copy(loops = loops.dropLast(1) + closed + next)
    }

    companion object {
        val empty: GameHistory
            get() = GameHistory(loops = listOf(Loop(emptyList(), null)))
    }
}

@Serializable
data class Loop(
    val rolls: List<Roll>,
    val ending: Ending? = null,
)

@Serializable
data class Roll(
    val x: Int,
    val y: Int,
)
