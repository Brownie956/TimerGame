package com.cbmedia.timergame.ui.screens.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cbmedia.timergame.formatTimerDuration
import com.cbmedia.timergame.model.Ending
import com.cbmedia.timergame.model.Game
import com.cbmedia.timergame.model.GameHistory
import com.cbmedia.timergame.model.GameState
import com.cbmedia.timergame.model.GameStatus
import com.cbmedia.timergame.model.Loop
import com.cbmedia.timergame.model.Roll
import com.cbmedia.timergame.ui.components.GameHistoryList
import com.cbmedia.timergame.ui.components.remainingTimeUntilNextRoll
import com.cbmedia.timergame.ui.components.remainingTotalTime
import com.cbmedia.timergame.ui.theme.TimerGameTheme
import kotlin.time.Clock
import kotlin.time.Duration.Companion.ZERO
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.minutes

@Composable
fun GameScreen(
    game: Game,
    onRoll: () -> Unit,
    onEndGameEarly: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state = game.state
    val isGameActive = game.state.status == GameStatus.ACTIVE
    val timeUntilNextRoll = remainingTimeUntilNextRoll(
        lastUpdatedAt = state.lastUpdatedAt,
        intervalTime = game.intervalTime,
    )
    val totalTime = remainingTotalTime(
        game.createdDate
    )
    val canRoll = isGameActive && timeUntilNextRoll <= ZERO

    TimerGameTheme() {
        var showEndGameConfirmation by rememberSaveable { mutableStateOf(false) }

        Scaffold(
            modifier = modifier,
            bottomBar = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (!canRoll && isGameActive) {
                        Text(
                            text = "Next roll in ${formatTimerDuration(timeUntilNextRoll)}",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center,
                        )
                    }

                    Button(
                        onClick = onRoll,
                        enabled = canRoll,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Roll")
                    }

                    OutlinedButton(
                        onClick = {
                            showEndGameConfirmation = true
                        },
                        enabled = isGameActive,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("End game")
                    }
                }
            }
        ) { paddingValues ->
            if (showEndGameConfirmation) {
                AlertDialog(
                    onDismissRequest = {
                        showEndGameConfirmation = false
                    },
                    title = {
                        Text("End game early?")
                    },
                    text = {
                        Text("Are you sure you want to end the game \"${game.name}\" early? This cannot be undone.")
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                showEndGameConfirmation = false
                                onEndGameEarly()
                            }
                        ) {
                            Text("End game")
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                showEndGameConfirmation = false
                            }
                        ) {
                            Text("Cancel")
                        }
                    }
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    if (isGameActive) {
                        Text(
                            text = "Rolls remaining",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = game.state.remainingRolls.toString(),
                            style = MaterialTheme.typography.displayLarge
                        )
                    } else {
                        Text(
                            text = "Game ${game.state.status.toString().lowercase(LocalLocale.current.platformLocale)}",
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }
                }

                item {
                    Text(
                        text = if (game.endedDate == null) {
                            "Total time - ${formatTimerDuration(totalTime)}"
                        } else {
                            "Total time - ${formatTimerDuration(game.endedDate.minus(game.createdDate))}"
                        },
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                item {
                    GameHistoryList(game.state.history)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameScreenPreview() {
    GameScreen(
        game = Game(
            id = 1,
            name = "Summer Challenge",
            state = GameState(
                remainingRolls = 3,
                status = GameStatus.ACTIVE,
                lastUpdatedAt = Clock.System.now().minus(1.days + 15.minutes),
                history = GameHistory(
                    listOf(
                        Loop(
                            rolls = listOf(
                                Roll(2,5),
                                Roll(2,5),
                                Roll(2,5),
                            ),
                            ending = Ending.UNLUCKY_A
                        ),
                        Loop(
                            rolls = listOf(
                                Roll(2,5),
                                Roll(2,5),
                                Roll(2,5),
                                Roll(2,5),
                            ),
                            ending = Ending.UNLUCKY_B
                        ),
                        Loop(
                            rolls = listOf(
                                Roll(2,5),
                                Roll(2,5),
                                Roll(2,5),
                                Roll(2,5),
                            ),
                        )
                    )
                ),
            ),
            createdDate = Clock.System.now().minus(5.days),
            intervalTime = 1.days,
        ),
        onRoll = {},
        onEndGameEarly = {}
    )
}
