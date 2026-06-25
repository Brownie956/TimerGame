package com.cbmedia.timergame.model

data class GameHistory(
    val loops: List<Loop>,
)

data class Loop(
    val rolls: List<Roll>,
    val ending: Ending?
)

data class Roll(
    val x: Int,
    val y: Int
)
