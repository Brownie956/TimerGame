package com.cbmedia.timergame.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cbmedia.timergame.data.GameRepository
import com.cbmedia.timergame.model.Game
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: GameRepository
) : ViewModel() {
    val games: StateFlow<List<Game>> =
        repository.observeGames()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    fun deleteGame(gameId: Long) =
        viewModelScope.launch {
            repository.deleteGame(gameId)
        }
}
