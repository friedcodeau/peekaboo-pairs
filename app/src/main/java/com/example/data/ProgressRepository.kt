package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.LevelsCatalog
import com.example.model.ProgressSnapshot
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.progressDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "peekaboo_pairs_progress"
)

/**
 * Local-only DataStore repository persisting sequential level progress (Levels 1-16 across
 * all four worlds), best star ratings per level, and sound preferences.
 */
class ProgressRepository(context: Context) {

    private val dataStore = context.applicationContext.progressDataStore

    val progressFlow: Flow<ProgressSnapshot> = dataStore.data.map { prefs ->
        val highestUnlocked = (prefs[KEY_HIGHEST_UNLOCKED_LEVEL] ?: 1)
            .coerceIn(1, LevelsCatalog.TOTAL_LEVELS)
        val starsMap = buildMap {
            for (level in 1..LevelsCatalog.TOTAL_LEVELS) {
                val saved = prefs[starsKey(level)] ?: 0
                if (saved > 0) {
                    put(level, saved.coerceIn(1, 3))
                }
            }
        }
        val soundEnabled = prefs[KEY_SOUND_ENABLED] ?: true
        ProgressSnapshot(
            highestUnlockedLevel = highestUnlocked,
            starsByLevel = starsMap,
            isSoundEnabled = soundEnabled,
        )
    }

    suspend fun recordLevelComplete(levelNumber: Int, starsEarned: Int) {
        val clampedStars = starsEarned.coerceIn(1, 3)
        dataStore.edit { prefs ->
            val currentBest = prefs[starsKey(levelNumber)] ?: 0
            if (clampedStars > currentBest) {
                prefs[starsKey(levelNumber)] = clampedStars
            }
            val currentUnlocked = prefs[KEY_HIGHEST_UNLOCKED_LEVEL] ?: 1
            val nextLevel = (levelNumber + 1).coerceAtMost(LevelsCatalog.TOTAL_LEVELS)
            if (nextLevel > currentUnlocked) {
                prefs[KEY_HIGHEST_UNLOCKED_LEVEL] = nextLevel
            }
        }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        dataStore.edit { prefs ->
            prefs[KEY_SOUND_ENABLED] = enabled
        }
    }

    private fun starsKey(levelNumber: Int) =
        intPreferencesKey("stars_level_$levelNumber")

    companion object {
        private val KEY_HIGHEST_UNLOCKED_LEVEL = intPreferencesKey("highest_unlocked_level")
        private val KEY_SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
    }
}
