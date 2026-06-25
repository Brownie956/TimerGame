package com.cbmedia.timergame.ui.screens.config

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cbmedia.timergame.GameEngine
import com.cbmedia.timergame.data.GameRepository
import com.cbmedia.timergame.model.Game
import com.cbmedia.timergame.model.TimerUnit
import com.cbmedia.timergame.toUKFormat
import kotlinx.coroutines.launch
import kotlin.time.Clock
import kotlin.time.Duration.Companion.minutes

class ConfigViewModel(
    private val repository: GameRepository
) : ViewModel() {
    var uiState by mutableStateOf(ConfigUiState())
        private set

    fun setGameName(gameName: String) {
        uiState = uiState.copy(gameName = gameName)
    }

    fun setInitialRollsRemaining(rolls: String) {
        uiState = uiState.copy(initialRollsRemaining = rolls)
    }

    fun setIntervalTimer(
        amount: String = uiState.intervalTimerAmount,
        unit: TimerUnit = uiState.intervalTimerUnit
    ) {
        uiState = uiState.copy(
            intervalTimerAmount = amount,
            intervalTimerUnit = unit
        )
    }

    fun createGame(
        onGameCreated: (Long) -> Unit
    ) {
        val rolls = uiState.initialRollsRemaining.toIntOrNull() ?: return
        val intervalTimerAmount = uiState.intervalTimerAmount.toIntOrNull() ?: return

        viewModelScope.launch {
            val intervalTime = intervalTimerAmount * uiState.intervalTimerUnit.minutesMultiplier
            val game = Game(
                id = 0,
                name = uiState.gameName.ifBlank { Clock.System.now().toUKFormat() },
                state = GameEngine.startGame(rolls),
                createdDate = Clock.System.now(),
                intervalTime = intervalTime.minutes,
            )

            val gameId = repository.createGame(game)
            onGameCreated(gameId)
        }
    }
}
