package com.cbmedia.timergame.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cbmedia.timergame.model.Ending
import com.cbmedia.timergame.model.GameHistory
import com.cbmedia.timergame.model.Loop
import com.cbmedia.timergame.model.Roll

@Composable
fun GameHistoryList(
    history: GameHistory,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text("Total rolls: ${history.totalRolls}")
            Text("Since last ending: ${history.rollsSinceLastEnding}")

        }

        Column(
            modifier = Modifier.fillMaxWidth(),
        ) {
            history.loops.forEachIndexed { index, loop ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Loop ${index + 1}:",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "${loop.rolls.size} rolls",
                        style = MaterialTheme.typography.bodySmall
                    )
                    loop.ending?.let {
                        Text(
                            text = "---> ${it.displayText}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
                loop.rolls.forEach { roll ->
                    Text(
                        text = "${roll.x}, ${roll.y}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameHistoryListPreview() {
    GameHistoryList(
        GameHistory(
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
        )
    )
}
