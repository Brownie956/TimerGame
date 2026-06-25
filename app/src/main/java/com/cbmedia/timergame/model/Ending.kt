package com.cbmedia.timergame.model

import kotlinx.serialization.Serializable

@Serializable
enum class Ending {
    FINISH,
    UNLUCKY_A,
    UNLUCKY_B,
    RESTART
}
