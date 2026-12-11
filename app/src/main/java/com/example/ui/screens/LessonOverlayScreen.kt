package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ExcelValue
import com.example.model.LessonCard
import com.example.model.Question
import com.example.ui.ActiveLessonSession
import com.example.ui.components.DuoTactileButton
import com.example.ui.components.ExcelGridView
import com.example.ui.components.PivotFieldSelector
import com.example.ui.components.PivotResultPreview
import com.example.ui.theme.CodeBg
import com.example.ui.theme.CodeText
import com.example.ui.theme.DuoBlue
import com.example.ui.theme.DuoBlueDark
import com.example.ui.theme.DuoGreen
import com.example.ui.theme.DuoGreenDark
import com.example.ui.theme.DuoPurple
import com.example.ui.theme.DuoRed
import com.example.ui.theme.DuoRedDark
import com.example.ui.theme.ExcelGreen
import com.example.ui.theme.ExcelGreenBorder
import com.example.ui.theme.ExcelGreenDark
import com.example.ui.theme.ExcelGreenLight
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateText

@Composable
fun LessonOverlayScreen(
    session: ActiveLessonSession,
    hearts: Int,
    onRequestExit: () -> Unit,
    onOpenStudyCard: () -> Unit,
    onSelectMcq: (Int) -> Unit,
    onSelectCell: (String) -> Unit,
    onAppendChip: (String) -> Unit,
    onUpdateFormula: (String) -> Unit,
    onBackspaceFormula: () -> Unit,
    onUpdatePivot: (rows: String?, columns: String?, values: String?) -> Unit,
    onUseHint: () -> Unit,
    onPrimaryAction: () -> Unit
) {
    BackHandler {
        if (session.isCompleted) {
            onPrimaryAction()
        } else {
            onRequestExit()
        }
    }

    val totalQuestions = session.level.questions.size.coerceAtLeast(1)
    val rawProgress = when {
        session.isCompleted -> 1f
        session.showingLessonCard -> 0.06f
        else -> ((session.questionIndex + 0.35f) / totalQuestions).coerceIn(0.12f, 0.96f)
    }
    val animatedProgress by animateFloatAsState(targetValue = rawProgress, label = "lesson_prog")

    Surface(
        color = Color.White,
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 600.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    IconButton(
                        onClick = { if (session.isCompleted) onPrimaryAction() else onRequestExit() },
                        modifier = Modifier.testTag("btn_close_lesson")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Keluar dari pelajaran",
                            tint = SlateMuted
                        )
                    }

                    LinearProgressIndicator(
                        progress = { animatedProgress },
                        modifier = Modifier
                            .weight(1f)
                            .height(14.dp)
                            .clip(RoundedCornerShape(99.dp)),
                        color = DuoGreen,
                        trackColor = SlateBorder
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.padding(end = 6.dp)
                    ) {
                        Text(text = "❤️", fontSize = 16.sp)
                        Text(
                            text = hearts.toString(),
                            color = DuoRed,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp
                        )
                    }
                }
                HorizontalDivider(color = Color(0xFFF1F5F9))

                // Body
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 16.dp)
                ) {
                    when {
                        session.isCompleted -> {
                            LevelCompleteView(
                                title = session.level.title,
                                gainedXp = session.gainedXp,
                                gainedGems = session.gainedGems,
                                onContinue = onPrimaryAction
                            )
                        }
                        session.showingLessonCard && session.level.lessonCard != null -> {
                            LessonIntroCardView(
                                levelId = session.level.id,
                                icon = session.level.icon,
                                card = session.level.lessonCard
                            )
                        }
                        else -> {
                            val question = session.level.questions.getOrNull(session.questionIndex)
                            if (question != null) {
                                QuestionBodyView(
                                    levelId = session.level.id,
                                    qIndex = session.questionIndex,
                                    totalQ = totalQuestions,
                                    hasLessonCard = session.level.lessonCard != null,
                                    question = question,
                                    session = session,
                                    onOpenStudyCard = onOpenStudyCard,
                                    onSelectMcq = onSelectMcq,
                                    onSelectCell = onSelectCell,
                                    onAppendChip = onAppendChip,
                                    onUpdateFormula = onUpdateFormula,
                                    onBackspaceFormula = onBackspaceFormula,
                                    onUpdatePivot = onUpdatePivot
                                )
                            }
                        }
                    }
                }

                // Footer Action Bar (hidden when completed)
                if (!session.isCompleted) {
                    val currentQuestion = session.level.questions.getOrNull(session.questionIndex)
                    val footerBg = when {
                        !session.isAnswered -> Color.White
                        session.isCorrect -> Color(0xFFECFCCB)
                        else -> Color(0xFFFFE4E6)
                    }
                    val footerBorder = when {
                        !session.isAnswered -> SlateBorder
                        session.isCorrect -> Color(0xFFBEF264)
                        else -> Color(0xFFFDA4AF)
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(footerBg)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(2.dp)
                                .background(footerBorder)
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .navigationBarsPadding()
                                .padding(16.dp)
                        ) {
                            AnimatedVisibility(visible = session.isAnswered && currentQuestion != null) {
                                if (currentQuestion != null) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(bottom = 12.dp),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(32.dp)
                                                .clip(CircleShape)
                                                .background(if (session.isCorrect) DuoGreen else DuoRed),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = if (session.isCorrect) "✓" else "✕",
                                                color = Color.White,
                                                fontWeight = FontWeight.ExtraBold,
                                                fontSize = 16.sp
                                            )
                                        }
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = if (session.isCorrect) "Tepat Sekali!" else "Kurang Tepat!",
                                                color = if (session.isCorrect) Color(0xFF365314) else Color(0xFF881337),
                                                fontWeight = FontWeight.ExtraBold,
                                                fontSize = 15.sp
                                            )
                                            Text(
                                                text = currentQuestion.explanation,
                                                color = if (session.isCorrect) Color(0xFF3F6212) else Color(0xFF9F1239),
                                                fontWeight = FontWeight.SemiBold,
                                                fontSize = 12.sp,
                                                lineHeight = 17.sp
                                            )
                                        }
                                    }
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (!session.showingLessonCard && !session.isAnswered) {
                                    DuoTactileButton(
                                        onClick = onUseHint,
                                        containerColor = Color(0xFFF0F9FF),
                                        lipColor = Color(0xFFBAE6FD),
                                        contentColor = Color(0xFF0284C7),
                                        borderColor = Color(0xFFBAE6FD),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                                        modifier = Modifier
                                            .width(116.dp)
                                            .testTag("btn_lesson_hint")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Lightbulb,
                                            contentDescription = "Petunjuk",
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "Petunjuk",
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 12.sp
                                        )
                                    }
                                }

                                val (btnText, btnColor, btnLip) = when {
                                    session.showingLessonCard -> Triple("MULAI LATIHAN SOAL →", DuoBlue, DuoBlueDark)
                                    session.isAnswered && session.isCorrect -> Triple("LANJUTKAN", DuoGreen, DuoGreenDark)
                                    session.isAnswered && !session.isCorrect && hearts == 0 -> Triple("NYAWA HABIS", DuoRed, DuoRedDark)
                                    session.isAnswered && !session.isCorrect -> Triple("MENGERTI", DuoRed, DuoRedDark)
                                    else -> Triple("PERIKSA", DuoGreen, DuoGreenDark)
                                }

                                DuoTactileButton(
                                    onClick = onPrimaryAction,
                                    containerColor = btnColor,
                                    lipColor = btnLip,
                                    contentColor = Color.White,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("btn_lesson_primary")
                                ) {
                                    Text(
                                        text = btnText,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LessonIntroCardView(
    levelId: String,
    icon: String,
    card: LessonCard
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                color = Color(0xFFE0F2FE),
                shape = RoundedCornerShape(99.dp)
            ) {
                Text(
                    text = "📖 ${card.badge}",
                    color = Color(0xFF075985),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                )
            }
            Text(
                text = "Level $levelId",
                color = SlateMuted,
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }

        Surface(
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.5.dp, ExcelGreenBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .background(
                        Brush.verticalGradient(
                            listOf(ExcelGreenLight, Color(0xFFF0FDFA))
                        )
                    )
                    .padding(18.dp)
            ) {
                Text(text = icon, fontSize = 34.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = card.heading,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = SlateText,
                    lineHeight = 26.sp
                )
                Spacer(modifier = Modifier.height(14.dp))

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    card.points.forEach { pt ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .background(ExcelGreen),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "✓",
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Text(
                                text = pt,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = SlateText,
                                lineHeight = 20.sp,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                if (!card.exampleCode.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(CodeBg)
                            .padding(14.dp)
                    ) {
                        Text(
                            text = "CONTOH PENULISAN:",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF94A3B8)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = card.exampleCode,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = CodeText
                        )
                    }
                }
            }
        }

        Text(
            text = "💡 Kamu bisa membuka kembali catatan materi ini kapan saja saat mengerjakan soal.",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = SlateMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun QuestionBodyView(
    levelId: String,
    qIndex: Int,
    totalQ: Int,
    hasLessonCard: Boolean,
    question: Question,
    session: ActiveLessonSession,
    onOpenStudyCard: () -> Unit,
    onSelectMcq: (Int) -> Unit,
    onSelectCell: (String) -> Unit,
    onAppendChip: (String) -> Unit,
    onUpdateFormula: (String) -> Unit,
    onBackspaceFormula: () -> Unit,
    onUpdatePivot: (rows: String?, columns: String?, values: String?) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = ExcelGreenLight,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, ExcelGreenBorder)
            ) {
                Text(
                    text = "$levelId • Soal ${qIndex + 1}/$totalQ",
                    color = ExcelGreen,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                )
            }
            if (hasLessonCard) {
                Surface(
                    onClick = onOpenStudyCard,
                    color = Color(0xFFF0F9FF),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color(0xFFBAE6FD))
                ) {
                    Text(
                        text = "📖 Materi",
                        color = Color(0xFF0284C7),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }
        }

        Text(
            text = question.prompt,
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            color = SlateText,
            lineHeight = 24.sp
        )

        when (question) {
            is Question.MultipleChoice -> {
                if (!question.formulaTemplate.isNullOrBlank()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(CodeBg)
                            .padding(14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = question.formulaTemplate,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = CodeText
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    question.options.forEachIndexed { idx, opt ->
                        val isSelected = session.selectedOptionIdx == idx
                        DuoTactileButton(
                            onClick = { onSelectMcq(idx) },
                            enabled = !session.isAnswered,
                            containerColor = if (isSelected) Color(0xFFF0F9FF) else Color.White,
                            lipColor = if (isSelected) DuoBlue else SlateBorder,
                            contentColor = if (isSelected) Color(0xFF0C4A6E) else SlateText,
                            borderColor = if (isSelected) DuoBlue else SlateBorder,
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("mcq_option_$idx")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(RoundedCornerShape(9.dp))
                                        .background(if (isSelected) DuoBlue else Color(0xFFF1F5F9)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = ('A' + idx).toString(),
                                        color = if (isSelected) Color.White else SlateMuted,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 12.sp
                                    )
                                }
                                Text(
                                    text = opt.text,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            is Question.CellSelect -> {
                ExcelGridView(
                    grid = question.grid,
                    selectedCellRef = session.selectedCellRef,
                    onCellClick = { _, _, ref -> onSelectCell(ref) }
                )
                Text(
                    text = "👆 Ketuk salah satu sel di tabel atas" +
                        (session.selectedCellRef?.let { " (Terpilih: $it)" } ?: ""),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = SlateMuted,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            is Question.FormulaBuilder -> {
                ExcelGridView(
                    grid = question.grid,
                    targetCellRef = question.targetCell
                )

                // Formula Input Bar
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFFF8FAFC),
                    border = BorderStroke(2.dp, ExcelGreen),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = ExcelGreen,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = question.targetCell,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 12.sp,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = "fx",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            color = SlateMuted
                        )
                        Box(modifier = Modifier.weight(1f)) {
                            if (session.userFormula.isEmpty()) {
                                Text(
                                    text = "Ketuk tombol rumus di bawah...",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 12.sp,
                                    color = SlateMuted
                                )
                            }
                            BasicTextField(
                                value = session.userFormula,
                                onValueChange = onUpdateFormula,
                                enabled = !session.isAnswered,
                                singleLine = true,
                                textStyle = TextStyle(
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = SlateText
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("lesson_formula_input")
                            )
                        }
                        IconButton(
                            onClick = onBackspaceFormula,
                            enabled = !session.isAnswered,
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(SlateBorder)
                                .testTag("btn_formula_backspace")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Backspace,
                                contentDescription = "Hapus satu karakter",
                                tint = SlateText,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }

                // Touch-friendly Formula Chips
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    question.chips.forEachIndexed { idx, chip ->
                        DuoTactileButton(
                            onClick = { onAppendChip(chip) },
                            enabled = !session.isAnswered,
                            containerColor = Color.White,
                            lipColor = SlateBorder,
                            contentColor = SlateText,
                            borderColor = SlateBorder,
                            cornerRadius = 12.dp,
                            lipHeight = 3.dp,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                            modifier = Modifier
                                .widthIn(min = 48.dp)
                                .testTag("formula_chip_$idx")
                        ) {
                            Text(
                                text = chip,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }

            is Question.PivotBuilder -> {
                // 1. Source Data Table
                Text(
                    text = "1. TABEL DATA SUMBER (SOURCE DATA):",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = SlateMuted
                )
                val headers = question.dataset.firstOrNull()?.keys?.toList().orEmpty()
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color.White)
                ) {
                    Row(modifier = Modifier.background(ExcelGreenDark)) {
                        headers.forEach { h ->
                            Text(
                                text = h,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(horizontal = 8.dp, vertical = 7.dp)
                            )
                        }
                    }
                    question.dataset.forEachIndexed { idx, rowMap ->
                        Row(
                            modifier = Modifier.background(if (idx % 2 == 0) Color.White else Color(0xFFF8FAFC))
                        ) {
                            headers.forEach { h ->
                                val cell = rowMap[h] ?: ExcelValue.Empty
                                Text(
                                    text = cell.displayString(),
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.sp,
                                    color = SlateText,
                                    textAlign = if (cell is ExcelValue.Num) TextAlign.End else TextAlign.Start,
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(horizontal = 8.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }

                // 2. PivotTable Fields Configurator
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFFFAF5FF),
                    border = BorderStroke(1.5.dp, Color(0xFFE9D5FF)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "2. ATUR AREA PIVOTTABLE FIELDS:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF6B21A8),
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PivotFieldSelector(
                                label = "ROWS",
                                accentColor = DuoPurple,
                                bgColor = Color.White,
                                selectedValue = session.pivotConfig.rows,
                                options = question.availableFields,
                                emptyLabel = "- Pilih -",
                                onSelect = { onUpdatePivot(it, null, null) },
                                modifier = Modifier.weight(1f)
                            )
                            PivotFieldSelector(
                                label = "COLUMNS",
                                accentColor = DuoBlue,
                                bgColor = Color.White,
                                selectedValue = session.pivotConfig.columns,
                                options = question.availableFields,
                                emptyLabel = "- Kosong -",
                                onSelect = { onUpdatePivot(null, it, null) },
                                modifier = Modifier.weight(1f)
                            )
                            PivotFieldSelector(
                                label = "VALUES (Σ)",
                                accentColor = ExcelGreen,
                                bgColor = Color.White,
                                selectedValue = if (session.pivotConfig.values.isNotBlank()) "Sum ${session.pivotConfig.values}" else "",
                                options = question.availableFields,
                                emptyLabel = "- Pilih -",
                                onSelect = { onUpdatePivot(null, null, it) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                // 3. Live Output Preview
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.5.dp, SlateBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "3. PRATINJAU HASIL PIVOT TABLE:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = SlateMuted,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        PivotResultPreview(
                            dataset = question.dataset,
                            rowField = session.pivotConfig.rows,
                            colField = session.pivotConfig.columns,
                            valField = session.pivotConfig.values
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LevelCompleteView(
    title: String,
    gainedXp: Int,
    gainedGems: Int,
    onContinue: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "🎉", fontSize = 62.sp)
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Level Selesai!",
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFFD97706)
        )
        Text(
            text = title,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = SlateMuted,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(26.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 320.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color(0xFFFFFBEB),
                border = BorderStroke(2.dp, Color(0xFFFCD34D)),
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "TOTAL XP",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFB45309)
                    )
                    Text(
                        text = "+$gainedXp ⚡",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFD97706)
                    )
                }
            }
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color(0xFFF0F9FF),
                border = BorderStroke(2.dp, Color(0xFF7DD3FC)),
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "PERMATA",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF0369A1)
                    )
                    Text(
                        text = "+$gainedGems 💎",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = DuoBlue
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        DuoTactileButton(
            onClick = onContinue,
            containerColor = DuoGreen,
            lipColor = DuoGreenDark,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 320.dp)
                .testTag("btn_complete_continue")
        ) {
            Text(
                text = "LANJUT BELAJAR",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.sp
            )
        }
    }
}
