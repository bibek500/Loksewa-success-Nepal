package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.*
import com.example.data.prefs.AppPreferences
import com.example.data.prefs.AppPrefsState
import com.example.data.repository.LoksewaRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

enum class AppScreen {
    HOME,
    PRACTICE,
    MOCK_TEST,
    RESULTS,
    PROFILE,
    OLD_PAPERS,
    STUDY_MATERIALS,
    NOTICES,
    SETTINGS,
    ADMIN
}

data class ActiveQuizSession(
    val title: String,
    val mode: String, // PRACTICE, DAILY, MOCK
    val categoryId: String,
    val mockTestId: Long? = null,
    val questions: List<QuestionEntity>,
    val currentIndex: Int = 0,
    val answers: Map<Long, Int> = emptyMap(),
    val flaggedIds: Set<Long> = emptySet(),
    val durationMinutes: Int = 0,
    val marksPerQuestion: Double = 2.0,
    val negativeMarking: Double = 0.0,
    val startedAtMillis: Long = System.currentTimeMillis(),
    val completedResult: TestResultEntity? = null
)

data class LoksewaUiState(
    val isReady: Boolean = false,
    val prefs: AppPrefsState = AppPrefsState(),
    val currentUser: UserEntity? = null,
    val allUsers: List<UserEntity> = emptyList(),
    val categories: List<CategoryEntity> = emptyList(),
    val questions: List<QuestionEntity> = emptyList(),
    val oldPapers: List<OldPaperEntity> = emptyList(),
    val mockTests: List<MockTestEntity> = emptyList(),
    val userResults: List<TestResultEntity> = emptyList(),
    val allResults: List<TestResultEntity> = emptyList(),
    val bookmarkedIds: Set<Long> = emptySet(),
    val studyMaterials: List<StudyMaterialEntity> = emptyList(),
    val notices: List<NoticeEntity> = emptyList(),
    val currentScreen: AppScreen = AppScreen.HOME,
    val backStack: List<AppScreen> = emptyList(),
    val activePractice: ActiveQuizSession? = null,
    val activeMock: ActiveQuizSession? = null,
    val preselectedCategoryFilter: String = "All",
    val message: String? = null
)

