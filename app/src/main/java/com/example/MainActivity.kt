package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.TableChart
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppTab
import com.example.ui.ExcelLingoViewModel
import com.example.ui.components.ExitLessonConfirmDialog
import com.example.ui.components.InfoModalDialog
import com.example.ui.components.ResetProgressConfirmDialog
import com.example.ui.components.ShopHeartsDialog
import com.example.ui.components.StudyCardDialog
import com.example.ui.components.TopHudBar
import com.example.ui.screens.CheatsheetScreen
import com.example.ui.screens.LearnPathScreen
import com.example.ui.screens.LessonOverlayScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SandboxScreen
import com.example.ui.theme.ExcelGreen
import com.example.ui.theme.ExcelGreenLight
import com.example.ui.theme.ExcelLingoTheme
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SurfaceBackground

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExcelLingoTheme {
                ExcelLingoApp()
            }
        }
    }
}

private data class BottomNavSpec(
    val tab: AppTab,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@Composable
fun ExcelLingoApp(
    viewModel: ExcelLingoViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.toastMessage) {
        val msg = state.toastMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearToast()
        }
    }

    val navItems = remember {
        listOf(
            BottomNavSpec(AppTab.LEARN, "Belajar", Icons.Rounded.Explore, Icons.Outlined.Explore, "nav_learn"),
            BottomNavSpec(AppTab.SANDBOX, "Lab Excel", Icons.Rounded.TableChart, Icons.Outlined.TableChart, "nav_sandbox"),
            BottomNavSpec(AppTab.CHEATSHEET, "Kamus", Icons.Rounded.MenuBook, Icons.Outlined.MenuBook, "nav_cheatsheet"),
            BottomNavSpec(AppTab.PROFILE, "Profil", Icons.Rounded.EmojiEvents, Icons.Outlined.EmojiEvents, "nav_profile")
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            containerColor = SurfaceBackground,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                TopHudBar(
                    streak = state.progress.streak,
                    xp = state.progress.xp,
                    gems = state.progress.gems,
                    hearts = state.progress.hearts,
                    soundEnabled = state.progress.soundEnabled,
                    onCourseClick = {
                        viewModel.showToast("Kursus Aktif: Microsoft Excel (Pemula → Pivot Master)")
                    },
                    onStreakClick = {
                        viewModel.showInfo(
                            "Runtunan Belajar (Streak)",
                            "Belajar minimal 1 level setiap hari untuk menjaga api runtunanmu tetap menyala! Konsistensi adalah kunci menguasai Excel."
                        )
                    },
                    onXpClick = {
                        viewModel.showInfo(
                            "Total Poin Pengalaman (XP)",
                            "Kumpulkan XP dari setiap pelajaran dan latihan rumus untuk naik peringkat dari Pemula Spreadsheet hingga Grandmaster Pivot & Data!"
                        )
                    },
                    onShopClick = viewModel::openShopModal,
                    onToggleSound = viewModel::toggleSound
                )
            },
            bottomBar = {
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 0.dp,
                    windowInsets = WindowInsets.navigationBars
                ) {
                    navItems.forEach { item ->
                        val selected = state.activeTab == item.tab
                        NavigationBarItem(
                            selected = selected,
                            onClick = { viewModel.switchTab(item.tab) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = {
                                Text(
                                    text = item.label,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = ExcelGreen,
                                selectedTextColor = ExcelGreen,
                                indicatorColor = ExcelGreenLight,
                                unselectedIconColor = SlateMuted,
                                unselectedTextColor = SlateMuted
                            ),
                            modifier = Modifier.testTag(item.testTag)
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (state.activeTab) {
                    AppTab.LEARN -> LearnPathScreen(
                        completedLevels = state.progress.completedLevels,
                        isLevelUnlocked = viewModel::isLevelUnlocked,
                        onStartLevel = viewModel::startLevel
                    )
                    AppTab.SANDBOX -> SandboxScreen(
                        grid = state.progress.sandboxGrid,
                        selectedCell = state.sandboxSelectedCell,
                        pivotConfig = state.progress.sandboxPivot,
                        onSelectCell = viewModel::selectSandboxCell,
                        onUpdateCell = viewModel::updateSandboxCell,
                        onApplyPreset = viewModel::applySandboxPreset,
                        onResetGrid = viewModel::resetSandboxGrid,
                        onUpdatePivot = viewModel::updateSandboxPivot
                    )
                    AppTab.CHEATSHEET -> CheatsheetScreen(
                        query = state.cheatsheetQuery,
                        onQueryChange = viewModel::updateCheatsheetQuery
                    )
                    AppTab.PROFILE -> ProfileScreen(
                        progress = state.progress,
                        onRequestReset = viewModel::requestResetProgress
                    )
                }
            }
        }

        // Fullscreen Lesson Arena Overlay
        AnimatedVisibility(
            visible = state.activeSession != null,
            enter = slideInVertically(initialOffsetY = { it / 6 }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it / 6 }) + fadeOut()
        ) {
            state.activeSession?.let { session ->
                LessonOverlayScreen(
                    session = session,
                    hearts = state.progress.hearts,
                    onRequestExit = viewModel::requestExitLesson,
                    onOpenStudyCard = viewModel::openStudyCardModal,
                    onSelectMcq = viewModel::selectMcqOption,
                    onSelectCell = viewModel::selectGridCell,
                    onAppendChip = viewModel::appendFormulaChip,
                    onUpdateFormula = viewModel::updateFormulaInput,
                    onBackspaceFormula = viewModel::backspaceFormula,
                    onUpdatePivot = viewModel::updateLessonPivot,
                    onUseHint = viewModel::useHint,
                    onPrimaryAction = viewModel::handlePrimaryLessonAction
                )
            }
        }

        // Modals
        state.infoDialog?.let { info ->
            InfoModalDialog(
                content = info,
                onDismiss = viewModel::dismissInfo
            )
        }

        if (state.showShopModal) {
            ShopHeartsDialog(
                hearts = state.progress.hearts,
                gems = state.progress.gems,
                onRefillWithGems = viewModel::refillHeartsWithGems,
                onFreePractice = viewModel::freePracticeRefill,
                onDismiss = viewModel::closeShopModal
            )
        }

        if (state.showStudyCardModal) {
            state.activeSession?.level?.lessonCard?.let { card ->
                StudyCardDialog(
                    card = card,
                    onDismiss = viewModel::closeStudyCardModal
                )
            }
        }

        if (state.showExitConfirmModal) {
            ExitLessonConfirmDialog(
                onContinue = viewModel::dismissExitConfirm,
                onExit = viewModel::exitLessonConfirmed
            )
        }

        if (state.showResetConfirmModal) {
            ResetProgressConfirmDialog(
                onCancel = viewModel::dismissResetConfirm,
                onConfirm = viewModel::executeResetProgress
            )
        }
    }
}
