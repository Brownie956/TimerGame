package com.cbmedia.timergame.ui.screens.config

import com.cbmedia.timergame.model.TimerAmount
import com.cbmedia.timergame.model.TimerUnit

data class ConfigUiState(
    val gameName: String = "",
    val initialRollsRemaining: String = "3",
    val intervalTimerAmount: String = "10",
    val intervalTimerUnit: TimerUnit = TimerUnit.MINUTES
)
