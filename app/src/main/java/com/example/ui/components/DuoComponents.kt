package com.example.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.engine.ExcelFormulaEngine
import com.example.engine.PivotTableEngine
import com.example.model.ExcelValue
import com.example.ui.theme.DuoBlue
import com.example.ui.theme.DuoOrange
import com.example.ui.theme.DuoPurple
import com.example.ui.theme.DuoRed
import com.example.ui.theme.ExcelGreen
import com.example.ui.theme.ExcelGreenBorder
import com.example.ui.theme.ExcelGreenDark
import com.example.ui.theme.ExcelGreenLight
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateText
import java.text.NumberFormat
import java.util.Locale

@Composable
fun DuoTactileButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color,
    lipColor: Color,
    contentColor: Color = Color.White,
    borderColor: Color? = null,
    cornerRadius: Dp = 16.dp,
    lipHeight: Dp = 4.dp,
    contentPadding: PaddingValues = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val currentLip by animateDpAsState(
        targetValue = if (isPressed && enabled) 1.dp else lipHeight,
        label = "duo_lip"
    )
    val topOffset by animateDpAsState(
        targetValue = if (isPressed && enabled) lipHeight - 1.dp else 0.dp,
        label = "duo_offset"
    )

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .padding(top = topOffset)
            .clip(RoundedCornerShape(cornerRadius))
            .background(lipColor)
            .padding(bottom = currentLip)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    interactionSource = interactionSource,
                    indication = androidx.compose.material3.ripple(),
                    enabled = enabled,
                    onClick = onClick
                ),
            shape = RoundedCornerShape(cornerRadius),
            color = containerColor,
            contentColor = contentColor,
            border = borderColor?.let { BorderStroke(1.5.dp, it) }
        ) {
            Row(
                modifier = Modifier.padding(contentPadding),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                content = content
            )
        }
    }
}

@Composable
fun TopHudBar(
    streak: Int,
    xp: Int,
    gems: Int,
    hearts: Int,
    soundEnabled: Boolean,
    onCourseClick: () -> Unit,
    onStreakClick: () -> Unit,
    onXpClick: () -> Unit,
    onShopClick: () -> Unit,
    onToggleSound: () -> Unit
) {
    Surface(
        color = Color.White,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Course Badge
                Surface(
                    onClick = onCourseClick,
                    shape = RoundedCornerShape(12.dp),
                    color = ExcelGreenLight,
                    border = BorderStroke(1.5.dp, ExcelGreenBorder),
                    modifier = Modifier.testTag("hud_course_badge")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(22.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(ExcelGreen),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "X",
                                color = Color.White,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 12.sp
                            )
                        }
                        Text(
                            text = "Excel ID",
                            color = ExcelGreenDark,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 12.sp
                        )
                    }
                }

                HudStatPill(
                    emoji = "🔥",
                    value = streak.toString(),
                    textColor = DuoOrange,
                    testTag = "hud_streak",
                    onClick = onStreakClick
                )
                HudStatPill(
                    emoji = "⚡",
                    value = xp.toString(),
                    textColor = Color(0xFFD97706),
                    testTag = "hud_xp",
                    onClick = onXpClick
                )
                HudStatPill(
                    emoji = "💎",
                    value = gems.toString(),
                    textColor = DuoBlue,
                    testTag = "hud_gems",
                    onClick = onShopClick
                )
                HudStatPill(
                    emoji = "❤️",
                    value = hearts.toString(),
                    textColor = DuoRed,
                    testTag = "hud_hearts",
                    onClick = onShopClick
                )

                IconButton(
                    onClick = onToggleSound,
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFF1F5F9))
                        .testTag("btn_toggle_sound")
                ) {
                    Icon(
                        imageVector = if (soundEnabled) Icons.AutoMirrored.Rounded.VolumeUp else Icons.AutoMirrored.Rounded.VolumeOff,
                        contentDescription = if (soundEnabled) "Matikan suara" else "Aktifkan suara",
                        tint = SlateText,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.5.dp)
                    .background(SlateBorder)
            )
        }
    }
}

@Composable
private fun HudStatPill(
    emoji: String,
    value: String,
    textColor: Color,
    testTag: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        color = Color.Transparent,
        modifier = Modifier.testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(text = emoji, fontSize = 15.sp)
            Text(
                text = value,
                color = textColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 13.sp
            )
        }
    }
}

