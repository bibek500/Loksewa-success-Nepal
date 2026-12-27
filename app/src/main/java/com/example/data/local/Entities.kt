package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val fullName: String,
    val email: String,
    val passwordHash: String,
    val passwordSalt: String,
    val phone: String = "",
    val selectedExamId: String = "nayab_subba",
    val photoUri: String = "",
    val isAdmin: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey val id: String,
    val nameEn: String,
    val nameNe: String,
    val descriptionEn: String,
    val descriptionNe: String,
    val iconKey: String,
    val colorHex: Long
)

@Entity(tableName = "questions")
data class QuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val categoryId: String,
    val subject: String,
    val questionEn: String,
    val questionNe: String,
    val optionAEn: String,
    val optionBEn: String,
    val optionCEn: String,
    val optionDEn: String,
    val optionANe: String,
    val optionBNe: String,
    val optionCNe: String,
    val optionDNe: String,
    val correctIndex: Int, // 0..3
    val explanationEn: String,
    val explanationNe: String,
    val year: String = "",
    val examTag: String = "",
    val isReported: Boolean = false,
    val reportReason: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "old_papers")
data class OldPaperEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val categoryId: String,
    val titleEn: String,
    val titleNe: String,
    val year: String,
    val subject: String,
    val totalQuestions: Int,
    val pdfUri: String = "",
    val paperContent: String,
    val answerKeyText: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "mock_tests")
data class MockTestEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val categoryId: String,
    val titleEn: String,
    val titleNe: String,
    val durationMinutes: Int,
    val totalQuestions: Int,
    val marksPerQuestion: Double = 2.0,
    val negativeMarking: Double = 0.4, // 20% of 2 marks
    val passingPercentage: Int = 40,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "results")
data class TestResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long,
    val mockTestId: Long? = null,
    val categoryId: String,
    val title: String,
    val mode: String, // MOCK, PRACTICE, DAILY
    val totalQuestions: Int,
    val attempted: Int,
    val correct: Int,
    val wrong: Int,
    val skipped: Int,
    val marksObtained: Double,
    val totalMarks: Double,
    val accuracyPercent: Double,
    val durationSeconds: Int,
    val subjectBreakdown: String, // "GK:3/4;IQ:2/2"
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks", primaryKeys = ["userId", "questionId"])
data class BookmarkEntity(
    val userId: Long,
    val questionId: Long,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "study_materials")
data class StudyMaterialEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val subject: String,
    val titleEn: String,
    val titleNe: String,
    val summaryEn: String,
    val summaryNe: String,
    val contentBody: String,
    val pdfUri: String = "",
    val readMinutes: Int = 10,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "notices")
data class NoticeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val titleEn: String,
    val titleNe: String,
    val bodyEn: String,
    val bodyNe: String,
    val category: String, // EXAM, MOCK, QUESTION, MATERIAL, GENERAL
    val publishedDate: String,
    val isRead: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
