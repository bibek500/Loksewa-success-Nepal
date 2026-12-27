package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserEntity::class,
        CategoryEntity::class,
        QuestionEntity::class,
        OldPaperEntity::class,
        MockTestEntity::class,
        TestResultEntity::class,
        BookmarkEntity::class,
        StudyMaterialEntity::class,
        NoticeEntity::class,
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
    abstract fun questionDao(): QuestionDao
    abstract fun oldPaperDao(): OldPaperDao
    abstract fun mockTestDao(): MockTestDao
    abstract fun testResultDao(): TestResultDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun studyMaterialDao(): StudyMaterialDao
    abstract fun noticeDao(): NoticeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "loksewa_success_nepal.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