class LoksewaViewModel @JvmOverloads constructor(
    application: Application
) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    private val repo = LoksewaRepository(db)
    private val prefs = AppPreferences(application)

    private val _uiState = MutableStateFlow(LoksewaUiState())
    val uiState: StateFlow<LoksewaUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repo.ensureSeeded()
            _uiState.update { it.copy(isReady = true) }
        }

        viewModelScope.launch {
            prefs.prefsFlow.collect { prefState ->
                _uiState.update { it.copy(prefs = prefState) }
                if (prefState.loggedInUserId > 0L) {
                    observeUserScoped(prefState.loggedInUserId)
                } else {
                    _uiState.update {
                        it.copy(
                            currentUser = null,
                            userResults = emptyList(),
                            bookmarkedIds = emptySet(),
                            currentScreen = AppScreen.HOME,
                            backStack = emptyList(),
                            activePractice = null,
                            activeMock = null
                        )
                    }
                }
            }
        }

        viewModelScope.launch {
            combine(
                repo.observeCategories(),
                repo.observeQuestions(),
                repo.observeOldPapers(),
                repo.observeMockTests(),
                repo.observeStudyMaterials(),
            ) { cats, qs, papers, mocks, mats ->
                Tuple5(cats, qs, papers, mocks, mats)
            }.collect { (cats, qs, papers, mocks, mats) ->
                _uiState.update {
                    it.copy(
                        categories = cats,
                        questions = qs,
                        oldPapers = papers,
                        mockTests = mocks,
                        studyMaterials = mats
                    )
                }
            }
        }

        viewModelScope.launch {
            repo.observeNotices().collect { notices ->
                _uiState.update { it.copy(notices = notices) }
            }
        }

        viewModelScope.launch {
            repo.observeAllUsers().collect { users ->
                _uiState.update { it.copy(allUsers = users) }
            }
        }

        viewModelScope.launch {
            repo.observeAllResults().collect { results ->
                _uiState.update { it.copy(allResults = results) }
            }
        }
    }

    private var userJobId: Long = -1L
    private var userCollectJobs: MutableList<kotlinx.coroutines.Job> = mutableListOf()

    private fun observeUserScoped(userId: Long) {
        if (userJobId == userId) return
        userJobId = userId
        userCollectJobs.forEach { it.cancel() }
        userCollectJobs.clear()

        userCollectJobs += viewModelScope.launch {
            repo.observeUser(userId).collect { user ->
                _uiState.update { it.copy(currentUser = user) }
                if (user == null && _uiState.value.prefs.loggedInUserId == userId) {
                    prefs.clearSession()
                    userJobId = -1L
                }
            }
        }
        userCollectJobs += viewModelScope.launch {
            repo.observeResultsForUser(userId).collect { results ->
                _uiState.update { it.copy(userResults = results) }
            }
        }
        userCollectJobs += viewModelScope.launch {
            repo.observeBookmarks(userId).collect { ids ->
                _uiState.update { it.copy(bookmarkedIds = ids.toSet()) }
            }
        }
    }

    fun clearMessage() {
        _uiState.update { it.copy(message = null) }
    }

    fun showMessage(msg: String) {
        _uiState.update { it.copy(message = msg) }
    }

    // Navigation
    fun navigateTo(screen: AppScreen, resetStack: Boolean = false) {
        _uiState.update { state ->
            if (state.currentScreen == screen) return@update state
            if (resetStack) {
                state.copy(currentScreen = screen, backStack = emptyList())
            } else {
                state.copy(
                    currentScreen = screen,
                    backStack = state.backStack + state.currentScreen
                )
            }
        }
    }

    fun openCategoryPractice(categoryId: String) {
        _uiState.update {
            it.copy(
                preselectedCategoryFilter = categoryId,
                currentScreen = AppScreen.PRACTICE,
                backStack = if (it.currentScreen == AppScreen.PRACTICE) it.backStack else it.backStack + it.currentScreen
            )
        }
    }

    fun navigateBack(): Boolean {
        val state = _uiState.value
        if (state.activePractice != null) {
            _uiState.update { it.copy(activePractice = null) }
            return true
        }
        if (state.activeMock != null && state.activeMock.completedResult != null) {
            _uiState.update { it.copy(activeMock = null) }
            return true
        }
        if (state.backStack.isNotEmpty()) {
            val prev = state.backStack.last()
            _uiState.update {
                it.copy(
                    currentScreen = prev,
                    backStack = it.backStack.dropLast(1)
                )
            }
            return true
        }
        if (state.currentScreen != AppScreen.HOME) {
            _uiState.update { it.copy(currentScreen = AppScreen.HOME) }
            return true
        }
        return false
    }

    // Auth
    fun login(email: String, password: String, remember: Boolean, onResult: (Result<Unit>) -> Unit) {
        viewModelScope.launch {
            val res = repo.login(email, password)
            res.onSuccess { user ->
                prefs.setLoggedInUser(user.id, remember)
                onResult(Result.success(Unit))
            }.onFailure { err ->
                onResult(Result.failure(err))
            }
        }
    }

    fun register(
        fullName: String,
        email: String,
        password: String,
        phone: String,
        selectedExamId: String,
        onResult: (Result<Unit>) -> Unit
    ) {
        viewModelScope.launch {
            val res = repo.register(fullName, email, password, phone, selectedExamId)
            res.onSuccess { user ->
                prefs.setLoggedInUser(user.id, true)
                showMessage("Welcome to Loksewa Success Nepal!")
                onResult(Result.success(Unit))
            }.onFailure { err ->
                onResult(Result.failure(err))
            }
        }
    }

    fun resetPassword(email: String, newPassword: String, onResult: (Result<Unit>) -> Unit) {
        viewModelScope.launch {
            onResult(repo.resetPasswordByEmail(email, newPassword))
        }
    }

    fun changePassword(current: String, newPass: String, onResult: (Result<Unit>) -> Unit) {
        val uid = _uiState.value.currentUser?.id ?: return
        viewModelScope.launch {
            val res = repo.changePassword(uid, current, newPass)
            if (res.isSuccess) showMessage("Password updated successfully.")
            onResult(res)
        }
    }

    fun logout() {
        viewModelScope.launch {
            userJobId = -1L
            userCollectJobs.forEach { it.cancel() }
            userCollectJobs.clear()
            prefs.clearSession()
        }
    }

    fun deleteAccount() {
        val uid = _uiState.value.currentUser?.id ?: return
        viewModelScope.launch {
            userJobId = -1L
            userCollectJobs.forEach { it.cancel() }
            userCollectJobs.clear()
            repo.deleteAccount(uid)
            prefs.clearSession()
            showMessage("Account deleted.")
        }
    }

    fun updateProfile(fullName: String, phone: String, selectedExamId: String, photoUri: String? = null) {
        val current = _uiState.value.currentUser ?: return
        viewModelScope.launch {
            repo.updateProfile(
                current.copy(
                    fullName = fullName.trim().ifBlank { current.fullName },
                    phone = phone.trim(),
                    selectedExamId = selectedExamId,
                    photoUri = photoUri ?: current.photoUri
                )
            )
            showMessage("Profile updated.")
        }
    }

    fun updateProfilePhoto(photoUri: String) {
        val current = _uiState.value.currentUser ?: return
        viewModelScope.launch {
            repo.updateProfile(current.copy(photoUri = photoUri))
            showMessage("Profile photo updated.")
        }
    }

    // Bookmarks & Reports
    fun toggleBookmark(questionId: Long) {
        val uid = _uiState.value.currentUser?.id ?: return
        val isSaved = questionId in _uiState.value.bookmarkedIds
        viewModelScope.launch {
            repo.toggleBookmark(uid, questionId, isSaved)
            showMessage(if (isSaved) "Removed from bookmarks" else "Question bookmarked")
        }
    }

    fun reportQuestion(questionId: Long, reason: String) {
        viewModelScope.launch {
            repo.reportQuestion(questionId, reason.trim().ifBlank { "Incorrect option or explanation" })
            showMessage("Question reported for admin review.")
        }
    }

    // Practice Quiz
    fun startPractice(
        title: String,
        questions: List<QuestionEntity>,
        mode: String = "PRACTICE",
        categoryId: String = "all"
    ) {
        if (questions.isEmpty()) {
            showMessage("No questions available for this filter.")
            return
        }
        _uiState.update {
            it.copy(
                activePractice = ActiveQuizSession(
                    title = title,
                    mode = mode,
                    categoryId = categoryId,
                    questions = questions,
                    marksPerQuestion = 1.0,
                    negativeMarking = 0.0
                ),
                currentScreen = AppScreen.PRACTICE
            )
        }
    }

    fun answerPracticeQuestion(questionId: Long, selectedIndex: Int) {
        _uiState.update { state ->
            val session = state.activePractice ?: return@update state
            if (session.answers.containsKey(questionId)) return@update state
            state.copy(
                activePractice = session.copy(
                    answers = session.answers + (questionId to selectedIndex)
                )
            )
        }
    }

    fun movePracticeIndex(index: Int) {
        _uiState.update { state ->
            val session = state.activePractice ?: return@update state
            val clamped = index.coerceIn(0, session.questions.lastIndex)
            state.copy(activePractice = session.copy(currentIndex = clamped))
        }
    }

    fun finishPractice() {
        val state = _uiState.value
        val session = state.activePractice ?: return
        val uid = state.currentUser?.id ?: return
        val result = computeResult(uid, session)
        viewModelScope.launch {
            val savedId = repo.saveResult(result)
            _uiState.update {
                it.copy(activePractice = session.copy(completedResult = result.copy(id = savedId)))
            }
        }
    }

    fun closePractice() {
        _uiState.update { it.copy(activePractice = null) }
    }

    // Mock Test
    fun startMockTest(mock: MockTestEntity) {
        val allQs = _uiState.value.questions
        val matching = allQs.filter { it.categoryId == mock.categoryId }.shuffled()
        val others = allQs.filter { it.categoryId != mock.categoryId }.shuffled()
        val selected = (matching + others).take(mock.totalQuestions.coerceAtLeast(1))
        if (selected.isEmpty()) {
            showMessage("No questions found for this mock test.")
            return
        }
        _uiState.update {
            it.copy(
                activeMock = ActiveQuizSession(
                    title = if (it.prefs.isNepali) mock.titleNe else mock.titleEn,
                    mode = "MOCK",
                    categoryId = mock.categoryId,
                    mockTestId = mock.id,
                    questions = selected,
                    durationMinutes = mock.durationMinutes,
                    marksPerQuestion = mock.marksPerQuestion,
                    negativeMarking = mock.negativeMarking
                ),
                currentScreen = AppScreen.MOCK_TEST
            )
        }
    }

    fun answerMockQuestion(questionId: Long, selectedIndex: Int) {
        _uiState.update { state ->
            val session = state.activeMock ?: return@update state
            if (session.completedResult != null) return@update state
            val newAnswers = if (session.answers[questionId] == selectedIndex) {
                session.answers - questionId
            } else {
                session.answers + (questionId to selectedIndex)
            }
            state.copy(activeMock = session.copy(answers = newAnswers))
        }
    }

    fun toggleMockFlag(questionId: Long) {
        _uiState.update { state ->
            val session = state.activeMock ?: return@update state
            val newFlags = if (questionId in session.flaggedIds) session.flaggedIds - questionId
            else session.flaggedIds + questionId
            state.copy(activeMock = session.copy(flaggedIds = newFlags))
        }
    }

    fun moveMockIndex(index: Int) {
        _uiState.update { state ->
            val session = state.activeMock ?: return@update state
            val clamped = index.coerceIn(0, session.questions.lastIndex)
            state.copy(activeMock = session.copy(currentIndex = clamped))
        }
    }

    fun submitMockTest() {
        val state = _uiState.value
        val session = state.activeMock ?: return
        if (session.completedResult != null) return
        val uid = state.currentUser?.id ?: return
        val result = computeResult(uid, session)
        viewModelScope.launch {
            val savedId = repo.saveResult(result)
            _uiState.update {
                it.copy(activeMock = session.copy(completedResult = result.copy(id = savedId)))
            }
        }
    }

    fun closeMockTest() {
        _uiState.update { it.copy(activeMock = null) }
    }

    private fun computeResult(userId: Long, session: ActiveQuizSession): TestResultEntity {
        var correct = 0
        var wrong = 0
        val subjectStats = mutableMapOf<String, Pair<Int, Int>>() // subject -> (correct, total)

        session.questions.forEach { q ->
            val picked = session.answers[q.id]
            val prev = subjectStats[q.subject] ?: (0 to 0)
            if (picked != null) {
                if (picked == q.correctIndex) {
                    correct++
                    subjectStats[q.subject] = (prev.first + 1) to (prev.second + 1)
                } else {
                    wrong++
                    subjectStats[q.subject] = prev.first to (prev.second + 1)
                }
            } else {
                subjectStats[q.subject] = prev.first to (prev.second + 1)
            }
        }

        val total = session.questions.size
        val attempted = correct + wrong
        val skipped = total - attempted
        val totalMarks = total * session.marksPerQuestion
        val rawMarks = (correct * session.marksPerQuestion) - (wrong * session.negativeMarking)
        val marksObtained = rawMarks.coerceAtLeast(0.0)
        val accuracy = if (attempted == 0) 0.0 else (correct.toDouble() / attempted) * 100.0
        val elapsedSec = ((System.currentTimeMillis() - session.startedAtMillis) / 1000L).toInt().coerceAtLeast(1)
        val breakdownStr = subjectStats.entries.joinToString(";") { "${it.key}:${it.value.first}/${it.value.second}" }

        return TestResultEntity(
            userId = userId,
            mockTestId = session.mockTestId,
            categoryId = session.categoryId,
            title = session.title,
            mode = session.mode,
            totalQuestions = total,
            attempted = attempted,
            correct = correct,
            wrong = wrong,
            skipped = skipped,
            marksObtained = (marksObtained * 100.0).roundToInt() / 100.0,
            totalMarks = totalMarks,
            accuracyPercent = (accuracy * 10.0).roundToInt() / 10.0,
            durationSeconds = elapsedSec,
            subjectBreakdown = breakdownStr
        )
    }

    // Preferences
    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch { prefs.setDarkMode(enabled) }
    }

    fun setLanguageNepali(isNepali: Boolean) {
        viewModelScope.launch { prefs.setLanguageNepali(isNepali) }
    }

    fun setNotifQuestions(enabled: Boolean) {
        viewModelScope.launch { prefs.setNotifQuestions(enabled) }
    }

    fun setNotifMocks(enabled: Boolean) {
        viewModelScope.launch { prefs.setNotifMocks(enabled) }
    }

    fun setNotifMaterials(enabled: Boolean) {
        viewModelScope.launch { prefs.setNotifMaterials(enabled) }
    }

    fun setNotifNotices(enabled: Boolean) {
        viewModelScope.launch { prefs.setNotifNotices(enabled) }
    }

    fun setDailyReminder(enabled: Boolean) {
        viewModelScope.launch { prefs.setDailyReminder(enabled) }
    }

    fun setReminderTime(time: String) {
        viewModelScope.launch { prefs.setReminderTime(time) }
    }

    // Notices
    fun markNoticeRead(id: Long) {
        viewModelScope.launch { repo.markNoticeRead(id) }
    }

    fun markAllNoticesRead() {
        viewModelScope.launch {
            repo.markAllNoticesRead()
            showMessage("All notices marked as read.")
        }
    }

    // Admin CRUD
    fun adminSaveQuestion(question: QuestionEntity) {
        viewModelScope.launch {
            repo.saveQuestion(question)
            showMessage(if (question.id == 0L) "Question added." else "Question updated.")
        }
    }

    fun adminDeleteQuestion(id: Long) {
        viewModelScope.launch {
            repo.deleteQuestion(id)
            showMessage("Question deleted.")
        }
    }

    fun adminClearReport(id: Long) {
        viewModelScope.launch {
            repo.clearQuestionReport(id)
            showMessage("Report cleared.")
        }
    }

    fun adminSaveCategory(category: CategoryEntity) {
        viewModelScope.launch {
            repo.saveCategory(category)
            showMessage("Category saved.")
        }
    }

    fun adminDeleteCategory(id: String) {
        viewModelScope.launch {
            repo.deleteCategory(id)
            showMessage("Category deleted.")
        }
    }

    fun adminSaveMockTest(mock: MockTestEntity) {
        viewModelScope.launch {
            repo.saveMockTest(mock)
            showMessage("Mock test saved.")
        }
    }

    fun adminDeleteMockTest(id: Long) {
        viewModelScope.launch {
            repo.deleteMockTest(id)
            showMessage("Mock test deleted.")
        }
    }

    fun adminSaveOldPaper(paper: OldPaperEntity) {
        viewModelScope.launch {
            repo.saveOldPaper(paper)
            showMessage("Old paper added.")
        }
    }

    fun adminDeleteOldPaper(id: Long) {
        viewModelScope.launch {
            repo.deleteOldPaper(id)
            showMessage("Paper removed.")
        }
    }

    fun adminSaveStudyMaterial(material: StudyMaterialEntity) {
        viewModelScope.launch {
            repo.saveStudyMaterial(material)
            showMessage("Study material saved.")
        }
    }

    fun adminDeleteStudyMaterial(id: Long) {
        viewModelScope.launch {
            repo.deleteStudyMaterial(id)
            showMessage("Study material removed.")
        }
    }

    fun adminSaveNotice(notice: NoticeEntity) {
        viewModelScope.launch {
            repo.saveNotice(notice)
            showMessage("Notice published.")
        }
    }

    fun adminDeleteNotice(id: Long) {
        viewModelScope.launch {
            repo.deleteNotice(id)
            showMessage("Notice deleted.")
        }
    }

    fun adminDeleteStudent(userId: Long) {
        val currentId = _uiState.value.currentUser?.id
        if (userId == currentId) {
            showMessage("Cannot delete your currently logged-in admin account.")
            return
        }
        viewModelScope.launch {
            repo.deleteAccount(userId)
            showMessage("Student removed.")
        }
    }

    private data class Tuple5<A, B, C, D, E>(
        val first: A,
        val second: B,
        val third: C,
        val fourth: D,
        val fifth: E
    )
}
