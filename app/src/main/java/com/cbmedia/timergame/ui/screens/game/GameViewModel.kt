package com.cbmedia.timergame.ui.screens.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cbmedia.timergame.GameEngine
import com.cbmedia.timergame.data.GameRepository
import com.cbmedia.timergame.model.Game
import com.cbmedia.timergame.model.GameStatus
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.time.Clock

class GameViewModel(
    private val repository: GameRepository,
) : ViewModel() {

    private val _gameId = MutableStateFlow<Long?>(null)

    @OptIn(ExperimentalCoroutinesApi::class)
    val game: StateFlow<Game?> =
        _gameId
            .filterNotNull()
            .flatMapLatest { gameId ->
                repository.observeGame(gameId)
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = null,
            )

    fun loadGame(gameId: Long) {
        _gameId.value = gameId
    }

    fun roll() {
        val currentGame = game.value ?: return

        viewModelScope.launch {
            repository.updateGame(
                currentGame.copy(state = GameEngine.roll(currentGame)),
            )
        }
    }

    fun endGameEarly() {
        val currentGame = game.value ?: return

        viewModelScope.launch {
            repository.updateGame(
                currentGame.copy(
                    state = currentGame.state.copy(
                        status = GameStatus.ABANDONED,
                        lastUpdatedAt = Clock.System.now(),
                    ),
                    endedDate = Clock.System.now(),
                ),
            )
        }
    }
}
