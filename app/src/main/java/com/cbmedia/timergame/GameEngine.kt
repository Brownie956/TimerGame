package com.cbmedia.timergame

import com.cbmedia.timergame.model.Ending
import com.cbmedia.timergame.model.Game
import com.cbmedia.timergame.model.GameHistory
import com.cbmedia.timergame.model.GameState
import com.cbmedia.timergame.model.GameStatus
import com.cbmedia.timergame.model.Roll
import kotlin.random.Random
import kotlin.time.Clock

object GameEngine {
    fun startGame(
        initialRollsRemaining: Int,
    ): GameState =
        GameState(
            remainingRolls = initialRollsRemaining,
            status = GameStatus.ACTIVE,
            lastUpdatedAt = Clock.System.now(),
            history = GameHistory.empty,
        )

    fun roll(
        game: Game,
    ): GameState {
        val state = game.state

        val (rollX, rollY) = rollPairD6()
        val history = state.history.appendRoll(Roll(rollX, rollY))

        var updatedRemainingRolls = state.remainingRolls

        if (rollX > 4) {
            updatedRemainingRolls += 2
        }

        if (rollX == rollY) {
            updatedRemainingRolls++
        }

        val stateAfterRoll = state.copy(
            remainingRolls = updatedRemainingRolls - 1,
            history = history,
        )

        if (stateAfterRoll.remainingRolls < 0 || history.rollsSinceLastEnding > 40) {
            return calculateEnding(
                rollY = rollY,
                originalGameState = stateAfterRoll,
            )
        }

        return stateAfterRoll.copy(lastUpdatedAt = Clock.System.now())
    }
}

data class EndingResult(
    val ending: Ending,
    val loops: Int,
)

fun calculateEnding(rollY: Int, originalGameState: GameState): GameState =
    when (rollY) {
        1, 2 -> originalGameState.copy(
            remainingRolls = originalGameState.remainingRolls,
            status = GameStatus.COMPLETED,
            history = originalGameState.history.closeLoop(Ending.FINISH, startNextLoop = false),
            lastUpdatedAt = Clock.System.now(),
        )

        3, 4 -> originalGameState.copy(
            remainingRolls = 3,
            history = originalGameState.history.closeLoop(Ending.UNLUCKY_A),
            lastUpdatedAt = Clock.System.now(),
        )

        5 -> originalGameState.copy(
            remainingRolls = 3,
            history = originalGameState.history.closeLoop(Ending.UNLUCKY_B),
            lastUpdatedAt = Clock.System.now(),
        )

        else -> originalGameState.copy(
            remainingRolls = 3,
            history = originalGameState.history.closeLoop(Ending.RESTART),
            lastUpdatedAt = Clock.System.now(),
        )
    }

fun weightedD6(): Int {
    return if (Random.nextDouble() < 0.75) {
        Random.nextInt(1, 5)
    } else {
        Random.nextInt(5, 7)
    }
}

fun rollPairD6(): Pair<Int, Int> {
    val x = weightedD6()

    val y = if (Random.nextDouble() < 0.3) {
        x
    } else {
        generateSequence { weightedD6() }
            .first { it != x }
    }

    return x to y
}

fun simulateCountdown() {
    var countdown = 3
    var totalLoops = 0
    var loopsSinceLastEnding = 0

    val results = mutableListOf<EndingResult>()

    while (true) {
        totalLoops++
        loopsSinceLastEnding++

        val (y, z) = rollPairD6()

        if (y >= 5) {
            countdown += 2
        }

        if (y == z) {
            countdown += 1
        }

        countdown--

        if (countdown <= 0 || loopsSinceLastEnding > 40) {
            val (finalY, finalZ) = rollPairD6()

            if (finalY != finalZ) {
                when (finalZ) {
                    1, 2 -> {
                        results.add(
                            EndingResult(
                                ending = Ending.FINISH,
                                loops = loopsSinceLastEnding,
                            )
                        )
                        break
                    }

                    3, 4 -> {
                        results.add(
                            EndingResult(
                                ending = Ending.UNLUCKY_A,
                                loops = loopsSinceLastEnding,
                            )
                        )
                        countdown = 3
                        loopsSinceLastEnding = 0
                    }

                    5 -> {
                        results.add(
                            EndingResult(
                                ending = Ending.UNLUCKY_B,
                                loops = loopsSinceLastEnding,
                            )
                        )
                        countdown = 3
                        loopsSinceLastEnding = 0
                    }

                    6 -> {
                        results.add(
                            EndingResult(
                                ending = Ending.RESTART,
                                loops = loopsSinceLastEnding,
                            )
                        )
                        countdown = 3
                        loopsSinceLastEnding = 0
                    }
                }
            } else {
                countdown++
            }
        }
    }

    println("Total loops: $totalLoops")
    println("Results:")
    results.forEach {
        println("${it.ending} after ${it.loops} loops")
    }
}
