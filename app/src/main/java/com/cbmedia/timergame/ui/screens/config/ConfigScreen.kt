package com.cbmedia.timergame.ui.screens.config

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cbmedia.timergame.model.TimerUnit
import com.cbmedia.timergame.ui.components.TimerInput
import com.cbmedia.timergame.ui.theme.TimerGameTheme

@Composable
fun ConfigScreen(
    uiState: ConfigUiState,
    onGameNameChanged: (String) -> Unit,
    onInitialRollsRemainingChanged: (String) -> Unit,
    onIntervalTimerAmountChanged: (String) -> Unit,
    onIntervalTimerUnitChanged: (TimerUnit) -> Unit,
    onStartGame: () -> Unit,
    modifier: Modifier = Modifier
) {
    TimerGameTheme() {
        Scaffold(
            modifier = modifier,
            bottomBar = {
                Surface(
                    tonalElevation = 3.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = onStartGame,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text("Start Game")
                        }
                    }
                }
            }
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 16.dp,
                    bottom = paddingValues.calculateBottomPadding() + 16.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    OutlinedTextField(
                        value = uiState.gameName,
                        onValueChange = onGameNameChanged,
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text("Game Name")
                        },
                        placeholder = {
                            Text("e.g Summer Challenge")
                        },
                        singleLine = true
                    )
                }

                item {
                    OutlinedTextField(
                        value = uiState.initialRollsRemaining,
                        onValueChange = onInitialRollsRemainingChanged,
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text("Initial rolls remaining")
                        },
                        placeholder = {
                            Text("3")
                        },
                        singleLine = true
                    )
                }

                item {
                    TimerInput(
                        label = "Interval timer",
                        amountText = uiState.intervalTimerAmount,
                        selectedUnit = uiState.intervalTimerUnit,
                        onAmountChange = onIntervalTimerAmountChanged,
                        onUnitChange = onIntervalTimerUnitChanged,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ConfigScreenPreview() {
    ConfigScreen(
        uiState = ConfigUiState(),
        onGameNameChanged = {},
        onInitialRollsRemainingChanged = {},
        onIntervalTimerAmountChanged = {},
        onIntervalTimerUnitChanged = {},
        onStartGame = {},
    )
}
