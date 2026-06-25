package com.cbmedia.timergame

import android.app.Application
import androidx.room.Room
import com.cbmedia.timergame.data.GameRepository
import com.cbmedia.timergame.data.local.AppDatabase

class TimerApplication : Application() {
    lateinit var gameRepository: GameRepository
        private set

    override fun onCreate() {
        super.onCreate()

        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "timerGame.db"
        ).build()

        gameRepository = GameRepository(database.gameDao())
    }
}
