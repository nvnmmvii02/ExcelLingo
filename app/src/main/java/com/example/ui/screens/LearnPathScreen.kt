package com.example.ui.screens

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ExcelCurriculum
import com.example.model.LessonLevel
import com.example.ui.components.DuoTactileButton
import com.example.ui.theme.DuoGold
import com.example.ui.theme.DuoGoldDark
import com.example.ui.theme.DuoGreen
import com.example.ui.theme.DuoGreenDark
import com.example.ui.theme.ExcelGreen
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateText
import kotlinx.coroutines.launch

@Composable
fun LearnPathScreen(
    completedLevels: Set<String>,
    isLevelUnlocked: (String) -> Boolean,
    onStartLevel: (String) -> Unit
) {
    val units = ExcelCurriculum.units
    val totalLevels = ExcelCurriculum.allLevelsFlat.size
    val doneCount = completedLevels.size
    val pct = if (totalLevels > 0) (doneCount * 100) / totalLevels else 0
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val offsets = remember { listOf(0.dp, (-36).dp, (-54).dp, (-24).dp, 24.dp, 54.dp, 36.dp) }

    // Precompute zig-zag index per level id
    val levelIndexMap = remember {
        var idx = 0
        buildMap {
            units.forEach { u ->
                u.levels.forEach { l ->
                    put(l.id, idx++)
                }
            }
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "float_badge")
    val floatY by infiniteTransition.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200),
            repeatMode = RepeatMode.Reverse
        ),
        label = "float_y"
    )

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .testTag("learn_path_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Overall Progress Hero Banner
            item(key = "hero_banner") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            Brush.horizontalGradient(
                                listOf(ExcelGreen, Color(0xFF21A366))
                            )
                        )
                        .padding(18.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Surface(
                                    color = Color.White.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(99.dp)
                                ) {
                                    Text(
                                        text = "${units.size} Unit • $totalLevels Level",
                                        color = Color.White,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Nol Mutlak → Master Pivot",
                                    color = Color.White,
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = "$doneCount dari $totalLevels level dikuasai ($pct%)",
                                    color = Color(0xFFD1FAE5),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            Text(
                                text = "📊",
                                fontSize = 36.sp,
                                modifier = Modifier.offset(y = floatY.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        LinearProgressIndicator(
                            progress = { if (totalLevels > 0) doneCount.toFloat() / totalLevels else 0f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(99.dp)),
                            color = Color(0xFFFCD34D),
                            trackColor = Color.Black.copy(alpha = 0.22f)
                        )
                    }
                }
            }

            // Quick-jump Unit Pills
            item(key = "unit_quick_nav") {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(units, key = { it.unitId }) { unit ->
                        Surface(
                            onClick = {
                                scope.launch {
                                    // Offset 2 accounts for hero_banner and unit_quick_nav
                                    val targetItemIdx = 2 + units.indexOf(unit)
                                    listState.animateScrollToItem(targetItemIdx)
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                            modifier = Modifier.testTag("quick_nav_unit_${unit.unitId}")
                        ) {
                            Text(
                                text = "Unit ${unit.unitId}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = SlateText,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }

            // Unit Blocks
            items(units, key = { "unit_${it.unitId}" }) { unit ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Unit Header Card
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(unit.borderColor)
                            .padding(bottom = 4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .background(unit.headerColor)
                                .padding(16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = unit.title,
                                        color = Color.White,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 15.sp
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = unit.subtitle,
                                        color = Color.White.copy(alpha = 0.92f),
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 12.sp
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    color = Color.White.copy(alpha = 0.22f),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "Unit ${unit.unitId}/12",
                                        color = Color.White,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Level Nodes Zig-Zag
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        unit.levels.forEach { lvl ->
                            val stepIdx = levelIndexMap[lvl.id] ?: 0
                            val xOffset = offsets[stepIdx % offsets.size]
                            val completed = completedLevels.contains(lvl.id)
                            val unlocked = isLevelUnlocked(lvl.id)
                            val isCurrent = unlocked && !completed

                            LevelNodeItem(
                                level = lvl,
                                completed = completed,
                                unlocked = unlocked,
                                isCurrent = isCurrent,
                                floatOffset = if (isCurrent) floatY else 0f,
                                modifier = Modifier.offset(x = xOffset),
                                onClick = { onStartLevel(lvl.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LevelNodeItem(
    level: LessonLevel,
    completed: Boolean,
    unlocked: Boolean,
    isCurrent: Boolean,
    floatOffset: Float,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val containerColor = when {
        completed -> DuoGold
        isCurrent -> DuoGreen
        else -> Color(0xFFE2E8F0)
    }
    val lipColor = when {
        completed -> DuoGoldDark
        isCurrent -> DuoGreenDark
        else -> Color(0xFFCBD5E1)
    }
    val contentColor = when {
        completed -> Color(0xFF451A03)
        isCurrent -> Color.White
        else -> Color(0xFF94A3B8)
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isCurrent) {
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(2.dp, DuoGreen),
                shadowElevation = 2.dp,
                modifier = Modifier
                    .offset(y = floatOffset.dp)
                    .padding(bottom = 6.dp)
            ) {
                Text(
                    text = "MULAI DI SINI",
                    color = DuoGreenDark,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                )
            }
        }

        Box(
            modifier = Modifier
                .then(
                    if (isCurrent) {
                        Modifier
                            .border(4.dp, Color(0xFFD9F99D), CircleShape)
                            .padding(4.dp)
                    } else Modifier
                )
        ) {
            DuoTactileButton(
                onClick = onClick,
                containerColor = containerColor,
                lipColor = lipColor,
                contentColor = contentColor,
                cornerRadius = 999.dp,
                lipHeight = 6.dp,
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier
                    .size(78.dp)
                    .testTag("level_node_${level.id}")
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = if (unlocked) level.icon else "🔒",
                        fontSize = 23.sp
                    )
                    Text(
                        text = if (completed) "★★★" else level.id,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = contentColor
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = level.title,
            fontSize = 12.sp,
            fontWeight = FontWeight.ExtraBold,
            color = if (unlocked) SlateText else SlateMuted,
            textAlign = TextAlign.Center,
            lineHeight = 15.sp,
            modifier = Modifier.widthIn(max = 175.dp)
        )
        Text(
            text = "+${level.xpReward} XP",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = if (completed) Color(0xFFD97706) else SlateMuted
        )
    }
}
