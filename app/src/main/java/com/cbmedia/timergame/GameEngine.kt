package com.cbmedia.timergame

import com.cbmedia.timergame.model.Ending
import com.cbmedia.timergame.model.Game
import com.cbmedia.timergame.model.GameState
import com.cbmedia.timergame.model.GameStatus
import kotlin.random.Random
import kotlin.time.Clock

object GameEngine {
    fun startGame(
        initialRollsRemaining: Int,
    ): GameState =
        GameState(
            remainingRolls = initialRollsRemaining,
            status = GameStatus.ACTIVE,
            lastUpdatedAt = Clock.System.now()
        )

    fun roll(
        game: Game
    ): GameState {
        val state = game.state

        // TODO: Move these to state
        val results = mutableListOf<EndingResult>()
        var totalRolls = 0
        var totalRollsSinceLastEnding = 0

        var updatedRemainingRolls = state.remainingRolls
        var updatedStatus = state.status


        val rollX = weightedD6()
        val rollY = weightedD6()
        totalRolls++

        if (rollX > 4) {
            updatedRemainingRolls += 2
        }

        if (rollX == rollY) {
            updatedRemainingRolls++
        }

        if (updatedRemainingRolls <= 0 || totalRollsSinceLastEnding > 40) {
            return calculateEnding(rollX = rollX, rollY = rollY, originalGameState = state)
        } else {
            totalRollsSinceLastEnding++
            return GameState(
                remainingRolls = updatedRemainingRolls,
                status = state.status,
                lastUpdatedAt = Clock.System.now()
            )
        }

    }
}

data class EndingResult(
    val ending: Ending,
    val loops: Int
)

fun calculateEnding(rollX: Int, rollY: Int, originalGameState: GameState): GameState {
    var updatedRemainingRolls = originalGameState.remainingRolls

    if (rollX > 4) {
        updatedRemainingRolls += 2
    }

    if (rollX == rollY) {
        updatedRemainingRolls += 1
    }

    if (rollX == rollY) {
        return GameState(
            remainingRolls = originalGameState.remainingRolls + 1,
            status = originalGameState.status,
            lastUpdatedAt = Clock.System.now()
        )
    } else {
        when (rollY) {
            1, 2 -> {
//                results.add(
//                    EndingResult(
//                        ending = Ending.UNLOCK_C,
//                        loops = loopsSinceLastEnding
//                    )
//                )
                return GameState(
                    remainingRolls = originalGameState.remainingRolls,
                    status = GameStatus.COMPLETED,
                    lastUpdatedAt = Clock.System.now()
                )
            }
            3, 4 -> {
//                results.add(
//                    EndingResult(
//                        ending = Ending.UNLOCK_R,
//                        loops = loopsSinceLastEnding
//                    )
//                )
                return GameState(
                    remainingRolls = 3,
                    status = originalGameState.status,
                    lastUpdatedAt = Clock.System.now()
                )
            }
            5 -> {
//                results.add(
//                    EndingResult(
//                        ending = Ending.LOCKED_R,
//                        loops = loopsSinceLastEnding
//                    )
//                )
                return GameState(
                    remainingRolls = 3,
                    status = originalGameState.status,
                    lastUpdatedAt = Clock.System.now()
                )
            }
            else -> {
//                results.add(
//                    EndingResult(
//                        ending = Ending.RESTART,
//                        loops = loopsSinceLastEnding
//                    )
//                )
                return GameState(
                    remainingRolls = 3,
                    status = originalGameState.status,
                    lastUpdatedAt = Clock.System.now()
                )
            }
        }
    }
}

fun weightedD6(): Int {
    return if (Random.nextDouble() < 0.7) {
        Random.nextInt(1, 5) // 1-4, 80% chance
    } else {
        Random.nextInt(5, 7) // 5-6, 20% chance
    }
}

fun simulateCountdown() {
    var countdown = 3
    var totalLoops = 0
    var loopsSinceLastEnding = 0

    val results = mutableListOf<EndingResult>()

    while (true) {
        totalLoops++
        loopsSinceLastEnding++

        val y = weightedD6()
        val z = weightedD6()

        if (y >= 5) {
            countdown += 2
        }

        if (y == z) {
            countdown += 1
        }

        countdown--

        if (countdown <= 0 || loopsSinceLastEnding > 40) {
            val finalY = weightedD6()
            val finalZ = weightedD6()

            if (finalY != finalZ) {
                when (finalZ) {
                    1, 2 -> {
                        results.add(
                            EndingResult(
                                ending = Ending.FINISH,
                                loops = loopsSinceLastEnding
                            )
                        )
                        break
                    }

                    3, 4 -> {
                        results.add(
                            EndingResult(
                                ending = Ending.UNLUCKY_A,
                                loops = loopsSinceLastEnding
                            )
                        )
                        countdown = 3
                        loopsSinceLastEnding = 0
                    }

                    5 -> {
                        results.add(
                            EndingResult(
                                ending = Ending.UNLUCKY_B,
                                loops = loopsSinceLastEnding
                            )
                        )
                        countdown = 3
                        loopsSinceLastEnding = 0
                    }

                    6 -> {
                        results.add(
                            EndingResult(
                                ending = Ending.RESTART,
                                loops = loopsSinceLastEnding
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
