package com.cbmedia.timergame.data

import com.cbmedia.timergame.data.local.GameDao
import com.cbmedia.timergame.data.local.GameEntity
import com.cbmedia.timergame.model.Game
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GameRepository(
    private val gameDao: GameDao
) {
    fun observeGames(): Flow<List<Game>> =
        gameDao.observeGames()
            .map { entities -> entities.map(GameEntity::toGame) }

    fun observeGame(gameId: Long): Flow<Game?> =
        gameDao.observeGame(gameId)
            .map { entity -> entity?.toGame() }

    suspend fun createGame(game: Game): Long =
        gameDao.insertGame(game.toEntity().copy(id = 0))

    suspend fun updateGame(game: Game) =
        gameDao.updateGame(game.toEntity())

    suspend fun deleteGame(gameId: Long) =
        gameDao.deleteGame(gameId)
}
