package com.cbmedia.timergame.data

import com.cbmedia.timergame.data.local.GameEntity
import com.cbmedia.timergame.data.local.GameHistoryJson
import com.cbmedia.timergame.model.Game
import com.cbmedia.timergame.model.GameState
import com.cbmedia.timergame.model.GameStatus
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Instant

fun Game.toEntity(): GameEntity =
    GameEntity(
        id = id,
        name = name,
        remainingRolls = state.remainingRolls,
        intervalTimeMinutes = intervalTime.inWholeMinutes,
        status = state.status.name,
        createdDate = createdDate.toEpochMilliseconds(),
        lastUpdatedAt = state.lastUpdatedAt.toEpochMilliseconds(),
        endedDate = endedDate?.toEpochMilliseconds(),
        historyJson = GameHistoryJson.encode(state.history),
    )

fun GameEntity.toGame(): Game =
    Game(
        id = id,
        name = name,
        state = GameState(
            remainingRolls = remainingRolls,
            status = GameStatus.valueOf(status),
            lastUpdatedAt = Instant.fromEpochMilliseconds(lastUpdatedAt),
            history = GameHistoryJson.decode(historyJson),
        ),
        createdDate = Instant.fromEpochMilliseconds(createdDate),
        intervalTime = intervalTimeMinutes.minutes,
        endedDate = endedDate?.let(Instant::fromEpochMilliseconds),
    )
