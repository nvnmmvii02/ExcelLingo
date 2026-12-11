package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundEffects
import com.example.data.ExcelCurriculum
import com.example.data.PersistedProgress
import com.example.data.UserProgressRepository
import com.example.engine.ExcelFormulaEngine
import com.example.model.AppTab
import com.example.model.CellCoord
import com.example.model.ExcelValue
import com.example.model.LessonLevel
import com.example.model.PivotConfig
import com.example.model.Question
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ActiveLessonSession(
    val level: LessonLevel,
    val showingLessonCard: Boolean = true,
    val questionIndex: Int = 0,
    val userFormula: String = "",
    val selectedOptionIdx: Int? = null,
    val selectedCellRef: String? = null,
    val pivotConfig: PivotConfig = PivotConfig(),
    val isAnswered: Boolean = false,
    val isCorrect: Boolean = false,
    val isCompleted: Boolean = false,
    val gainedXp: Int = 0,
    val gainedGems: Int = 0
)

data class InfoDialogContent(
    val title: String,
    val body: String
)

data class ExcelLingoUiState(
    val progress: PersistedProgress = PersistedProgress(),
    val activeTab: AppTab = AppTab.LEARN,
    val sandboxSelectedCell: CellCoord = CellCoord(row = 4, col = 3),
    val cheatsheetQuery: String = "",
    val activeSession: ActiveLessonSession? = null,
    val showShopModal: Boolean = false,
    val showExitConfirmModal: Boolean = false,
    val showResetConfirmModal: Boolean = false,
    val showStudyCardModal: Boolean = false,
    val infoDialog: InfoDialogContent? = null,
    val toastMessage: String? = null
)

class ExcelLingoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = UserProgressRepository(application.applicationContext)
    private val soundEffects = SoundEffects()

    private val _uiState = MutableStateFlow(ExcelLingoUiState())
    val uiState: StateFlow<ExcelLingoUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.progressFlow.collect { saved ->
                soundEffects.enabled = saved.soundEnabled
                _uiState.update { it.copy(progress = saved) }
            }
        }
    }

    fun isLevelUnlocked(levelId: String): Boolean {
        val all = ExcelCurriculum.allLevelsFlat
        val idx = all.indexOfFirst { it.id == levelId }
        if (idx <= 0) return true
        val prevId = all[idx - 1].id
        return _uiState.value.progress.completedLevels.contains(prevId)
    }

    fun switchTab(tab: AppTab) {
        soundEffects.playTap()
        _uiState.update { it.copy(activeTab = tab) }
    }

    fun toggleSound() {
        val next = !_uiState.value.progress.soundEnabled
        soundEffects.enabled = next
        val updated = _uiState.value.progress.copy(soundEnabled = next)
        persistProgress(updated)
        showToast(if (next) "Efek suara diaktifkan" else "Efek suara dimatikan")
    }

    fun showToast(message: String) {
        _uiState.update { it.copy(toastMessage = message) }
    }

    fun clearToast() {
        _uiState.update { it.copy(toastMessage = null) }
    }

    fun showInfo(title: String, body: String) {
        soundEffects.playTap()
        _uiState.update { it.copy(infoDialog = InfoDialogContent(title, body)) }
    }

    fun dismissInfo() {
        _uiState.update { it.copy(infoDialog = null) }
    }

    fun openShopModal() {
        soundEffects.playTap()
        _uiState.update { it.copy(showShopModal = true) }
    }

    fun closeShopModal() {
        _uiState.update { it.copy(showShopModal = false) }
    }

    fun refillHeartsWithGems() {
        val p = _uiState.value.progress
        if (p.hearts >= 5) {
            showToast("Nyawamu sudah penuh (5/5)!")
            closeShopModal()
            return
        }
        if (p.gems < 30) {
            showToast("Permata belum cukup! Gunakan Latihan Gratis.")
            return
        }
        soundEffects.playCorrect()
        persistProgress(p.copy(gems = p.gems - 30, hearts = 5))
        closeShopModal()
        showToast("Nyawa pulih penuh 5/5! ❤️")
    }

    fun freePracticeRefill() {
        val p = _uiState.value.progress
        soundEffects.playCorrect()
        persistProgress(p.copy(hearts = (p.hearts + 2).coerceAtMost(5)))
        closeShopModal()
        showToast("Kamu mendapat +2 Nyawa Gratis! ❤️")
    }

    // ---------------- LESSON SESSION ----------------

    fun startLevel(levelId: String) {
        if (!isLevelUnlocked(levelId)) {
            soundEffects.playWrong()
            showToast("Selesaikan level sebelumnya terlebih dahulu! 🔒")
            return
        }
        if (_uiState.value.progress.hearts <= 0) {
            openShopModal()
            return
        }
        val level = ExcelCurriculum.allLevelsFlat.find { it.id == levelId } ?: return
        soundEffects.playTap()
        _uiState.update {
            it.copy(
                activeSession = ActiveLessonSession(
                    level = level,
                    showingLessonCard = level.lessonCard != null
                )
            )
        }
    }

    fun openStudyCardModal() {
        soundEffects.playTap()
        _uiState.update { it.copy(showStudyCardModal = true) }
    }

    fun closeStudyCardModal() {
        _uiState.update { it.copy(showStudyCardModal = false) }
    }

    fun requestExitLesson() {
        _uiState.update { it.copy(showExitConfirmModal = true) }
    }

    fun dismissExitConfirm() {
        _uiState.update { it.copy(showExitConfirmModal = false) }
    }

    fun exitLessonConfirmed() {
        _uiState.update {
            it.copy(showExitConfirmModal = false, showStudyCardModal = false, activeSession = null)
        }
    }

    fun selectMcqOption(idx: Int) {
        val session = _uiState.value.activeSession ?: return
        if (session.isAnswered) return
        soundEffects.playTap()
        _uiState.update { it.copy(activeSession = session.copy(selectedOptionIdx = idx)) }
    }

    fun selectGridCell(cellRef: String) {
        val session = _uiState.value.activeSession ?: return
        if (session.isAnswered) return
        soundEffects.playTap()
        _uiState.update { it.copy(activeSession = session.copy(selectedCellRef = cellRef)) }
    }

    fun appendFormulaChip(chip: String) {
        val session = _uiState.value.activeSession ?: return
        if (session.isAnswered) return
        soundEffects.playTap()
        _uiState.update { it.copy(activeSession = session.copy(userFormula = session.userFormula + chip)) }
    }

    fun updateFormulaInput(value: String) {
        val session = _uiState.value.activeSession ?: return
        if (session.isAnswered) return
        _uiState.update { it.copy(activeSession = session.copy(userFormula = value)) }
    }

    fun backspaceFormula() {
        val session = _uiState.value.activeSession ?: return
        if (session.isAnswered || session.userFormula.isEmpty()) return
        soundEffects.playTap()
        _uiState.update {
            it.copy(activeSession = session.copy(userFormula = session.userFormula.dropLast(1)))
        }
    }

    fun updateLessonPivot(rows: String? = null, columns: String? = null, values: String? = null) {
        val session = _uiState.value.activeSession ?: return
        if (session.isAnswered) return
        soundEffects.playTap()
        val updatedPivot = session.pivotConfig.copy(
            rows = rows ?: session.pivotConfig.rows,
            columns = columns ?: session.pivotConfig.columns,
            values = values ?: session.pivotConfig.values
        )
        _uiState.update { it.copy(activeSession = session.copy(pivotConfig = updatedPivot)) }
    }

    fun useHint() {
        val session = _uiState.value.activeSession ?: return
        val q = session.level.questions.getOrNull(session.questionIndex) ?: return
        showInfo("💡 Petunjuk Pintar", q.tip)
    }

    fun handlePrimaryLessonAction() {
        val session = _uiState.value.activeSession ?: return

        if (session.showingLessonCard) {
            soundEffects.playTap()
            _uiState.update { it.copy(activeSession = session.copy(showingLessonCard = false)) }
            return
        }

        if (session.isCompleted) {
            soundEffects.playTap()
            _uiState.update { it.copy(activeSession = null, activeTab = AppTab.LEARN) }
            return
        }

        if (session.isAnswered) {
            if (!session.isCorrect && _uiState.value.progress.hearts == 0) {
                _uiState.update { it.copy(activeSession = null, showShopModal = true) }
                return
            }

            val nextIndex = session.questionIndex + 1
            if (nextIndex >= session.level.questions.size) {
                completeActiveLevel(session)
            } else {
                _uiState.update {
                    it.copy(
                        activeSession = session.copy(
                            questionIndex = nextIndex,
                            userFormula = "",
                            selectedOptionIdx = null,
                            selectedCellRef = null,
                            pivotConfig = PivotConfig(),
                            isAnswered = false,
                            isCorrect = false
                        )
                    )
                }
            }
            return
        }

        val q = session.level.questions.getOrNull(session.questionIndex) ?: return
        val isCorrect = when (q) {
            is Question.MultipleChoice -> {
                val idx = session.selectedOptionIdx
                if (idx == null) {
                    showToast("Pilih salah satu jawaban dulu ya!")
                    return
                }
                q.options.getOrNull(idx)?.isCorrect == true
            }
            is Question.CellSelect -> {
                val cell = session.selectedCellRef
                if (cell == null) {
                    showToast("Ketuk salah satu sel pada tabel dulu!")
                    return
                }
                cell.equals(q.targetCell, ignoreCase = true)
            }
            is Question.FormulaBuilder -> {
                val raw = session.userFormula.trim()
                if (raw.isEmpty()) {
                    showToast("Susun rumus Excel terlebih dahulu!")
                    return
                }
                val evaluated = ExcelFormulaEngine.evaluate(raw, q.grid)
                val upperFormula = raw.replace(Regex("""\s+"""), "").uppercase()
                val hasTokens = q.mustContain.all { tok ->
                    upperFormula.contains(tok.replace(Regex("""\s+"""), "").uppercase())
                }
                val valueMatches = evaluated.rawComparableString()
                    .equals(q.expectedValue.rawComparableString(), ignoreCase = true)
                hasTokens && valueMatches
            }
            is Question.PivotBuilder -> {
                session.pivotConfig.rows == q.targetRows &&
                    session.pivotConfig.columns == q.targetColumns &&
                    session.pivotConfig.values == q.targetValues
            }
        }

        if (isCorrect) {
            soundEffects.playCorrect()
        } else {
            soundEffects.playWrong()
            val p = _uiState.value.progress
            persistProgress(p.copy(hearts = (p.hearts - 1).coerceAtLeast(0)))
        }

        _uiState.update {
            it.copy(
                activeSession = session.copy(
                    isAnswered = true,
                    isCorrect = isCorrect
                )
            )
        }
    }

    private fun completeActiveLevel(session: ActiveLessonSession) {
        soundEffects.playLevelComplete()
        val lvl = session.level
        val p = _uiState.value.progress
        val isFirstTime = !p.completedLevels.contains(lvl.id)
        val gainedXp = if (isFirstTime) lvl.xpReward else (lvl.xpReward / 2).coerceAtLeast(5)
        val gainedGems = if (isFirstTime) 15 else 5
        val updated = p.copy(
            xp = p.xp + gainedXp,
            gems = p.gems + gainedGems,
            completedLevels = p.completedLevels + lvl.id
        )
        persistProgress(updated)
        _uiState.update {
            it.copy(
                activeSession = session.copy(
                    isCompleted = true,
                    gainedXp = gainedXp,
                    gainedGems = gainedGems
                )
            )
        }
    }

    // ---------------- SANDBOX TAB ----------------

    fun selectSandboxCell(row: Int, col: Int) {
        soundEffects.playTap()
        _uiState.update { it.copy(sandboxSelectedCell = CellCoord(row, col)) }
    }

    fun updateSandboxCell(rawInput: String) {
        val coord = _uiState.value.sandboxSelectedCell
        val currentGrid = _uiState.value.progress.sandboxGrid.map { it.toMutableList() }.toMutableList()
        val num = rawInput.trim().toDoubleOrNull()
        val cellVal = if (num != null && rawInput.isNotBlank()) {
            ExcelValue.Num(num)
        } else {
            ExcelValue.Text(rawInput)
        }
        if (coord.row in currentGrid.indices && coord.col in currentGrid[coord.row].indices) {
            currentGrid[coord.row][coord.col] = cellVal
        }
        persistProgress(_uiState.value.progress.copy(sandboxGrid = currentGrid))
        showToast("Sel diperbarui!")
    }

    fun applySandboxPreset(formula: String) {
        soundEffects.playTap()
        _uiState.update { it.copy(sandboxSelectedCell = CellCoord(row = 4, col = 3)) }
        updateSandboxCell(formula)
    }

    fun resetSandboxGrid() {
        soundEffects.playTap()
        _uiState.update { it.copy(sandboxSelectedCell = CellCoord(row = 4, col = 3)) }
        persistProgress(_uiState.value.progress.copy(sandboxGrid = ExcelCurriculum.defaultSandboxGrid))
        showToast("Tabel Lab direset ke awal")
    }

    fun updateSandboxPivot(rows: String? = null, columns: String? = null, values: String? = null) {
        soundEffects.playTap()
        val current = _uiState.value.progress.sandboxPivot
        val updated = current.copy(
            rows = rows ?: current.rows,
            columns = columns ?: current.columns,
            values = values ?: current.values
        )
        persistProgress(_uiState.value.progress.copy(sandboxPivot = updated))
    }

    // ---------------- CHEATSHEET & PROFILE ----------------

    fun updateCheatsheetQuery(query: String) {
        _uiState.update { it.copy(cheatsheetQuery = query) }
    }

    fun requestResetProgress() {
        soundEffects.playTap()
        _uiState.update { it.copy(showResetConfirmModal = true) }
    }

    fun dismissResetConfirm() {
        _uiState.update { it.copy(showResetConfirmModal = false) }
    }

    fun executeResetProgress() {
        viewModelScope.launch {
            repository.resetProgress()
            _uiState.update {
                it.copy(
                    showResetConfirmModal = false,
                    activeTab = AppTab.LEARN
                )
            }
            showToast("Progres berhasil direset!")
        }
    }

    private fun persistProgress(updated: PersistedProgress) {
        _uiState.update { it.copy(progress = updated) }
        viewModelScope.launch {
            repository.saveProgress(updated)
        }
    }
}
