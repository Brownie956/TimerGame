package com.cbmedia.timergame.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cbmedia.timergame.model.Game
import com.cbmedia.timergame.model.GameHistory
import com.cbmedia.timergame.model.GameState
import com.cbmedia.timergame.model.GameStatus
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.minutes
import com.cbmedia.timergame.R
import com.cbmedia.timergame.formatTimerDuration
import com.cbmedia.timergame.model.Ending
import com.cbmedia.timergame.model.Loop
import com.cbmedia.timergame.model.Roll
import com.cbmedia.timergame.toUKFormat
import kotlin.time.Duration.Companion.ZERO

@Composable
fun GameSummaryCard(
    game: Game,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showDeleteConfirmation by rememberSaveable { mutableStateOf(false) }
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

    if (showDeleteConfirmation) {
        AlertDialog(
            onDismissRequest = {
                showDeleteConfirmation = false
            },
            title = {
                Text("Delete game?")
            },
            text = {
                Text("Are you sure you want to delete \"${game.name}\"? This cannot be undone.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirmation = false
                        onDelete()
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirmation = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth(),
//        colors = CardDefaults.cardColors(
//            containerColor = cardColor(game)
//        )
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = game.name,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.weight(1f)
                )

                IconButton(
                    onClick = {
                        showDeleteConfirmation = true
                    },
                ) {
                    Icon(
                        painter = painterResource(R.drawable.outline_delete_24),
                        contentDescription = "Delete game"
                    )
                }
            }

            Row {
                Text(
                    text = "${game.state.remainingRolls} rolls remaining",
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            Column {
                Text("Start date: ${game.createdDate.toUKFormat()}")
                Text(
                    text = if (game.endedDate == null) {
                        "Total time: ${formatTimerDuration(totalTime)}"
                    } else {
                        "Total time: ${formatTimerDuration(game.endedDate.minus(game.createdDate))}"
                    },
                )
                Text("Interval: ${game.intervalTime}")
                Text("Total rolls: ${game.state.history.totalRolls}")
                Text("Total loops: ${game.state.history.totalLoops}")
                Text("Total rolls in current loop: ${game.state.history.rollsSinceLastEnding}")
                if (isGameActive) {
                    Text(
                        text = if (!canRoll) {
                            "Can you roll? -> No. Next roll in ${formatTimerDuration(timeUntilNextRoll)}"
                        } else {
                            "Can you roll? -> Yes"
                        },
                        modifier = Modifier.padding(top = 16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun EmptyGamesSummaryCard(
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
        ) {
            Text(
                text = "No games yet",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Create a new game to get started.",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

private fun cardColor(game: Game): Color =
    when (game.state.status) {
        GameStatus.ACTIVE -> Color(0xFF76E2FF)
        GameStatus.COMPLETED -> Color(0xFF00BB51)
        GameStatus.ABANDONED -> Color(0xFFC0C0C0)
    }

@Preview(showBackground = true)
@Composable
private fun GameSummaryCardPreview() {
    GameSummaryCard(
        game = Game(
            id = 1,
            name = "Summer Challenge",
            state = GameState(
                remainingRolls = 7,
                status = GameStatus.ACTIVE,
                lastUpdatedAt = Clock.System.now().minus(15.minutes),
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
            createdDate = Clock.System.now().minus(10.days),
            intervalTime = 1.days,
            endedDate = null
        ),
        onClick = {},
        onDelete = {},
    )
}

@Preview(showBackground = true)
@Composable
private fun EmptyGamesSummaryCardPreview() {
    EmptyGamesSummaryCard()
}
