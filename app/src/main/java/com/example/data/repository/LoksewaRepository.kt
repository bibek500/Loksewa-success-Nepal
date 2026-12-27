package com.example.data.repository

import com.example.data.local.*
import kotlinx.coroutines.flow.Flow

class LoksewaRepository(private val db: AppDatabase) {

    // Seed once on first launch
    suspend fun ensureSeeded() {
        if (db.categoryDao().count() == 0) {
            db.categoryDao().insertAll(SeedData.categories)
        }
        if (db.questionDao().count() == 0) {
            db.questionDao().insertAll(SeedData.questions)
        }
        if (db.oldPaperDao().count() == 0) {
            db.oldPaperDao().insertAll(SeedData.oldPapers)
        }
        if (db.mockTestDao().count() == 0) {
            db.mockTestDao().insertAll(SeedData.mockTests)
        }
        if (db.studyMaterialDao().count() == 0) {
            db.studyMaterialDao().insertAll(SeedData.studyMaterials)
        }
        if (db.noticeDao().count() == 0) {
            db.noticeDao().insertAll(SeedData.notices)
        }
        if (db.userDao().countUsers() == 0) {
            val adminSalt = PasswordHasher.generateSalt()
            db.userDao().insertUser(
                UserEntity(
                    fullName = "Loksewa Admin",
                    email = "admin@loksewa.np",
                    passwordHash = PasswordHasher.hashPassword("Admin@123", adminSalt),
                    passwordSalt = adminSalt,
                    phone = "9800000001",
                    selectedExamId = "shakha_adhikrit",
                    isAdmin = true
                )
            )
            val studentSalt = PasswordHasher.generateSalt()
            db.userDao().insertUser(
                UserEntity(
                    fullName = "Aarav Shrestha",
                    email = "student@loksewa.np",
                    passwordHash = PasswordHasher.hashPassword("Student@123", studentSalt),
                    passwordSalt = studentSalt,
                    phone = "9841234567",
                    selectedExamId = "nayab_subba",
                    isAdmin = false
                )
            )
        }
    }

    // Users / Auth
    fun observeUser(id: Long): Flow<UserEntity?> = db.userDao().observeUserById(id)
    fun observeAllUsers(): Flow<List<UserEntity>> = db.userDao().observeAllUsers()

    suspend fun login(email: String, password: String): Result<UserEntity> {
        val cleanEmail = email.trim()
        if (cleanEmail.isBlank() || password.isBlank()) {
            return Result.failure(IllegalArgumentException("Please enter both email and password."))
        }
        val user = db.userDao().getUserByEmail(cleanEmail)
            ?: return Result.failure(IllegalArgumentException("No account found for this email."))
        return if (PasswordHasher.verify(password, user.passwordSalt, user.passwordHash)) {
            Result.success(user)
        } else {
            Result.failure(IllegalArgumentException("Incorrect password. Please try again."))
        }
    }

    suspend fun register(
        fullName: String,
        email: String,
        password: String,
        phone: String,
        selectedExamId: String
    ): Result<UserEntity> {
        val cleanName = fullName.trim()
        val cleanEmail = email.trim().lowercase()
        if (cleanName.length < 2) return Result.failure(IllegalArgumentException("Enter your full name."))
        if (!cleanEmail.contains("@") || !cleanEmail.contains(".")) {
            return Result.failure(IllegalArgumentException("Enter a valid email address."))
        }
        if (password.length < 6) {
            return Result.failure(IllegalArgumentException("Password must be at least 6 characters."))
        }
        if (db.userDao().getUserByEmail(cleanEmail) != null) {
            return Result.failure(IllegalArgumentException("An account with this email already exists."))
        }
        val salt = PasswordHasher.generateSalt()
        val user = UserEntity(
            fullName = cleanName,
            email = cleanEmail,
            passwordHash = PasswordHasher.hashPassword(password, salt),
            passwordSalt = salt,
            phone = phone.trim(),
            selectedExamId = selectedExamId,
            isAdmin = false
        )
        val id = db.userDao().insertUser(user)
        return Result.success(user.copy(id = id))
    }

    suspend fun resetPasswordByEmail(email: String, newPassword: String): Result<Unit> {
        val user = db.userDao().getUserByEmail(email.trim())
            ?: return Result.failure(IllegalArgumentException("No local account found with that email."))
        if (newPassword.length < 6) {
            return Result.failure(IllegalArgumentException("New password must be at least 6 characters."))
        }
        val salt = PasswordHasher.generateSalt()
        db.userDao().updateUser(
            user.copy(
                passwordSalt = salt,
                passwordHash = PasswordHasher.hashPassword(newPassword, salt)
            )
        )
        return Result.success(Unit)
    }

