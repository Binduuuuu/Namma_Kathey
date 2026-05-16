package com.nammakathey.app.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.nammakathey.app.model.AgeGroup
import com.nammakathey.app.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("namma_kathey_preferences")

data class LearnerPreferences(
    val language: AppLanguage = AppLanguage.English,
    val ageGroup: AgeGroup = AgeGroup.NineToEleven
)

class PreferencesRepository(private val context: Context) {
    private val languageKey = stringPreferencesKey("language")
    private val ageKey = stringPreferencesKey("age_group")

    val preferences: Flow<LearnerPreferences> = context.dataStore.data.map { prefs ->
        LearnerPreferences(
            language = runCatching { AppLanguage.valueOf(prefs[languageKey] ?: AppLanguage.English.name) }.getOrDefault(AppLanguage.English),
            ageGroup = runCatching { AgeGroup.valueOf(prefs[ageKey] ?: AgeGroup.NineToEleven.name) }.getOrDefault(AgeGroup.NineToEleven)
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { it[languageKey] = language.name }
    }

    suspend fun setAgeGroup(ageGroup: AgeGroup) {
        context.dataStore.edit { it[ageKey] = ageGroup.name }
    }
}
