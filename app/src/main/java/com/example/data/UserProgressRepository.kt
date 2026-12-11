package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.ExcelValue
import com.example.model.PivotConfig
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "excellingo_prefs")

data class PersistedProgress(
    val xp: Int = 0,
    val gems: Int = 100,
    val hearts: Int = 5,
    val streak: Int = 1,
    val completedLevels: Set<String> = emptySet(),
    val soundEnabled: Boolean = true,
    val sandboxPivot: PivotConfig = PivotConfig(rows = "Wilayah", columns = "", values = "Omzet"),
    val sandboxGrid: List<List<ExcelValue>> = ExcelCurriculum.defaultSandboxGrid
)

class UserProgressRepository(private val context: Context) {

    private object Keys {
        val XP = intPreferencesKey("xp")
        val GEMS = intPreferencesKey("gems")
        val HEARTS = intPreferencesKey("hearts")
        val STREAK = intPreferencesKey("streak")
        val COMPLETED_LEVELS = stringSetPreferencesKey("completed_levels")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val PIVOT_ROWS = stringPreferencesKey("pivot_rows")
        val PIVOT_COLS = stringPreferencesKey("pivot_cols")
        val PIVOT_VALS = stringPreferencesKey("pivot_vals")
        val SANDBOX_GRID = stringPreferencesKey("sandbox_grid_encoded")
    }

    val progressFlow: Flow<PersistedProgress> = context.dataStore.data.map { prefs ->
        val encodedGrid = prefs[Keys.SANDBOX_GRID]
        val grid = if (encodedGrid != null) decodeGrid(encodedGrid) else ExcelCurriculum.defaultSandboxGrid
        PersistedProgress(
            xp = prefs[Keys.XP] ?: 0,
            gems = prefs[Keys.GEMS] ?: 100,
            hearts = prefs[Keys.HEARTS] ?: 5,
            streak = prefs[Keys.STREAK] ?: 1,
            completedLevels = prefs[Keys.COMPLETED_LEVELS] ?: emptySet(),
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            sandboxPivot = PivotConfig(
                rows = prefs[Keys.PIVOT_ROWS] ?: "Wilayah",
                columns = prefs[Keys.PIVOT_COLS] ?: "",
                values = prefs[Keys.PIVOT_VALS] ?: "Omzet"
            ),
            sandboxGrid = grid
        )
    }

    suspend fun saveProgress(progress: PersistedProgress) {
        context.dataStore.edit { prefs ->
            prefs[Keys.XP] = progress.xp
            prefs[Keys.GEMS] = progress.gems
            prefs[Keys.HEARTS] = progress.hearts
            prefs[Keys.STREAK] = progress.streak
            prefs[Keys.COMPLETED_LEVELS] = progress.completedLevels
            prefs[Keys.SOUND_ENABLED] = progress.soundEnabled
            prefs[Keys.PIVOT_ROWS] = progress.sandboxPivot.rows
            prefs[Keys.PIVOT_COLS] = progress.sandboxPivot.columns
            prefs[Keys.PIVOT_VALS] = progress.sandboxPivot.values
            prefs[Keys.SANDBOX_GRID] = encodeGrid(progress.sandboxGrid)
        }
    }

    suspend fun resetProgress() {
        context.dataStore.edit { prefs ->
            prefs[Keys.XP] = 0
            prefs[Keys.GEMS] = 100
            prefs[Keys.HEARTS] = 5
            prefs[Keys.STREAK] = 1
            prefs[Keys.COMPLETED_LEVELS] = emptySet()
        }
    }

    private fun encodeGrid(grid: List<List<ExcelValue>>): String {
        return grid.joinToString(ROW_SEP) { row ->
            row.joinToString(COL_SEP) { cell ->
                when (cell) {
                    is ExcelValue.Num -> "N:${cell.value}"
                    is ExcelValue.Text -> "T:${cell.value.replace(ROW_SEP, " ").replace(COL_SEP, " ")}"
                    is ExcelValue.Bool -> "B:${cell.value}"
                    is ExcelValue.Error -> "E:${cell.code}"
                    ExcelValue.Empty -> "Z:"
                }
            }
        }
    }

    private fun decodeGrid(encoded: String): List<List<ExcelValue>> {
        if (encoded.isBlank()) return ExcelCurriculum.defaultSandboxGrid
        val rows = encoded.split(ROW_SEP).map { rowStr ->
            rowStr.split(COL_SEP).map { token ->
                when {
                    token.startsWith("N:") -> ExcelValue.Num(token.drop(2).toDoubleOrNull() ?: 0.0)
                    token.startsWith("T:") -> ExcelValue.Text(token.drop(2))
                    token.startsWith("B:") -> ExcelValue.Bool(token.drop(2).toBoolean())
                    token.startsWith("E:") -> ExcelValue.Error(token.drop(2))
                    else -> ExcelValue.Empty
                }
            }
        }
        return if (rows.size == 5 && rows.all { it.size == 4 }) rows else ExcelCurriculum.defaultSandboxGrid
    }

    private companion object {
        const val ROW_SEP = "\u001E"
        const val COL_SEP = "\u001F"
    }
}
