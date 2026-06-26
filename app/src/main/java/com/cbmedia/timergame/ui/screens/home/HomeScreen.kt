package com.cbmedia.timergame.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cbmedia.timergame.R
import com.cbmedia.timergame.model.Game
import com.cbmedia.timergame.model.GameHistory
import com.cbmedia.timergame.model.GameState
import com.cbmedia.timergame.model.GameStatus
import com.cbmedia.timergame.ui.components.EmptyGamesSummaryCard
import com.cbmedia.timergame.ui.components.GameSummaryCard
import com.cbmedia.timergame.ui.theme.TimerGameTheme
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days

@Composable
fun HomeScreen(
    games: List<Game>,
    onGameClick: (Long) -> Unit,
    onCreateNewGame: () -> Unit,
    onDeleteGame: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeGames = games.filter { it.state.status == GameStatus.ACTIVE }
    val completedGames = games.filter { it.state.status == GameStatus.COMPLETED }
    val abandonedGames = games.filter { it.state.status == GameStatus.ABANDONED }

    TimerGameTheme() {
        Scaffold(
            modifier = modifier,
            floatingActionButton = {
                FloatingActionButton(
                    onClick = onCreateNewGame
                ) {
                    Icon(
                        painter = painterResource(R.drawable.outline_add_24),
                        contentDescription = "Create new game"
                    )
                }
            }
        ) { paddingValues ->
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        text = "Active Games",
                        style = MaterialTheme.typography.headlineMedium
                    )
                }

                if (activeGames.isEmpty()) {
                    item {
                        EmptyGamesSummaryCard()
                    }
                } else {
                    items(
                        items = activeGames,
                        key = { it.id }
                    ) { game ->
                        GameSummaryCard(
                            game = game,
                            onClick = { onGameClick(game.id) },
                            onDelete = { onDeleteGame(game.id) }
                        )
                    }
                }

                if (completedGames.isNotEmpty()) {
                    item {
                        Text(
                            text = "Completed Games",
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }

                    items(
                        items = completedGames,
                        key = { it.id }
                    ) { game ->
                        GameSummaryCard(
                            game = game,
                            onClick = { onGameClick(game.id) },
                            onDelete = { onDeleteGame(game.id) }
                        )
                    }
                }

                if (abandonedGames.isNotEmpty()) {
                    item {
                        Text(
                            text = "Abandoned Games",
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }

                    items(
                        items = abandonedGames,
                        key = { it.id }
                    ) { game ->
                        GameSummaryCard(
                            game = game,
                            onClick = { onGameClick(game.id) },
                            onDelete = { onDeleteGame(game.id) }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    HomeScreen(
        games = listOf(
            Game(
                id = 1,
                name = "Summer Challenge",
                state = GameState(
                    remainingRolls = 3,
                    status = GameStatus.ACTIVE,
                    lastUpdatedAt = Clock.System.now().minus(1.days),
                    history = GameHistory.empty,
                ),
                createdDate = Clock.System.now().minus(3.days),
                intervalTime = 1.days
            ),
            Game(
                id = 2,
                name = "Winter Challenge",
                state = GameState(
                    remainingRolls = 3,
                    status = GameStatus.COMPLETED,
                    lastUpdatedAt = Clock.System.now().minus(1.days),
                    history = GameHistory.empty,
                ),
                createdDate = Clock.System.now().minus(3.days),
                intervalTime = 1.days,
            ),
            Game(
                id = 3,
                name = "Autumn Challenge",
                state = GameState(
                    remainingRolls = 3,
                    status = GameStatus.ABANDONED,
                    lastUpdatedAt = Clock.System.now().minus(1.days),
                    history = GameHistory.empty,
                ),
                createdDate = Clock.System.now().minus(3.days),
                intervalTime = 1.days,
            )
        ),
        onGameClick = {},
        onCreateNewGame = {},
        onDeleteGame = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenEmptyPreview() {
    HomeScreen(
        games = emptyList(),
        onGameClick = {},
        onCreateNewGame = {},
        onDeleteGame = {}
    )
}
