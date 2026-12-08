package com.example.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.Assignment
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.AccountTree
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.components.ShareAppDialog
import com.example.ui.screens.CaseStudiesScreen
import com.example.ui.screens.CertificateScreen
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.ConceptMapScreen
import com.example.ui.screens.EvaluationScreen
import com.example.ui.screens.GuideAndObjectivesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MaterialsScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.ReflectionScreen
import com.example.ui.screens.SimulationScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.VideosScreen
import com.example.ui.viewmodel.RantaiTernakViewModel
import kotlinx.coroutines.launch

private data class TopLevelDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@Composable
fun RantaiTernakApp(
    viewModel: RantaiTernakViewModel = viewModel()
) {
    val navController = rememberNavController()
    val progress by viewModel.progress.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    var showShareDialog by remember { mutableStateOf(false) }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val topDestinations = remember {
        listOf(
            TopLevelDestination(
                route = AppRoutes.HOME,
                label = "Beranda",
                selectedIcon = Icons.Filled.Home,
                unselectedIcon = Icons.Outlined.Home,
                testTag = "nav_home"
            ),
            TopLevelDestination(
                route = AppRoutes.MATERIALS,
                label = "Materi",
                selectedIcon = Icons.AutoMirrored.Filled.MenuBook,
                unselectedIcon = Icons.AutoMirrored.Outlined.MenuBook,
                testTag = "nav_materials"
            ),
            TopLevelDestination(
                route = AppRoutes.CONCEPT_MAP,
                label = "Peta",
                selectedIcon = Icons.Filled.AccountTree,
                unselectedIcon = Icons.Outlined.AccountTree,
                testTag = "nav_concept_map"
            ),
            TopLevelDestination(
                route = AppRoutes.SIMULATION,
                label = "Simulasi",
                selectedIcon = Icons.Filled.Analytics,
                unselectedIcon = Icons.Outlined.Analytics,
                testTag = "nav_simulation"
            ),
            TopLevelDestination(
                route = AppRoutes.EVALUATION,
                label = "Evaluasi",
                selectedIcon = Icons.AutoMirrored.Filled.Assignment,
                unselectedIcon = Icons.AutoMirrored.Outlined.Assignment,
                testTag = "nav_evaluation"
            )
        )
    }

    val topRoutesSet = remember { topDestinations.map { it.route }.toSet() }
    val showTopLevelNav = currentRoute in topRoutesSet

    fun showMessage(msg: String) {
        coroutineScope.launch {
            snackbarHostState.showSnackbar(msg)
        }
    }

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(AppRoutes.HOME) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (showTopLevelNav && !useNavigationRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        topDestinations.forEach { dest ->
                            val selected = navBackStackEntry?.destination?.hierarchy?.any {
                                it.route == dest.route
                            } == true
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label, maxLines = 1) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopLevelNav && useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        topDestinations.forEach { dest ->
                            val selected = navBackStackEntry?.destination?.hierarchy?.any {
                                it.route == dest.route
                            } == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    NavHost(
                        navController = navController,
                        startDestination = AppRoutes.SPLASH
                    ) {
                        composable(AppRoutes.SPLASH) {
                            SplashScreen(
                                onFinished = {
                                    navController.navigate(AppRoutes.HOME) {
                                        popUpTo(AppRoutes.SPLASH) { inclusive = true }
                                    }
                                }
                            )
                        }

                        composable(AppRoutes.HOME) {
                            HomeScreen(
                                progress = progress,
                                onNavigate = { route ->
                                    if (route in topRoutesSet) {
                                        navigateTopLevel(route)
                                    } else {
                                        navController.navigate(route)
                                    }
                                },
                                onOpenShareDialog = { showShareDialog = true },
                                onResetProgress = {
                                    viewModel.resetAllProgress()
                                    showMessage("Semua progres lokal berhasil dihapus.")
                                }
                            )
                        }

                        composable(AppRoutes.GUIDE_OBJECTIVES) {
                            GuideAndObjectivesScreen(
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(AppRoutes.MATERIALS) {
                            MaterialsScreen(
                                progress = progress,
                                onSelectChapter = { chapterId ->
                                    navController.navigate(AppRoutes.chapterDetailRoute(chapterId))
                                }
                            )
                        }

                        composable(
                            route = AppRoutes.CHAPTER_DETAIL,
                            arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val chapterId = backStackEntry.arguments?.getString("chapterId") ?: "bab_1"
                            ChapterDetailScreen(
                                chapterId = chapterId,
                                isCompleted = progress.completedChapterIds.contains(chapterId),
                                onToggleComplete = { ch ->
                                    viewModel.toggleChapterCompleted(ch.id, ch.title)
                                },
                                onOpenNextChapter = { nextId ->
                                    navController.navigate(AppRoutes.chapterDetailRoute(nextId)) {
                                        popUpTo(AppRoutes.MATERIALS)
                                    }
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(AppRoutes.CONCEPT_MAP) {
                            ConceptMapScreen()
                        }

                        composable(AppRoutes.VIDEOS) {
                            VideosScreen(
                                customVideoUrls = progress.customVideoUrls,
                                onUpdateVideoUrl = { vidId, url ->
                                    viewModel.updateVideoUrl(vidId, url)
                                    showMessage("Tautan video diperbarui.")
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(AppRoutes.SIMULATION) {
                            SimulationScreen(
                                bestSimulationScore = progress.bestSimulationScore,
                                onRecordSimulation = { score ->
                                    viewModel.recordSimulationResult(score)
                                },
                                onBack = { navigateTopLevel(AppRoutes.HOME) }
                            )
                        }

                        composable(AppRoutes.CASE_STUDIES) {
                            CaseStudiesScreen(
                                completedCaseIds = progress.completedCaseStudyIds,
                                savedNotes = progress.caseStudyNotes,
                                onSaveNote = { id, title, note ->
                                    viewModel.saveCaseStudyNote(id, title, note)
                                },
                                onSavedSnackbar = { showMessage(it) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(AppRoutes.QUIZ) {
                            QuizScreen(
                                bestQuizScore = progress.bestQuizScore,
                                onRecordQuiz = { score, correct, total ->
                                    viewModel.recordQuizResult(score, correct, total)
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(AppRoutes.EVALUATION) {
                            EvaluationScreen(
                                bestEvaluationScore = progress.bestEvaluationScore,
                                onRecordEvaluation = { score, correct, total ->
                                    viewModel.recordEvaluationResult(score, correct, total)
                                },
                                onOpenMaterials = { navigateTopLevel(AppRoutes.MATERIALS) },
                                onOpenCertificate = { navController.navigate(AppRoutes.CERTIFICATE) },
                                onBack = { navigateTopLevel(AppRoutes.HOME) }
                            )
                        }

                        composable(AppRoutes.REFLECTION) {
                            ReflectionScreen(
                                savedAnswers = progress.reflectionAnswers,
                                onSaveReflections = { answers ->
                                    viewModel.saveReflections(answers)
                                },
                                onSavedSnackbar = { showMessage(it) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(AppRoutes.CERTIFICATE) {
                            CertificateScreen(
                                progress = progress,
                                onSaveParticipantName = { name ->
                                    viewModel.saveParticipantName(name)
                                },
                                onSnackbar = { showMessage(it) },
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showShareDialog) {
        ShareAppDialog(
            onDismiss = { showShareDialog = false },
            onCopiedToast = { showMessage(it) }
        )
    }
}
