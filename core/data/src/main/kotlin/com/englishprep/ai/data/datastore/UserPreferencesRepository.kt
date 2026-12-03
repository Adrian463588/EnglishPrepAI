package com.englishprep.ai.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.englishprep.ai.domain.models.ExamId
import com.englishprep.ai.scoring.IndonesianTargetPreset
import com.englishprep.ai.scoring.ItpLevel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.userSettingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "english_prep_settings",
)

enum class AppLanguage(val code: String, val label: String) {
    ID("id", "Bahasa Indonesia"),
    EN("en", "English"),
}

enum class ThemeMode(val label: String) {
    SYSTEM("System"),
    LIGHT("Light"),
    DARK("Dark"),
}

data class UserSettings(
    val selectedExam: ExamId = ExamId.ITP_L1,
    val language: AppLanguage = AppLanguage.ID,
    val audioSpeedPractice: Float = 1.0f,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val activeLlmModelId: String? = null,
    val activeSttModelId: String? = null,
    val reduceMotion: Boolean = false,
    val hapticsEnabled: Boolean = true,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 20,
    val reminderMinute: Int = 0,
    val fontScaleBoost: Boolean = false,
    val bookmarkedModuleIds: Set<String> = emptySet(),
    val lastReadModuleId: String? = null,
    val itpTargetPreset: String = IndonesianTargetPreset.LPDP_MAGISTER_DN.name,
    val itpTargetScore: Int = IndonesianTargetPreset.LPDP_MAGISTER_DN.defaultScore,
)

@Singleton
class UserPreferencesRepository @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private object Keys {
        val SELECTED_EXAM = stringPreferencesKey("selected_exam")
        val LANGUAGE = stringPreferencesKey("language")
        val AUDIO_SPEED = floatPreferencesKey("audio_speed_practice")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val ACTIVE_LLM = stringPreferencesKey("active_llm_model_id")
        val ACTIVE_STT = stringPreferencesKey("active_stt_model_id")
        val REDUCE_MOTION = booleanPreferencesKey("reduce_motion")
        val HAPTICS = booleanPreferencesKey("haptics_enabled")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val FONT_SCALE_BOOST = booleanPreferencesKey("font_scale_boost")
        val BOOKMARKED_MODULES = stringSetPreferencesKey("bookmarked_module_ids")
        val LAST_READ_MODULE = stringPreferencesKey("last_read_module_id")
        val ITP_TARGET_PRESET = stringPreferencesKey("itp_target_preset")
        val ITP_TARGET_SCORE = intPreferencesKey("itp_target_score")
    }

    val settingsFlow: Flow<UserSettings> = context.userSettingsDataStore.data.map { prefs ->
        UserSettings(
            selectedExam = prefs[Keys.SELECTED_EXAM]?.let { runCatching { ExamId.valueOf(it) }.getOrNull() }
                ?: ExamId.ITP_L1,
            language = prefs[Keys.LANGUAGE]?.let { code -> AppLanguage.entries.find { it.code == code } }
                ?: AppLanguage.ID,
            audioSpeedPractice = (prefs[Keys.AUDIO_SPEED] ?: 1.0f).coerceIn(0.75f, 1.5f),
            themeMode = prefs[Keys.THEME_MODE]?.let { runCatching { ThemeMode.valueOf(it) }.getOrNull() }
                ?: ThemeMode.SYSTEM,
            activeLlmModelId = prefs[Keys.ACTIVE_LLM],
            activeSttModelId = prefs[Keys.ACTIVE_STT],
            reduceMotion = prefs[Keys.REDUCE_MOTION] ?: false,
            hapticsEnabled = prefs[Keys.HAPTICS] ?: true,
            reminderEnabled = prefs[Keys.REMINDER_ENABLED] ?: false,
            reminderHour = prefs[Keys.REMINDER_HOUR] ?: 20,
            reminderMinute = prefs[Keys.REMINDER_MINUTE] ?: 0,
            fontScaleBoost = prefs[Keys.FONT_SCALE_BOOST] ?: false,
            bookmarkedModuleIds = prefs[Keys.BOOKMARKED_MODULES] ?: emptySet(),
            lastReadModuleId = prefs[Keys.LAST_READ_MODULE],
            itpTargetPreset = IndonesianTargetPreset.fromKeyOrDefault(prefs[Keys.ITP_TARGET_PRESET]).name,
            itpTargetScore = (prefs[Keys.ITP_TARGET_SCORE] ?: IndonesianTargetPreset.LPDP_MAGISTER_DN.defaultScore)
                .coerceIn(ItpLevel.LEVEL_1.totalRange),
        )
    }

    suspend fun setSelectedExam(examId: ExamId) {
        context.userSettingsDataStore.edit { it[Keys.SELECTED_EXAM] = examId.name }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.userSettingsDataStore.edit { it[Keys.LANGUAGE] = language.code }
    }

    suspend fun setAudioSpeedPractice(speed: Float) {
        context.userSettingsDataStore.edit { it[Keys.AUDIO_SPEED] = speed.coerceIn(0.75f, 1.5f) }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.userSettingsDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setActiveLlmModel(modelId: String?) {
        context.userSettingsDataStore.edit { prefs ->
            if (modelId == null) prefs.remove(Keys.ACTIVE_LLM) else prefs[Keys.ACTIVE_LLM] = modelId
        }
    }

    suspend fun setActiveSttModel(modelId: String?) {
        context.userSettingsDataStore.edit { prefs ->
            if (modelId == null) prefs.remove(Keys.ACTIVE_STT) else prefs[Keys.ACTIVE_STT] = modelId
        }
    }

    suspend fun setReduceMotion(enabled: Boolean) {
        context.userSettingsDataStore.edit { it[Keys.REDUCE_MOTION] = enabled }
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        context.userSettingsDataStore.edit { it[Keys.HAPTICS] = enabled }
    }

    suspend fun setReminder(enabled: Boolean, hour: Int = 20, minute: Int = 0) {
        context.userSettingsDataStore.edit {
            it[Keys.REMINDER_ENABLED] = enabled
            it[Keys.REMINDER_HOUR] = hour
            it[Keys.REMINDER_MINUTE] = minute
        }
    }

    suspend fun setFontScaleBoost(enabled: Boolean) {
        context.userSettingsDataStore.edit { it[Keys.FONT_SCALE_BOOST] = enabled }
    }

    suspend fun toggleModuleBookmark(moduleId: String) {
        context.userSettingsDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_MODULES] ?: emptySet()
            prefs[Keys.BOOKMARKED_MODULES] = if (moduleId in current) current - moduleId else current + moduleId
        }
    }

    suspend fun setLastReadModule(moduleId: String) {
        context.userSettingsDataStore.edit { prefs ->
            prefs[Keys.LAST_READ_MODULE] = moduleId
        }
    }

    suspend fun setItpTarget(preset: String, score: Int) {
        val validPreset = IndonesianTargetPreset.fromKeyOrDefault(preset)
        val clampedScore = score.coerceIn(ItpLevel.LEVEL_1.totalRange)
        context.userSettingsDataStore.edit { prefs ->
            prefs[Keys.ITP_TARGET_PRESET] = validPreset.name
            prefs[Keys.ITP_TARGET_SCORE] = clampedScore
        }
    }
}
