package com.example.data.prefs

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "loksewa_preferences")

data class AppPrefsState(
    val loggedInUserId: Long = -1L,
    val darkMode: Boolean = false,
    val useSystemTheme: Boolean = false,
    val isNepali: Boolean = false,
    val notifQuestions: Boolean = true,
    val notifMocks: Boolean = true,
    val notifMaterials: Boolean = true,
    val notifNotices: Boolean = true,
    val dailyReminderEnabled: Boolean = true,
    val reminderTime: String = "07:00 AM",
    val rememberSession: Boolean = true,
)

class AppPreferences(private val context: Context) {
    private object Keys {
        val LOGGED_IN_USER_ID = longPreferencesKey("logged_in_user_id")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val USE_SYSTEM_THEME = booleanPreferencesKey("use_system_theme")
        val IS_NEPALI = booleanPreferencesKey("is_nepali")
        val NOTIF_QUESTIONS = booleanPreferencesKey("notif_questions")
        val NOTIF_MOCKS = booleanPreferencesKey("notif_mocks")
        val NOTIF_MATERIALS = booleanPreferencesKey("notif_materials")
        val NOTIF_NOTICES = booleanPreferencesKey("notif_notices")
        val DAILY_REMINDER = booleanPreferencesKey("daily_reminder")
        val REMINDER_TIME = stringPreferencesKey("reminder_time")
        val REMEMBER_SESSION = booleanPreferencesKey("remember_session")
    }

    val prefsFlow: Flow<AppPrefsState> = context.dataStore.data.map { prefs ->
        AppPrefsState(
            loggedInUserId = prefs[Keys.LOGGED_IN_USER_ID] ?: -1L,
            darkMode = prefs[Keys.DARK_MODE] ?: false,
            useSystemTheme = prefs[Keys.USE_SYSTEM_THEME] ?: false,
            isNepali = prefs[Keys.IS_NEPALI] ?: false,
            notifQuestions = prefs[Keys.NOTIF_QUESTIONS] ?: true,
            notifMocks = prefs[Keys.NOTIF_MOCKS] ?: true,
            notifMaterials = prefs[Keys.NOTIF_MATERIALS] ?: true,
            notifNotices = prefs[Keys.NOTIF_NOTICES] ?: true,
            dailyReminderEnabled = prefs[Keys.DAILY_REMINDER] ?: true,
            reminderTime = prefs[Keys.REMINDER_TIME] ?: "07:00 AM",
            rememberSession = prefs[Keys.REMEMBER_SESSION] ?: true,
        )
    }

    suspend fun setLoggedInUser(userId: Long, remember: Boolean = true) {
        context.dataStore.edit {
            it[Keys.LOGGED_IN_USER_ID] = userId
            it[Keys.REMEMBER_SESSION] = remember
        }
    }

    suspend fun clearSession() {
        context.dataStore.edit {
            it[Keys.LOGGED_IN_USER_ID] = -1L
        }
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit {
            it[Keys.DARK_MODE] = enabled
            it[Keys.USE_SYSTEM_THEME] = false
        }
    }

    suspend fun setLanguageNepali(isNepali: Boolean) {
        context.dataStore.edit { it[Keys.IS_NEPALI] = isNepali }
    }

    suspend fun setNotifQuestions(enabled: Boolean) {
        context.dataStore.edit { it[Keys.NOTIF_QUESTIONS] = enabled }
    }

    suspend fun setNotifMocks(enabled: Boolean) {
        context.dataStore.edit { it[Keys.NOTIF_MOCKS] = enabled }
    }

    suspend fun setNotifMaterials(enabled: Boolean) {
        context.dataStore.edit { it[Keys.NOTIF_MATERIALS] = enabled }
    }

    suspend fun setNotifNotices(enabled: Boolean) {
        context.dataStore.edit { it[Keys.NOTIF_NOTICES] = enabled }
    }

    suspend fun setDailyReminder(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DAILY_REMINDER] = enabled }
    }

    suspend fun setReminderTime(time: String) {
        context.dataStore.edit { it[Keys.REMINDER_TIME] = time }
    }
}
