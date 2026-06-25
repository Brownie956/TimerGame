package com.cbmedia.timergame.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cbmedia.timergame.model.Game
import com.cbmedia.timergame.model.GameState
import com.cbmedia.timergame.model.GameStatus
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.minutes
import com.cbmedia.timergame.R
import com.cbmedia.timergame.formatKotlinDuration
import com.cbmedia.timergame.toUKFormat
import kotlin.time.Duration.Companion.hours

@Composable
fun GameSummaryCard(
    game: Game,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth(),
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
                    onClick = onDelete,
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
                Text("Interval: ${game.intervalTime}")
                Text("Total rolls")
                Text("Total rolls in loop")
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
                lastUpdatedAt = Clock.System.now().minus(15.minutes)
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