@Composable
fun ExcelGridView(
    grid: List<List<ExcelValue>>,
    evaluateFormulas: Boolean = false,
    targetCellRef: String? = null,
    selectedCellRef: String? = null,
    selectedCoord: Pair<Int, Int>? = null,
    onCellClick: ((row: Int, col: Int, ref: String) -> Unit)? = null
) {
    val maxCols = grid.maxOfOrNull { it.size } ?: 0
    val colLetters = listOf("A", "B", "C", "D", "E", "F")
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .border(1.5.dp, Color(0xFFCBD5E1), RoundedCornerShape(16.dp))
            .background(Color.White)
            .horizontalScroll(scrollState)
    ) {
        // Header row (A, B, C...)
        Row(modifier = Modifier.background(Color(0xFFF1F5F9))) {
            GridHeaderCell(text = "", width = 34.dp)
            for (c in 0 until maxCols) {
                GridHeaderCell(text = colLetters.getOrElse(c) { "?" }, width = 94.dp)
            }
        }

        // Data rows
        grid.forEachIndexed { rIdx, row ->
            Row {
                GridHeaderCell(text = (rIdx + 1).toString(), width = 34.dp)
                for (cIdx in 0 until maxCols) {
                    val rawVal = row.getOrElse(cIdx) { ExcelValue.Empty }
                    val displayVal = if (evaluateFormulas && rawVal is ExcelValue.Text && rawVal.value.startsWith("=")) {
                        ExcelFormulaEngine.evaluate(rawVal.value, grid)
                    } else {
                        rawVal
                    }
                    val ref = "${colLetters.getOrElse(cIdx) { "A" }}${rIdx + 1}"
                    val isTarget = targetCellRef != null && targetCellRef.equals(ref, ignoreCase = true)
                    val isSelected = (selectedCellRef != null && selectedCellRef.equals(ref, ignoreCase = true)) ||
                        (selectedCoord != null && selectedCoord.first == rIdx && selectedCoord.second == cIdx)

                    val bgColor = when {
                        isSelected -> ExcelGreenLight
                        isTarget -> Color(0xFFF0F9FF)
                        else -> Color.White
                    }
                    val isNumber = displayVal is ExcelValue.Num

                    Box(
                        modifier = Modifier
                            .width(94.dp)
                            .height(38.dp)
                            .background(bgColor)
                            .border(0.5.dp, Color(0xFFD1D5DB))
                            .then(
                                if (isSelected) {
                                    Modifier.border(2.dp, ExcelGreen)
                                } else if (isTarget) {
                                    Modifier.drawBehind {
                                        drawRoundRect(
                                            color = DuoBlue,
                                            topLeft = Offset(2f, 2f),
                                            size = Size(size.width - 4f, size.height - 4f),
                                            cornerRadius = CornerRadius(4f, 4f),
                                            style = Stroke(
                                                width = 4f,
                                                pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f), 0f)
                                            )
                                        )
                                    }
                                } else Modifier
                            )
                            .then(
                                if (onCellClick != null) {
                                    Modifier.clickable { onCellClick(rIdx, cIdx, ref) }
                                } else Modifier
                            )
                            .padding(horizontal = 8.dp),
                        contentAlignment = if (isNumber) Alignment.CenterEnd else Alignment.CenterStart
                    ) {
                        Text(
                            text = displayVal.displayString(),
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = if (isSelected || isTarget) FontWeight.Bold else FontWeight.Normal,
                            color = when {
                                isSelected -> ExcelGreenDark
                                isTarget -> Color(0xFF0369A1)
                                displayVal is ExcelValue.Error -> DuoRed
                                else -> SlateText
                            },
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GridHeaderCell(text: String, width: Dp) {
    Box(
        modifier = Modifier
            .width(width)
            .height(28.dp)
            .border(0.5.dp, Color(0xFFD1D5DB)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 11.sp,
            fontWeight = FontWeight.ExtraBold,
            color = SlateMuted
        )
    }
}

@Composable
fun PivotFieldSelector(
    label: String,
    accentColor: Color,
    bgColor: Color,
    selectedValue: String,
    options: List<String>,
    emptyLabel: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = modifier) {
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = FontWeight.ExtraBold,
            color = accentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Box {
            Surface(
                onClick = { expanded = true },
                shape = RoundedCornerShape(12.dp),
                color = bgColor,
                border = BorderStroke(1.dp, accentColor.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = selectedValue.ifBlank { emptyLabel },
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (selectedValue.isBlank()) SlateMuted else SlateText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = Icons.Rounded.ArrowDropDown,
                        contentDescription = label,
                        tint = accentColor,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                DropdownMenuItem(
                    text = { Text(emptyLabel, fontSize = 12.sp, fontWeight = FontWeight.SemiBold) },
                    onClick = {
                        expanded = false
                        onSelect("")
                    }
                )
                options.forEach { opt ->
                    DropdownMenuItem(
                        text = { Text(opt, fontSize = 12.sp, fontWeight = FontWeight.Bold) },
                        onClick = {
                            expanded = false
                            onSelect(opt)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun PivotResultPreview(
    dataset: List<Map<String, ExcelValue>>,
    rowField: String,
    colField: String,
    valField: String
) {
    val result = remember(dataset, rowField, colField, valField) {
        PivotTableEngine.buildPivot(dataset, rowField, colField, valField)
    }

    if (result == null) {
        Text(
            text = "Pilih minimal field untuk Rows dan Values untuk melihat ringkasan Pivot Table...",
            fontSize = 12.sp,
            color = SlateMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 8.dp)
        )
        return
    }

    val nf = remember { NumberFormat.getIntegerInstance(Locale.forLanguageTag("id-ID")) }
    val scroll = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(12.dp))
            .horizontalScroll(scroll)
    ) {
        if (result.columnKeys.isEmpty()) {
            // 1D Pivot Table
            Row(modifier = Modifier.background(Color(0xFFE2E8F0))) {
                PivotCell(text = result.rowField, width = 120.dp, bold = true, alignEnd = false)
                PivotCell(text = "Sum of ${result.valField}", width = 130.dp, bold = true, alignEnd = true)
            }
            result.rows.forEach { r ->
                Row(modifier = Modifier.background(Color.White)) {
                    PivotCell(text = r.rowLabel, width = 120.dp, bold = true, alignEnd = false)
                    PivotCell(text = nf.format(r.rowTotal.toLong()), width = 130.dp, bold = true, alignEnd = true, mono = true)
                }
            }
            Row(modifier = Modifier.background(ExcelGreenLight)) {
                PivotCell(text = "Grand Total", width = 120.dp, bold = true, alignEnd = false, color = ExcelGreenDark)
                PivotCell(text = nf.format(result.grandTotal.toLong()), width = 130.dp, bold = true, alignEnd = true, mono = true, color = ExcelGreenDark)
            }
        } else {
            // 2D Cross-Tab Pivot Table
            Row(modifier = Modifier.background(Color(0xFFE2E8F0))) {
                PivotCell(text = "${result.rowField} \\ ${result.colField}", width = 110.dp, bold = true, alignEnd = false)
                result.columnKeys.forEach { ck ->
                    PivotCell(text = ck, width = 88.dp, bold = true, alignEnd = true)
                }
                PivotCell(text = "Total", width = 94.dp, bold = true, alignEnd = true)
            }
            result.rows.forEach { r ->
                Row(modifier = Modifier.background(Color.White)) {
                    PivotCell(text = r.rowLabel, width = 110.dp, bold = true, alignEnd = false)
                    r.cellValues.forEach { v ->
                        PivotCell(text = nf.format(v.toLong()), width = 88.dp, bold = false, alignEnd = true, mono = true)
                    }
                    PivotCell(text = nf.format(r.rowTotal.toLong()), width = 94.dp, bold = true, alignEnd = true, mono = true, bgColor = Color(0xFFF8FAFC))
                }
            }
            Row(modifier = Modifier.background(ExcelGreenLight)) {
                val spanWidth = 110.dp + (88.dp * result.columnKeys.size)
                PivotCell(text = "Grand Total", width = spanWidth, bold = true, alignEnd = false, color = ExcelGreenDark)
                PivotCell(text = nf.format(result.grandTotal.toLong()), width = 94.dp, bold = true, alignEnd = true, mono = true, color = ExcelGreenDark)
            }
        }
    }
}

@Composable
private fun PivotCell(
    text: String,
    width: Dp,
    bold: Boolean,
    alignEnd: Boolean,
    mono: Boolean = false,
    color: Color = SlateText,
    bgColor: Color = Color.Transparent
) {
    Box(
        modifier = Modifier
            .width(width)
            .background(bgColor)
            .border(0.5.dp, Color(0xFFD1D5DB))
            .padding(horizontal = 8.dp, vertical = 7.dp),
        contentAlignment = if (alignEnd) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Text(
            text = text,
            fontFamily = if (mono) JetBrainsMonoFontFamily else MaterialTheme.typography.bodyMedium.fontFamily,
            fontWeight = if (bold) FontWeight.ExtraBold else FontWeight.SemiBold,
            fontSize = 11.sp,
            color = color,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
