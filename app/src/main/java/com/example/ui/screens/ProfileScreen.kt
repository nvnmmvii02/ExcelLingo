package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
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
import com.example.data.PersistedProgress
import com.example.ui.theme.DuoGreen
import com.example.ui.theme.DuoOrange
import com.example.ui.theme.DuoRed
import com.example.ui.theme.ExcelGreen
import com.example.ui.theme.ExcelGreenBorder
import com.example.ui.theme.ExcelGreenDark
import com.example.ui.theme.ExcelGreenLight
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateText

@Composable
fun ProfileScreen(
    progress: PersistedProgress,
    onRequestReset: () -> Unit
) {
    val totalLevels = ExcelCurriculum.allLevelsFlat.size
    val completedCount = progress.completedLevels.size
    val rankTitle = when {
        progress.xp >= 500 -> "Grandmaster Pivot & Data"
        progress.xp >= 250 -> "Analis Data Senior"
        progress.xp >= 100 -> "Spesialis Rumus Kantor"
        else -> "Pemula Spreadsheet"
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Profile Card
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                border = BorderStroke(1.5.dp, SlateBorder),
                shadowElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(84.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    listOf(ExcelGreen, DuoGreen)
                                )
                            )
                            .border(4.dp, ExcelGreenLight, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "🧑‍💻", fontSize = 38.sp)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Pejuang Excel Indonesia",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                        color = SlateText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(99.dp),
                        color = Color(0xFFFEF3C7)
                    ) {
                        Text(
                            text = "🏅 $rankTitle",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF92400E),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ProfileStatTile(
                            value = "⚡ ${progress.xp}",
                            label = "TOTAL XP",
                            color = Color(0xFFD97706),
                            modifier = Modifier.weight(1f)
                        )
                        ProfileStatTile(
                            value = "✅ $completedCount/$totalLevels",
                            label = "LEVEL LULUS",
                            color = ExcelGreen,
                            modifier = Modifier.weight(1f)
                        )
                        ProfileStatTile(
                            value = "🔥 ${progress.streak}",
                            label = "HARI STREAK",
                            color = DuoOrange,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Native Android & Offline Info Card
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = ExcelGreenLight,
                border = BorderStroke(1.5.dp, ExcelGreenBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(text = "📱", fontSize = 22.sp)
                        Text(
                            text = "Aplikasi Android Native Offline",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp,
                            color = ExcelGreenDark
                        )
                    }
                    Text(
                        text = "Seluruh 12 unit materi, 49 level latihan interaktif, evaluator rumus Excel live, simulator Pivot Table, dan kamus rumus tersimpan langsung di perangkat dan dapat dipelajari kapan saja tanpa koneksi internet.",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ExcelGreenDark,
                        lineHeight = 18.sp
                    )
                }
            }

            // Reset Progress Button
            Surface(
                onClick = onRequestReset,
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.5.dp, Color(0xFFFECDD3)),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("btn_reset_progress")
            ) {
                Text(
                    text = "Reset Semua Progres Belajar",
                    color = DuoRed,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 14.dp)
                )
            }
        }
    }
}

@Composable
private fun ProfileStatTile(
    value: String,
    label: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFF8FAFC),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.sp,
                color = color
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 9.sp,
                color = SlateMuted
            )
        }
    }
}
