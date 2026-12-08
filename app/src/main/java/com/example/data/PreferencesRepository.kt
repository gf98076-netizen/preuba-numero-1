package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.AppThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.maritimeDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "maritime_team_prefs",
)

class PreferencesRepository(private val context: Context) {
    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val LANGUAGE = stringPreferencesKey("language_code")
    }

    val themeMode: Flow<AppThemeMode> = context.maritimeDataStore.data.map { prefs ->
        AppThemeMode.fromKey(prefs[Keys.THEME_MODE])
    }

    val language: Flow<AppLanguage> = context.maritimeDataStore.data.map { prefs ->
        AppLanguage.fromCode(prefs[Keys.LANGUAGE])
    }

    suspend fun setThemeMode(mode: AppThemeMode) {
        context.maritimeDataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = mode.storageKey
        }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.maritimeDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }
}
