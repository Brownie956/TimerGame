package com.cbmedia.timergame.ui.screens.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cbmedia.timergame.model.Game
import com.cbmedia.timergame.model.GameStatus
import java.util.Locale.getDefault
import kotlin.time.Clock
import kotlin.time.Duration.Companion.minutes
import kotlin.toString
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.tooling.preview.Preview
import com.cbmedia.timergame.formatKotlinDuration
import com.cbmedia.timergame.model.GameState
import kotlin.time.Duration.Companion.days

@Composable
fun GameScreen(
    game: Game,
    onRoll: () -> Unit,
    onEndGameEarly: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state = game.state
    val isGameActive = game.state.status == GameStatus.ACTIVE
    val intervalHasPassed = Clock.System.now() >= state.lastUpdatedAt + game.intervalTime
    val canRoll = isGameActive && intervalHasPassed

    Scaffold(
        modifier = Modifier,
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onRoll,
                    enabled = canRoll,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Draw Card")
                }

                OutlinedButton(
                    onClick = onEndGameEarly,
                    enabled = isGameActive,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("End Game Early")
                }
            }
        }
    ) { paddingValues ->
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
                        text = "Time Remaining",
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
                    text = "Total time - ${formatKotlinDuration((Clock.System.now() - game.createdDate).inWholeMinutes)}",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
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
                lastUpdatedAt = Clock.System.now().minus(1.days)
            ),
            createdDate = Clock.System.now().minus(5.days),
            intervalTime = 1.days,
        ),
        onRoll = {},
        onEndGameEarly = {}
    )
}
