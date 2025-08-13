package com.example.prepsutra.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "prepsutra_preferences")

@Singleton
class PreferencesManager @Inject constructor(
    private val context: Context
) {
    private object PreferenceKeys {
        val IS_FIRST_LAUNCH = booleanPreferencesKey("is_first_launch")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val LAST_SYNC_TIME = longPreferencesKey("last_sync_time")
        val USER_TOKEN = stringPreferencesKey("user_token")
        val SELECTED_LANGUAGE = stringPreferencesKey("selected_language")
    }

    val isFirstLaunch: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[PreferenceKeys.IS_FIRST_LAUNCH] ?: true
    }

    val isDarkMode: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[PreferenceKeys.DARK_MODE] ?: false
    }

    val notificationsEnabled: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[PreferenceKeys.NOTIFICATIONS_ENABLED] ?: true
    }

    val lastSyncTime: Flow<Long> = context.dataStore.data.map { preferences ->
        preferences[PreferenceKeys.LAST_SYNC_TIME] ?: 0L
    }

    val userToken: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[PreferenceKeys.USER_TOKEN]
    }

    val selectedLanguage: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[PreferenceKeys.SELECTED_LANGUAGE] ?: "en"
    }

    suspend fun setFirstLaunch(isFirstLaunch: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferenceKeys.IS_FIRST_LAUNCH] = isFirstLaunch
        }
    }

    suspend fun setDarkMode(isDarkMode: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferenceKeys.DARK_MODE] = isDarkMode
        }
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferenceKeys.NOTIFICATIONS_ENABLED] = enabled
        }
    }

    suspend fun setLastSyncTime(timestamp: Long) {
        context.dataStore.edit { preferences ->
            preferences[PreferenceKeys.LAST_SYNC_TIME] = timestamp
        }
    }

    suspend fun setUserToken(token: String?) {
        context.dataStore.edit { preferences ->
            if (token != null) {
                preferences[PreferenceKeys.USER_TOKEN] = token
            } else {
                preferences.remove(PreferenceKeys.USER_TOKEN)
            }
        }
    }

    suspend fun setSelectedLanguage(language: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferenceKeys.SELECTED_LANGUAGE] = language
        }
    }

    suspend fun clearAllPreferences() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
