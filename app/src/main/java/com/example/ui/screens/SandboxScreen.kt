package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ExcelCurriculum
import com.example.model.CellCoord
import com.example.model.ExcelValue
import com.example.model.PivotConfig
import com.example.ui.components.ExcelGridView
import com.example.ui.components.PivotFieldSelector
import com.example.ui.components.PivotResultPreview
import com.example.ui.theme.DuoBlue
import com.example.ui.theme.DuoPurple
import com.example.ui.theme.ExcelGreen
import com.example.ui.theme.ExcelGreenDark
import com.example.ui.theme.ExcelGreenLight
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateText

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SandboxScreen(
    grid: List<List<ExcelValue>>,
    selectedCell: CellCoord,
    pivotConfig: PivotConfig,
    onSelectCell: (Int, Int) -> Unit,
    onUpdateCell: (String) -> Unit,
    onApplyPreset: (String) -> Unit,
    onResetGrid: () -> Unit,
    onUpdatePivot: (rows: String?, columns: String?, values: String?) -> Unit
) {
    val colNames = listOf("A", "B", "C", "D")
    val rawSelected = grid.getOrNull(selectedCell.row)?.getOrNull(selectedCell.col) ?: ExcelValue.Empty
    var formulaDraft by remember(selectedCell, rawSelected) {
        mutableStateOf(rawSelected.rawComparableString())
    }

    LaunchedEffect(selectedCell, rawSelected) {
        formulaDraft = rawSelected.rawComparableString()
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Card 1: Lab Rumus Excel Live
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                border = BorderStroke(1.5.dp, SlateBorder),
                shadowElevation = 1.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "🧪 Lab Rumus Excel Live",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 16.sp,
                                color = SlateText
                            )
                            Text(
                                text = "Ketuk sel mana saja & uji rumus Excel sungguhan!",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 12.sp,
                                color = SlateMuted
                            )
                        }
                        Surface(
                            onClick = onResetGrid,
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFF0F9FF),
                            border = BorderStroke(1.dp, Color(0xFFBAE6FD)),
                            modifier = Modifier.testTag("btn_reset_sandbox")
                        ) {
                            Text(
                                text = "Reset",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF0284C7),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Formula Bar
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color(0xFFF8FAFC),
                        border = BorderStroke(1.5.dp, SlateBorder)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                color = ExcelGreenLight,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "${colNames.getOrElse(selectedCell.col) { "A" }}${selectedCell.row + 1}",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 12.sp,
                                    color = ExcelGreen,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Text(
                                text = "fx",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = SlateMuted
                            )
                            BasicTextField(
                                value = formulaDraft,
                                onValueChange = { formulaDraft = it },
                                singleLine = true,
                                textStyle = TextStyle(
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = SlateText
                                ),
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                keyboardActions = KeyboardActions(onDone = { onUpdateCell(formulaDraft) }),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("sandbox_formula_input")
                            )
                            Surface(
                                onClick = { onUpdateCell(formulaDraft) },
                                shape = RoundedCornerShape(10.dp),
                                color = ExcelGreen,
                                modifier = Modifier.testTag("btn_sandbox_apply")
                            ) {
                                Text(
                                    text = "OK",
                                    color = Color.White,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Spreadsheet Grid
                    ExcelGridView(
                        grid = grid,
                        evaluateFormulas = true,
                        selectedCoord = selectedCell.row to selectedCell.col,
                        onCellClick = { r, c, _ -> onSelectCell(r, c) }
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Quick Formula Presets
                    val presets = listOf(
                        "=SUM(D2:D4)",
                        "=AVERAGE(D2:D4)",
                        "=MAX(B2:B4)",
                        "=IF(D2>100000,\"Laris\",\"Normal\")"
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        presets.forEach { preset ->
                            Surface(
                                onClick = { onApplyPreset(preset) },
                                shape = RoundedCornerShape(10.dp),
                                color = ExcelGreenLight,
                                border = BorderStroke(1.dp, Color(0xFFA7F3D0))
                            ) {
                                Text(
                                    text = if (preset.startsWith("=IF")) "=IF(...)" else preset,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = ExcelGreenDark,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Card 2: Simulator Pivot Table Bebas
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                border = BorderStroke(1.5.dp, Color(0xFFE9D5FF)),
                shadowElevation = 1.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🔮 Simulator Pivot Table Bebas",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        color = Color(0xFF581C87)
                    )
                    Text(
                        text = "Ubah konfigurasi Rows, Columns & Values untuk melihat hasil Pivot seketika.",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp,
                        color = SlateMuted
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PivotFieldSelector(
                            label = "ROWS (BARIS)",
                            accentColor = DuoPurple,
                            bgColor = Color(0xFFFAF5FF),
                            selectedValue = pivotConfig.rows,
                            options = listOf("Wilayah", "Kategori"),
                            emptyLabel = "- Kosong -",
                            onSelect = { onUpdatePivot(it, null, null) },
                            modifier = Modifier.weight(1f)
                        )
                        PivotFieldSelector(
                            label = "COLUMNS (KOLOM)",
                            accentColor = DuoBlue,
                            bgColor = Color(0xFFF0F9FF),
                            selectedValue = pivotConfig.columns,
                            options = listOf("Wilayah", "Kategori"),
                            emptyLabel = "- Kosong -",
                            onSelect = { onUpdatePivot(null, it, null) },
                            modifier = Modifier.weight(1f)
                        )
                        PivotFieldSelector(
                            label = "VALUES (Σ)",
                            accentColor = ExcelGreen,
                            bgColor = ExcelGreenLight,
                            selectedValue = if (pivotConfig.values.isNotBlank()) "Sum ${pivotConfig.values}" else "",
                            options = listOf("Omzet"),
                            emptyLabel = "- Pilih -",
                            onSelect = { onUpdatePivot(null, null, it) },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFFF8FAFC),
                        border = BorderStroke(1.dp, SlateBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Hasil Pivot Table Live:",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = SlateMuted,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            PivotResultPreview(
                                dataset = ExcelCurriculum.sandboxPivotDataset,
                                rowField = pivotConfig.rows,
                                colField = pivotConfig.columns,
                                valField = pivotConfig.values
                            )
                        }
                    }
                }
            }
        }
    }
}
