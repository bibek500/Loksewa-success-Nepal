package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.*
import com.example.ui.theme.LoksewaSuccessTheme
import com.example.ui.util.LocalIsNepali
import com.example.ui.util.tr
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.LoksewaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: LoksewaViewModel = viewModel()
            val state by viewModel.uiState.collectAsStateWithLifecycle()

            CompositionLocalProvider(LocalIsNepali provides state.prefs.isNepali) {
                LoksewaSuccessTheme(
                    darkTheme = state.prefs.darkMode,
                    isNepali = state.prefs.isNepali
                ) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        LoksewaAppRoot(viewModel = viewModel)
                    }
                }
            }
        }
    }
}

private data class NavTab(
    val screen: AppScreen,
    val labelEn: String,
    val labelNe: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val primaryTabs = listOf(
    NavTab(AppScreen.HOME, "Home", "गृह", Icons.Rounded.Home, Icons.Outlined.Home, "nav_home"),
    NavTab(AppScreen.PRACTICE, "Practice", "अभ्यास", Icons.Rounded.Quiz, Icons.Outlined.Quiz, "nav_practice"),
    NavTab(AppScreen.MOCK_TEST, "Mock Test", "परीक्षा", Icons.Rounded.Timer, Icons.Outlined.Timer, "nav_mock"),
    NavTab(AppScreen.RESULTS, "Results", "नतिजा", Icons.Rounded.BarChart, Icons.Outlined.BarChart, "nav_results"),
    NavTab(AppScreen.PROFILE, "Profile", "प्रोफाइल", Icons.Rounded.Person, Icons.Outlined.Person, "nav_profile"),
)

@Composable
private fun LoksewaAppRoot(viewModel: LoksewaViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.message) {
        val msg = state.message ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        viewModel.clearMessage()
    }

    if (!state.isReady) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val user = state.currentUser
    if (user == null) {
        AuthScreen(
            categories = state.categories,
            onLogin = viewModel::login,
            onRegister = viewModel::register,
            onResetPassword = viewModel::resetPassword,
            onToggleLanguage = viewModel::setLanguageNepali
        )
        return
    }

    val isSubScreen = state.currentScreen in listOf(
        AppScreen.OLD_PAPERS,
        AppScreen.STUDY_MATERIALS,
        AppScreen.NOTICES,
        AppScreen.SETTINGS,
        AppScreen.ADMIN
    )
    val hideChrome = isSubScreen || state.activePractice != null || state.activeMock != null

    // Handle Android Back button cleanly across sub-screens and non-home tabs
    BackHandler(enabled = state.currentScreen != AppScreen.HOME || state.activePractice != null || state.activeMock != null) {
        viewModel.navigateBack()
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWideScreen = maxWidth >= 600.dp

        val screenContent: @Composable (Modifier) -> Unit = { contentMod ->
            Box(
                modifier = contentMod.fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 840.dp)
                ) {
                    when (state.currentScreen) {
                        AppScreen.HOME -> HomeScreen(
                            user = user,
                            categories = state.categories,
                            questions = state.questions,
                            results = state.userResults,
                            notices = state.notices,
                            bookmarkedCount = state.bookmarkedIds.size,
                            onStartDailyQuiz = {
                                viewModel.startPractice(
                                    title = "Daily Quick Quiz",
                                    questions = state.questions.shuffled().take(10),
                                    mode = "DAILY",
                                    categoryId = "daily"
                                )
                            },
                            onOpenPractice = { viewModel.navigateTo(AppScreen.PRACTICE, resetStack = true) },
                            onOpenCategory = { catId -> viewModel.openCategoryPractice(catId) },
                            onNavigate = { viewModel.navigateTo(it) }
                        )

                        AppScreen.PRACTICE -> PracticeScreen(
                            categories = state.categories,
                            questions = state.questions,
                            bookmarkedIds = state.bookmarkedIds,
                            initialCategory = state.preselectedCategoryFilter,
                            activeSession = state.activePractice,
                            onStartPractice = viewModel::startPractice,
                            onAnswerQuestion = viewModel::answerPracticeQuestion,
                            onMoveIndex = viewModel::movePracticeIndex,
                            onFinishPractice = viewModel::finishPractice,
                            onClosePractice = viewModel::closePractice,
                            onToggleBookmark = viewModel::toggleBookmark,
                            onReportQuestion = viewModel::reportQuestion
                        )

                        AppScreen.MOCK_TEST -> MockTestScreen(
                            categories = state.categories,
                            mockTests = state.mockTests,
                            activeSession = state.activeMock,
                            onStartMock = viewModel::startMockTest,
                            onAnswer = viewModel::answerMockQuestion,
                            onToggleFlag = viewModel::toggleMockFlag,
                            onMoveIndex = viewModel::moveMockIndex,
                            onSubmitMock = viewModel::submitMockTest,
                            onCloseMock = viewModel::closeMockTest
                        )

                        AppScreen.RESULTS -> ResultsScreen(
                            results = state.userResults,
                            onStartPractice = { viewModel.navigateTo(AppScreen.PRACTICE, resetStack = true) }
                        )

                        AppScreen.PROFILE -> ProfileScreen(
                            user = user,
                            categories = state.categories,
                            results = state.userResults,
                            onUpdateProfile = viewModel::updateProfile,
                            onUpdatePhoto = viewModel::updateProfilePhoto,
                            onNavigate = { viewModel.navigateTo(it) },
                            onLogout = viewModel::logout
                        )

                        AppScreen.OLD_PAPERS -> OldPapersScreen(
                            categories = state.categories,
                            papers = state.oldPapers,
                            onBack = { viewModel.navigateBack() },
                            onShowMessage = viewModel::showMessage
                        )

                        AppScreen.STUDY_MATERIALS -> StudyMaterialsScreen(
                            materials = state.studyMaterials,
                            onBack = { viewModel.navigateBack() },
                            onShowMessage = viewModel::showMessage
                        )

                        AppScreen.NOTICES -> NoticesScreen(
                            notices = state.notices,
                            onMarkRead = viewModel::markNoticeRead,
                            onMarkAllRead = viewModel::markAllNoticesRead,
                            onBack = { viewModel.navigateBack() }
                        )

                        AppScreen.SETTINGS -> SettingsScreen(
                            prefs = state.prefs,
                            onSetDarkMode = viewModel::setDarkMode,
                            onSetLanguageNepali = viewModel::setLanguageNepali,
                            onSetNotifQuestions = viewModel::setNotifQuestions,
                            onSetNotifMocks = viewModel::setNotifMocks,
                            onSetNotifMaterials = viewModel::setNotifMaterials,
                            onSetNotifNotices = viewModel::setNotifNotices,
                            onSetDailyReminder = viewModel::setDailyReminder,
                            onSetReminderTime = viewModel::setReminderTime,
                            onChangePassword = viewModel::changePassword,
                            onLogout = viewModel::logout,
                            onDeleteAccount = viewModel::deleteAccount,
                            onBack = { viewModel.navigateBack() }
                        )

                        AppScreen.ADMIN -> AdminScreen(
                            currentUser = user,
                            categories = state.categories,
                            questions = state.questions,
                            oldPapers = state.oldPapers,
                            mockTests = state.mockTests,
                            studyMaterials = state.studyMaterials,
                            notices = state.notices,
                            allUsers = state.allUsers,
                            allResults = state.allResults,
                            onSaveQuestion = viewModel::adminSaveQuestion,
                            onDeleteQuestion = viewModel::adminDeleteQuestion,
                            onClearReport = viewModel::adminClearReport,
                            onSaveCategory = viewModel::adminSaveCategory,
                            onDeleteCategory = viewModel::adminDeleteCategory,
                            onSaveMockTest = viewModel::adminSaveMockTest,
                            onDeleteMockTest = viewModel::adminDeleteMockTest,
                            onSaveOldPaper = viewModel::adminSaveOldPaper,
                            onDeleteOldPaper = viewModel::adminDeleteOldPaper,
                            onSaveStudyMaterial = viewModel::adminSaveStudyMaterial,
                            onDeleteStudyMaterial = viewModel::adminDeleteStudyMaterial,
                            onSaveNotice = viewModel::adminSaveNotice,
                            onDeleteNotice = viewModel::adminDeleteNotice,
                            onDeleteStudent = viewModel::adminDeleteStudent,
                            onBack = { viewModel.navigateBack() }
                        )
                    }
                }
            }
        }

        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (!hideChrome && !isWideScreen) {
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surface, tonalElevation = 4.dp) {
                        primaryTabs.forEach { tab ->
                            val selected = state.currentScreen == tab.screen
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.navigateTo(tab.screen, resetStack = true) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.labelEn
                                    )
                                },
                                label = { Text(tr(tab.labelEn, tab.labelNe), maxLines = 1) },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            if (isWideScreen && !hideChrome) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
                        Spacer(Modifier.height(16.dp))
                        primaryTabs.forEach { tab ->
                            val selected = state.currentScreen == tab.screen
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.navigateTo(tab.screen, resetStack = true) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.labelEn
                                    )
                                },
                                label = { Text(tr(tab.labelEn, tab.labelNe)) },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                    screenContent(Modifier.weight(1f))
                }
            } else {
                val mod = if (isSubScreen) {
                    Modifier.padding(bottom = innerPadding.calculateBottomPadding())
                } else {
                    Modifier.padding(innerPadding)
                }
                screenContent(mod)
            }
        }
    }
}
