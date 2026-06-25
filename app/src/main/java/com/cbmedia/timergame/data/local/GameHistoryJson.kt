package com.cbmedia.timergame.data.local

import com.cbmedia.timergame.model.GameHistory
import kotlinx.serialization.json.Json

object GameHistoryJson {
    private val json = Json { ignoreUnknownKeys = true }

    fun encode(history: GameHistory): String =
        json.encodeToString(history)

    fun decode(value: String): GameHistory =
        json.decodeFromString(value)
}