    suspend fun changePassword(userId: Long, currentPassword: String, newPassword: String): Result<Unit> {
        val user = db.userDao().getUserById(userId)
            ?: return Result.failure(IllegalArgumentException("Account not found."))
        if (!PasswordHasher.verify(currentPassword, user.passwordSalt, user.passwordHash)) {
            return Result.failure(IllegalArgumentException("Current password is incorrect."))
        }
        if (newPassword.length < 6) {
            return Result.failure(IllegalArgumentException("New password must be at least 6 characters."))
        }
        val salt = PasswordHasher.generateSalt()
        db.userDao().updateUser(
            user.copy(
                passwordSalt = salt,
                passwordHash = PasswordHasher.hashPassword(newPassword, salt)
            )
        )
        return Result.success(Unit)
    }

    suspend fun updateProfile(user: UserEntity) = db.userDao().updateUser(user)

    suspend fun deleteAccount(userId: Long) {
        db.bookmarkDao().deleteForUser(userId)
        db.testResultDao().deleteForUser(userId)
        db.userDao().deleteUserById(userId)
    }

    // Categories
    fun observeCategories(): Flow<List<CategoryEntity>> = db.categoryDao().observeAll()
    suspend fun saveCategory(category: CategoryEntity) = db.categoryDao().insert(category)
    suspend fun deleteCategory(id: String) = db.categoryDao().deleteById(id)

    // Questions
    fun observeQuestions(): Flow<List<QuestionEntity>> = db.questionDao().observeAll()
    fun observeReportedQuestions(): Flow<List<QuestionEntity>> = db.questionDao().observeReported()
    suspend fun saveQuestion(question: QuestionEntity) {
        if (question.id == 0L) db.questionDao().insert(question)
        else db.questionDao().update(question)
    }
    suspend fun deleteQuestion(id: Long) = db.questionDao().deleteById(id)
    suspend fun reportQuestion(id: Long, reason: String) = db.questionDao().reportQuestion(id, reason)
    suspend fun clearQuestionReport(id: Long) = db.questionDao().clearReport(id)

    // Old papers
    fun observeOldPapers(): Flow<List<OldPaperEntity>> = db.oldPaperDao().observeAll()
    suspend fun saveOldPaper(paper: OldPaperEntity) = db.oldPaperDao().insert(paper)
    suspend fun deleteOldPaper(id: Long) = db.oldPaperDao().deleteById(id)

    // Mock tests
    fun observeMockTests(): Flow<List<MockTestEntity>> = db.mockTestDao().observeAll()
    suspend fun saveMockTest(mock: MockTestEntity) {
        if (mock.id == 0L) db.mockTestDao().insert(mock)
        else db.mockTestDao().update(mock)
    }
    suspend fun deleteMockTest(id: Long) = db.mockTestDao().deleteById(id)

    // Results
    fun observeResultsForUser(userId: Long): Flow<List<TestResultEntity>> =
        db.testResultDao().observeForUser(userId)
    fun observeAllResults(): Flow<List<TestResultEntity>> = db.testResultDao().observeAll()
    suspend fun saveResult(result: TestResultEntity): Long = db.testResultDao().insert(result)

    // Bookmarks
    fun observeBookmarks(userId: Long): Flow<List<Long>> =
        db.bookmarkDao().observeBookmarkedIds(userId)
    suspend fun toggleBookmark(userId: Long, questionId: Long, currentlyBookmarked: Boolean) {
        if (currentlyBookmarked) db.bookmarkDao().removeBookmark(userId, questionId)
        else db.bookmarkDao().addBookmark(BookmarkEntity(userId, questionId))
    }

    // Study materials
    fun observeStudyMaterials(): Flow<List<StudyMaterialEntity>> = db.studyMaterialDao().observeAll()
    suspend fun saveStudyMaterial(material: StudyMaterialEntity) {
        if (material.id == 0L) db.studyMaterialDao().insert(material)
        else db.studyMaterialDao().update(material)
    }
    suspend fun deleteStudyMaterial(id: Long) = db.studyMaterialDao().deleteById(id)

    // Notices
    fun observeNotices(): Flow<List<NoticeEntity>> = db.noticeDao().observeAll()
    suspend fun saveNotice(notice: NoticeEntity) = db.noticeDao().insert(notice)
    suspend fun markNoticeRead(id: Long) = db.noticeDao().markRead(id)
    suspend fun markAllNoticesRead() = db.noticeDao().markAllRead()
    suspend fun deleteNotice(id: Long) = db.noticeDao().deleteById(id)
}
