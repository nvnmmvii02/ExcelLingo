package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.model.LessonCard
import com.example.ui.InfoDialogContent
import com.example.ui.theme.CodeBg
import com.example.ui.theme.CodeText
import com.example.ui.theme.DuoBlue
import com.example.ui.theme.DuoBlueDark
import com.example.ui.theme.DuoGreen
import com.example.ui.theme.DuoGreenDark
import com.example.ui.theme.DuoRed
import com.example.ui.theme.DuoRedDark
import com.example.ui.theme.ExcelGreenBorder
import com.example.ui.theme.ExcelGreenDark
import com.example.ui.theme.ExcelGreenLight
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateText

@Composable
fun InfoModalDialog(
    content: InfoDialogContent,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = Color.White,
            border = BorderStroke(1.5.dp, SlateBorder)
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = content.title,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = SlateText,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = content.body,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = SlateMuted,
                    textAlign = TextAlign.Center,
                    lineHeight = 19.sp
                )
                Spacer(modifier = Modifier.height(18.dp))
                DuoTactileButton(
                    onClick = onDismiss,
                    containerColor = DuoGreen,
                    lipColor = DuoGreenDark,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "MENGERTI", fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
fun ShopHeartsDialog(
    hearts: Int,
    gems: Int,
    onRefillWithGems: () -> Unit,
    onFreePractice: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = Color.White,
            border = BorderStroke(1.5.dp, SlateBorder)
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "❤️", fontSize = 40.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Isi Ulang Nyawa",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = SlateText
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Nyawa saat ini: $hearts/5 • Permata: $gems 💎",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = SlateMuted
                )
                Spacer(modifier = Modifier.height(16.dp))

                DuoTactileButton(
                    onClick = onRefillWithGems,
                    containerColor = DuoRed,
                    lipColor = DuoRedDark,
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Pulihkan Penuh (5 ❤️)", fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                        Surface(
                            color = Color.White.copy(alpha = 0.22f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = "30 💎",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                DuoTactileButton(
                    onClick = onFreePractice,
                    containerColor = ExcelGreenLight,
                    lipColor = ExcelGreenBorder,
                    contentColor = ExcelGreenDark,
                    borderColor = ExcelGreenBorder,
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Latihan Gratis (+2 ❤️)", fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                        Text(text = "GRATIS", fontWeight = FontWeight.ExtraBold, fontSize = 11.sp)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                TextButton(onClick = onDismiss) {
                    Text(text = "Tutup", color = SlateMuted, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun StudyCardDialog(
    card: LessonCard,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = Color.White,
            border = BorderStroke(1.5.dp, SlateBorder)
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Surface(color = Color(0xFFE0F2FE), shape = RoundedCornerShape(99.dp)) {
                    Text(
                        text = "📖 Catatan Materi",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF075985),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = card.heading,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 16.sp,
                    color = SlateText
                )
                Spacer(modifier = Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    card.points.forEach { pt ->
                        Text(
                            text = "• $pt",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = SlateText,
                            lineHeight = 17.sp
                        )
                    }
                }
                if (!card.exampleCode.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(CodeBg)
                            .padding(10.dp)
                    ) {
                        Text(
                            text = card.exampleCode,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 11.sp,
                            color = CodeText
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                DuoTactileButton(
                    onClick = onDismiss,
                    containerColor = DuoBlue,
                    lipColor = DuoBlueDark,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "KEMBALI KE SOAL", fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun ExitLessonConfirmDialog(
    onContinue: () -> Unit,
    onExit: () -> Unit
) {
    Dialog(onDismissRequest = onContinue) {
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = Color.White,
            border = BorderStroke(1.5.dp, SlateBorder)
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "🤔", fontSize = 40.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Keluar dari Pelajaran?",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = SlateText
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Progres soal di sesi ini tidak akan tersimpan.",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = SlateMuted,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(18.dp))
                DuoTactileButton(
                    onClick = onContinue,
                    containerColor = DuoBlue,
                    lipColor = DuoBlueDark,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "LANJUTKAN BELAJAR", fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                }
                Spacer(modifier = Modifier.height(6.dp))
                TextButton(onClick = onExit) {
                    Text(text = "Keluar Saja", color = DuoRed, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
fun ResetProgressConfirmDialog(
    onCancel: () -> Unit,
    onConfirm: () -> Unit
) {
    Dialog(onDismissRequest = onCancel) {
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = Color.White,
            border = BorderStroke(1.5.dp, SlateBorder)
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "⚠️", fontSize = 40.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Reset Semua Progres?",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = SlateText
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Semua XP, level lulus, dan permata akan kembali ke awal.",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = SlateMuted,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(18.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    DuoTactileButton(
                        onClick = onCancel,
                        containerColor = Color(0xFFF1F5F9),
                        lipColor = SlateBorder,
                        contentColor = SlateText,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = "Batal", fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                    }
                    DuoTactileButton(
                        onClick = onConfirm,
                        containerColor = DuoRed,
                        lipColor = DuoRedDark,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = "Ya, Reset", fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}
