package com.example.engine

import com.example.model.ExcelValue

data class PivotResultRow(
    val rowLabel: String,
    val cellValues: List<Double>,
    val rowTotal: Double
)

data class PivotResult(
    val rowField: String,
    val colField: String,
    val valField: String,
    val columnKeys: List<String>,
    val rows: List<PivotResultRow>,
    val grandTotal: Double
)

object PivotTableEngine {
    fun buildPivot(
        dataset: List<Map<String, ExcelValue>>,
        rowField: String,
        colField: String,
        valField: String
    ): PivotResult? {
        if (rowField.isBlank() || valField.isBlank()) return null

        val rowKeys = dataset.mapNotNull { it[rowField]?.rawComparableString() }.distinct()
        val colKeys = if (colField.isNotBlank()) {
            dataset.mapNotNull { it[colField]?.rawComparableString() }.distinct()
        } else {
            emptyList()
        }

        var grandTotal = 0.0
        val resultRows = rowKeys.map { rk ->
            if (colKeys.isEmpty()) {
                val sum = dataset
                    .filter { it[rowField]?.rawComparableString() == rk }
                    .sumOf { it[valField]?.asDoubleOrNull() ?: 0.0 }
                grandTotal += sum
                PivotResultRow(
                    rowLabel = rk,
                    cellValues = listOf(sum),
                    rowTotal = sum
                )
            } else {
                var rowSum = 0.0
                val cells = colKeys.map { ck ->
                    val sum = dataset
                        .filter {
                            it[rowField]?.rawComparableString() == rk &&
                                it[colField]?.rawComparableString() == ck
                        }
                        .sumOf { it[valField]?.asDoubleOrNull() ?: 0.0 }
                    rowSum += sum
                    sum
                }
                grandTotal += rowSum
                PivotResultRow(
                    rowLabel = rk,
                    cellValues = cells,
                    rowTotal = rowSum
                )
            }
        }

        return PivotResult(
            rowField = rowField,
            colField = colField,
            valField = valField,
            columnKeys = colKeys,
            rows = resultRows,
            grandTotal = grandTotal
        )
    }
}
