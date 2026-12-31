package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.model.LevelsCatalog
import com.example.model.WorldTheme
import com.example.ui.screens.GameBoardScreen
import com.example.ui.screens.LevelMapScreen
import com.example.ui.screens.WorldHubScreen
import com.example.ui.theme.PeekabooPairsTheme
import com.example.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT,
            ),
            navigationBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT,
            ),
        )
        setContent {
            PeekabooPairsTheme {
                PeekabooPairsApp()
            }
        }
    }
}

private const val ROUTE_WORLD_HUB = "world_hub"
private const val ROUTE_LEVEL_MAP = "level_map/{worldId}"
private const val ROUTE_GAME_BOARD = "game_board/{levelNumber}"

private fun levelMapRoute(world: WorldTheme) = "level_map/${world.id}"
private fun gameBoardRoute(levelNumber: Int) = "game_board/$levelNumber"

@Composable
fun PeekabooPairsApp(
    gameViewModel: GameViewModel = viewModel(),
) {
    val navController = rememberNavController()
    val progress by gameViewModel.progress.collectAsStateWithLifecycle()
    val gameState by gameViewModel.gameState.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = ROUTE_WORLD_HUB,
    ) {
        composable(route = ROUTE_WORLD_HUB) {
            WorldHubScreen(
                progress = progress,
                onSelectWorld = { world ->
                    gameViewModel.playButtonTap()
                    navController.navigate(levelMapRoute(world))
                },
                onLockedWorldTap = { gameViewModel.playLockedBump() },
                onToggleSound = { gameViewModel.toggleSound() },
            )
        }

        composable(
            route = ROUTE_LEVEL_MAP,
            arguments = listOf(navArgument("worldId") { type = NavType.StringType }),
        ) { backStackEntry ->
            val world = WorldTheme.fromId(backStackEntry.arguments?.getString("worldId"))
            LevelMapScreen(
                world = world,
                progress = progress,
                onBack = {
                    gameViewModel.playButtonTap()
                    navController.popBackStack()
                },
                onSelectLevel = { levelNumber ->
                    navController.navigate(gameBoardRoute(levelNumber))
                },
                onLockedLevelTap = { gameViewModel.playLockedBump() },
                onToggleSound = { gameViewModel.toggleSound() },
            )
        }

        composable(
            route = ROUTE_GAME_BOARD,
            arguments = listOf(
                navArgument("levelNumber") { type = NavType.IntType },
            ),
        ) { backStackEntry ->
            val levelNumber = backStackEntry.arguments?.getInt("levelNumber") ?: 1

            LaunchedEffect(levelNumber) {
                gameViewModel.startLevel(levelNumber)
            }

            DisposableEffect(Unit) {
                onDispose {
                    gameViewModel.cancelBoardJobs()
                }
            }

            GameBoardScreen(
                gameState = gameState,
                isSoundEnabled = progress.isSoundEnabled,
                onBack = {
                    gameViewModel.playButtonTap()
                    gameViewModel.cancelBoardJobs()
                    val activeWorld = gameState.world
                    // Return directly to the active world's Level Map (even if we crossed into a new world!)
                    navController.navigate(levelMapRoute(activeWorld)) {
                        popUpTo(ROUTE_WORLD_HUB) { inclusive = false }
                        launchSingleTop = true
                    }
                },
                onRestart = {
                    gameViewModel.startLevel(gameState.levelSpec.levelNumber)
                },
                onToggleSound = { gameViewModel.toggleSound() },
                onSkipPreview = { gameViewModel.skipPreviewNow() },
                onHintClick = { gameViewModel.useHint() },
                onCardTap = { id -> gameViewModel.onCardTapped(id) },
                onNextLevel = {
                    val next = (gameState.levelSpec.levelNumber + 1)
                        .coerceAtMost(LevelsCatalog.TOTAL_LEVELS)
                    gameViewModel.startLevel(next)
                },
                onChooseWorlds = {
                    gameViewModel.playButtonTap()
                    gameViewModel.cancelBoardJobs()
                    navController.popBackStack(ROUTE_WORLD_HUB, inclusive = false)
                },
            )
        }
    }
}
