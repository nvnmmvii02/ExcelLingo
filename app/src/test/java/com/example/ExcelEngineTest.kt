package com.example

import com.example.data.ExcelCurriculum
import com.example.engine.ExcelFormulaEngine
import com.example.engine.PivotTableEngine
import com.example.model.ExcelValue
import com.example.model.ExcelValue.Bool
import com.example.model.ExcelValue.Num
import com.example.model.ExcelValue.Text
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class ExcelEngineTest {

    @Test
    fun `formula engine evaluates arithmetic and cell references`() {
        val grid = listOf(
            listOf(Text("Tarif"), Num(0.11)),
            listOf(Text("Laptop"), Num(10000000.0))
        )
        val result = ExcelFormulaEngine.evaluate("=B2*\$B\$1", grid)
        assertEquals(Num(1100000.0), result)
    }

    @Test
    fun `formula engine evaluates SUM AVERAGE MAX MIN COUNTIF SUMIF`() {
        val grid = listOf(
            listOf(Text("Kategori"), Text("Omzet")),
            listOf(Text("Elektronik"), Num(5000000.0)),
            listOf(Text("Fashion"), Num(300000.0)),
            listOf(Text("Elektronik"), Num(2500000.0))
        )
        assertEquals(Num(7800000.0), ExcelFormulaEngine.evaluate("=SUM(B2:B4)", grid))
        assertEquals(Num(2600000.0), ExcelFormulaEngine.evaluate("=AVERAGE(B2:B4)", grid))
        assertEquals(Num(5000000.0), ExcelFormulaEngine.evaluate("=MAX(B2:B4)", grid))
        assertEquals(Num(300000.0), ExcelFormulaEngine.evaluate("=MIN(B2:B4)", grid))
        assertEquals(Num(2.0), ExcelFormulaEngine.evaluate("=COUNTIF(A2:A4, \"Elektronik\")", grid))
        assertEquals(Num(7500000.0), ExcelFormulaEngine.evaluate("=SUMIF(A2:A4, \"Elektronik\", B2:B4)", grid))
    }

    @Test
    fun `formula engine evaluates VLOOKUP XLOOKUP INDEX MATCH and IFERROR`() {
        val grid = listOf(
            listOf(Text("Gaji"), Text("Nama"), Text(""), Text("Cari")),
            listOf(Num(8000000.0), Text("Rizky"), Text(""), Text("Nadia")),
            listOf(Num(9500000.0), Text("Nadia"), Text(""), Text("")),
            listOf(Num(7500000.0), Text("Bagas"), Text(""), Text(""))
        )
        assertEquals(Num(9500000.0), ExcelFormulaEngine.evaluate("=INDEX(A2:A4, MATCH(D2, B2:B4, 0))", grid))
        assertEquals(Num(9500000.0), ExcelFormulaEngine.evaluate("=XLOOKUP(D2, B2:B4, A2:A4)", grid))

        val vlookupGrid = listOf(
            listOf(Text("Kode"), Text("Produk")),
            listOf(Text("P02"), Text("?")),
            listOf(Text(""), Text("")),
            listOf(Text("Kode"), Text("Produk")),
            listOf(Text("P01"), Text("Keyboard")),
            listOf(Text("P02"), Text("Monitor"))
        )
        assertEquals(Text("Monitor"), ExcelFormulaEngine.evaluate("=VLOOKUP(A2, \$A\$5:\$B\$6, 2, FALSE)", vlookupGrid))
        assertEquals(Text("Tidak Ada"), ExcelFormulaEngine.evaluate("=IFERROR(VLOOKUP(\"P99\", A5:B6, 2, FALSE), \"Tidak Ada\")", vlookupGrid))
    }

    @Test
    fun `formula engine evaluates text concatenation and functions`() {
        val grid = listOf(
            listOf(Text("Raka"), Text("Pratama")),
            listOf(Text("sITI aMINAH"), Text("JKT-2026-01"))
        )
        assertEquals(Text("Raka Pratama"), ExcelFormulaEngine.evaluate("=A1&\" \"&B1", grid))
        assertEquals(Text("Siti Aminah"), ExcelFormulaEngine.evaluate("=PROPER(A2)", grid))
        assertEquals(Text("JKT"), ExcelFormulaEngine.evaluate("=LEFT(B2, 3)", grid))
        assertEquals(Text("01"), ExcelFormulaEngine.evaluate("=RIGHT(B2, 2)", grid))
    }

    @Test
    fun `formula engine evaluates IF AND IFS`() {
        val grid = listOf(
            listOf(Text("Fajar"), Num(82.0), Num(100.0))
        )
        assertEquals(Text("Lulus"), ExcelFormulaEngine.evaluate("=IF(B1>=75, \"Lulus\", \"Remedial\")", grid))
        assertEquals(Bool(true), ExcelFormulaEngine.evaluate("=AND(B1>80, C1=100)", grid))
        assertEquals(Text("B"), ExcelFormulaEngine.evaluate("=IFS(B1>=90, \"A\", B1>=80, \"B\")", grid))
    }

    @Test
    fun `pivot table engine builds 1D and 2D pivot summaries`() {
        val result1D = PivotTableEngine.buildPivot(
            dataset = ExcelCurriculum.sandboxPivotDataset,
            rowField = "Wilayah",
            colField = "",
            valField = "Omzet"
        )
        assertNotNull(result1D)
        assertEquals(2100000.0, result1D!!.grandTotal, 0.01)
        assertEquals(3, result1D.rows.size)

        val result2D = PivotTableEngine.buildPivot(
            dataset = ExcelCurriculum.sandboxPivotDataset,
            rowField = "Kategori",
            colField = "Wilayah",
            valField = "Omzet"
        )
        assertNotNull(result2D)
        assertEquals(3, result2D!!.columnKeys.size)
        assertEquals(2, result2D.rows.size)
        assertEquals(2100000.0, result2D.grandTotal, 0.01)
    }

    @Test
    fun `all curriculum formula questions evaluate cleanly`() {
        val sampleAnswers = mapOf(
            "2-1" to "=B2-B3",
            "2-2" to "=B2*C2",
            "2-3" to "=B3*\$B\$1",
            "2-4" to "=B2*(1-C2)",
            "3-1" to "=SUM(B2:B5)",
            "3-2" to "=AVERAGE(B2:B5)",
            "3-3_0" to "=MAX(B2:B5)",
            "3-3_1" to "=MIN(B2:B5)",
            "3-4_0" to "=COUNTA(B2:B6)",
            "3-4_1" to "=COUNTBLANK(B2:B6)",
            "3-5" to "=LARGE(B2:B5, 2)",
            "4-1" to "=ROUND(A2, 0)",
            "4-2" to "=ROUNDUP(A2, 0)",
            "4-3" to "=MOD(A2, B2)",
            "4-4" to "=SUMPRODUCT(B2:B4, C2:C4)",
            "5-2" to "=IF(B2>=75, \"Lulus\", \"Remedial\")",
            "5-3" to "=AND(B2>100, C2=100)",
            "5-4" to "=IFS(B2>=90, \"A\", B2>=80, \"B\")",
            "5-5" to "=IFERROR(A2/B2, 0)",
            "6-1" to "=COUNTIF(A2:A5, \"Elektronik\")",
            "6-2" to "=COUNTIFS(A2:A5, \"Jakarta\", B2:B5, \"Lunas\")",
            "6-3" to "=SUMIF(A2:A5, \"Elektronik\", B2:B5)",
            "6-4" to "=SUMIFS(C2:C5, A2:A5, \"Kopi\", B2:B5, \"Malang\")",
            "7-1_0" to "=LEFT(A2, 3)",
            "7-1_1" to "=RIGHT(A2, 2)",
            "7-2" to "=LEN(A2)",
            "7-3" to "=PROPER(A2)",
            "7-4" to "=TRIM(A2)",
            "7-5" to "=A2&\" \"&B2",
            "9-2" to "=VLOOKUP(A2, \$A\$5:\$B\$7, 2, FALSE)",
            "9-3" to "=IFERROR(VLOOKUP(A2,A5:B6,2,FALSE), \"Tidak Ada\")",
            "9-4" to "=HLOOKUP(A2, A4:C5, 2, FALSE)",
            "10-1" to "=MATCH(\"Malang\", A2:A5, 0)",
            "10-2" to "=INDEX(A2:A5, 3)",
            "10-3" to "=INDEX(A2:A4, MATCH(D2, B2:B4, 0))",
            "10-4" to "=XLOOKUP(D2, B2:B4, A2:A4)"
        )

        var checked = 0
        ExcelCurriculum.allLevelsFlat.forEach { lvl ->
            val formulaQs = lvl.questions.filterIsInstance<com.example.model.Question.FormulaBuilder>()
            formulaQs.forEachIndexed { idx, q ->
                val key = if (formulaQs.size > 1) "${lvl.id}_$idx" else lvl.id
                val formula = sampleAnswers[key]
                assertNotNull("Missing sample answer for $key", formula)
                val evaluated = ExcelFormulaEngine.evaluate(formula!!, q.grid)
                assertEquals(
                    "Mismatch for $key ($formula)",
                    q.expectedValue.rawComparableString().lowercase(),
                    evaluated.rawComparableString().lowercase()
                )
                checked++
            }
        }
        assertEquals(36, checked)
    }
}
