package com.cbmedia.timergame.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class GameEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val remainingRolls: Int,
    val intervalTimeMinutes: Long,
    val status: String,
    val createdDate: Long,
    val lastUpdatedAt: Long,
    val endedDate: Long?,
    val historyJson: String,
)
