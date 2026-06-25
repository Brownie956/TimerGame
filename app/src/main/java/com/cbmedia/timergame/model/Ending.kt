package com.cbmedia.timergame.model

import kotlinx.serialization.Serializable

@Serializable
enum class Ending(val displayText: String) {
    FINISH("Finished"),
    UNLUCKY_A("Forfeit A - Start back at 3"),
    UNLUCKY_B("Forfeit B - Start back at 3"),
    RESTART("Restart - Start back at 3")
}
