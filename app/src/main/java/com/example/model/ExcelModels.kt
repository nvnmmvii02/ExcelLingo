package com.example.model

import androidx.compose.ui.graphics.Color
import java.text.NumberFormat
import java.util.Locale

sealed interface ExcelValue {
    data class Num(val value: Double) : ExcelValue
    data class Text(val value: String) : ExcelValue
    data class Bool(val value: Boolean) : ExcelValue
    data class Error(val code: String) : ExcelValue
    data object Empty : ExcelValue

    fun displayString(locale: Locale = Locale.forLanguageTag("id-ID")): String = when (this) {
        is Num -> {
            if (value % 1.0 == 0.0) {
                NumberFormat.getIntegerInstance(locale).format(value.toLong())
            } else {
                val nf = NumberFormat.getNumberInstance(locale).apply { maximumFractionDigits = 4 }
                nf.format(value)
            }
        }
        is Text -> value
        is Bool -> if (value) "TRUE" else "FALSE"
        is Error -> code
        Empty -> ""
    }

    fun rawComparableString(): String = when (this) {
        is Num -> if (value % 1.0 == 0.0) value.toLong().toString() else value.toString()
        is Text -> value
        is Bool -> if (value) "TRUE" else "FALSE"
        is Error -> code
        Empty -> ""
    }

    fun asDoubleOrNull(): Double? = when (this) {
        is Num -> value
        is Bool -> if (value) 1.0 else 0.0
        is Text -> value.toDoubleOrNull()
        else -> null
    }
}

data class LessonCard(
    val badge: String,
    val heading: String,
    val points: List<String>,
    val exampleCode: String? = null
)

sealed interface Question {
    val prompt: String
    val tip: String
    val explanation: String

    data class MultipleChoice(
        override val prompt: String,
        override val tip: String,
        override val explanation: String,
        val options: List<McqOption>,
        val formulaTemplate: String? = null
    ) : Question

    data class CellSelect(
        override val prompt: String,
        override val tip: String,
        override val explanation: String,
        val grid: List<List<ExcelValue>>,
        val targetCell: String
    ) : Question

    data class FormulaBuilder(
        override val prompt: String,
        override val tip: String,
        override val explanation: String,
        val grid: List<List<ExcelValue>>,
        val targetCell: String,
        val expectedValue: ExcelValue,
        val mustContain: List<String>,
        val chips: List<String>
    ) : Question

    data class PivotBuilder(
        override val prompt: String,
        override val tip: String,
        override val explanation: String,
        val dataset: List<Map<String, ExcelValue>>,
        val availableFields: List<String>,
        val targetRows: String,
        val targetColumns: String,
        val targetValues: String
    ) : Question
}

data class McqOption(
    val text: String,
    val isCorrect: Boolean
)

data class LessonLevel(
    val id: String,
    val unitId: Int,
    val title: String,
    val icon: String,
    val xpReward: Int,
    val lessonCard: LessonCard?,
    val questions: List<Question>
)

data class CurriculumUnit(
    val unitId: Int,
    val title: String,
    val subtitle: String,
    val headerColor: Color,
    val borderColor: Color,
    val levels: List<LessonLevel>
)

data class FormulaDictionaryEntry(
    val name: String,
    val category: String,
    val syntax: String,
    val description: String,
    val example: String
)

enum class AppTab {
    LEARN, SANDBOX, CHEATSHEET, PROFILE
}

data class PivotConfig(
    val rows: String = "",
    val columns: String = "",
    val values: String = ""
)

data class CellCoord(val row: Int, val col: Int)
