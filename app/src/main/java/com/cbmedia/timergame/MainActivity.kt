package com.cbmedia.timergame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.cbmedia.timergame.ui.screens.Screen
import com.cbmedia.timergame.ui.screens.config.ConfigScreen
import com.cbmedia.timergame.ui.screens.config.ConfigUiState
import com.cbmedia.timergame.ui.screens.config.ConfigViewModel
import com.cbmedia.timergame.ui.screens.config.ConfigViewModelFactory
import com.cbmedia.timergame.ui.screens.game.GameScreen
import com.cbmedia.timergame.ui.screens.game.GameViewModel
import com.cbmedia.timergame.ui.screens.game.GameViewModelFactory
import com.cbmedia.timergame.ui.screens.home.HomeScreen
import com.cbmedia.timergame.ui.screens.home.HomeViewModel
import com.cbmedia.timergame.ui.screens.home.HomeViewModelFactory
import com.cbmedia.timergame.ui.theme.TimerGameTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TimerGameTheme {
                val app = application as TimerApplication
                val repository = app.gameRepository
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Screen.Home.route
                ) {
                    composable(Screen.Home.route) {
                        val viewModel: HomeViewModel = viewModel(
                            factory = HomeViewModelFactory(repository)
                        )

                        val games by viewModel.games.collectAsStateWithLifecycle()

                        HomeScreen(
                            games = games,
                            onGameClick = { gameId ->
                                navController.navigate(Screen.Game.createRoute(gameId))
                            },
                            onCreateNewGame = { navController.navigate(Screen.Config.route) },
                            onDeleteGame = viewModel::deleteGame,
                        )
                    }

                    composable(Screen.Config.route) {
                        val viewModel: ConfigViewModel = viewModel(
                            factory = ConfigViewModelFactory(repository)
                        )

                        ConfigScreen(
                            uiState = viewModel.uiState,
                            onGameNameChanged = viewModel::setGameName,
                            onInitialRollsRemainingChanged = viewModel::setInitialRollsRemaining,
                            onIntervalTimerAmountChanged = { amount -> viewModel.setIntervalTimer(amount = amount)},
                            onIntervalTimerUnitChanged = { unit -> viewModel.setIntervalTimer(unit = unit)},
                            onStartGame = {
                                viewModel.createGame { gameId ->
                                    navController.navigate(Screen.Game.createRoute(gameId)) {
                                        popUpTo(Screen.Home.route)
                                    }
                                }
                            }
                        )
                    }

                    composable(
                        route = Screen.Game.route,
                        arguments = listOf(
                            navArgument("gameId") {
                                type = NavType.LongType
                            }
                        )
                    ) { backStackEntry ->
                        val gameId = backStackEntry.arguments?.getLong("gameId")
                            ?: return@composable

                        val viewModel: GameViewModel = viewModel(
                            factory = GameViewModelFactory(repository)
                        )

                        LaunchedEffect(gameId) {
                            viewModel.loadGame(gameId)
                        }

                        val game by viewModel.game.collectAsStateWithLifecycle()

                        game?.let { currentGame ->
                            GameScreen(
                                game = currentGame,
                                onRoll = {},
                                onEndGameEarly = {}
                            )
                        }
                    }
                }
            }
        }
    }
}
