package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.CategoryEntity
import com.example.data.local.MockTestEntity
import com.example.ui.components.EmptyStateView
import com.example.ui.components.formatTimer
import com.example.ui.theme.*
import com.example.ui.util.LocalIsNepali
import com.example.ui.util.Subjects
import com.example.ui.util.tr
import com.example.ui.viewmodel.ActiveQuizSession
import kotlinx.coroutines.delay

@Composable
fun MockTestScreen(
    categories: List<CategoryEntity>,
    mockTests: List<MockTestEntity>,
    activeSession: ActiveQuizSession?,
    onStartMock: (MockTestEntity) -> Unit,
    onAnswer: (Long, Int) -> Unit,
    onToggleFlag: (Long) -> Unit,
    onMoveIndex: (Int) -> Unit,
    onSubmitMock: () -> Unit,
    onCloseMock: () -> Unit
) {
    if (activeSession != null) {
        MockExamRunner(
            session = activeSession,
            onAnswer = onAnswer,
            onToggleFlag = onToggleFlag,
            onMoveIndex = onMoveIndex,
            onSubmit = onSubmitMock,
            onClose = onCloseMock
        )
        return
    }

    val isNepali = LocalIsNepali.current
    var selectedCat by remember { mutableStateOf("All") }

    val filtered = remember(mockTests, selectedCat) {
        if (selectedCat == "All") mockTests else mockTests.filter { it.categoryId == selectedCat }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = tr("Full Mock Examinations", "पूर्ण नमुना परीक्षाहरू"),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = tr(
                    "Timed Lok Sewa simulation with configurable negative marking & instant analysis",
                    "टाइमर, नेगेटिभ मार्किङ र तुरुन्त नतिजा विश्लेषण सहित वास्तविक परीक्षा अभ्यास"
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Info card
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = NavyDeep,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(GoldBright.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.Timer, null, tint = GoldBright)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = tr("Real Exam Rules", "परीक्षा नियमहरू"),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = tr(
                                "Auto-submits when time runs out. Review unanswered & flagged questions anytime before submit.",
                                "समय सकिएपछि स्वतः सबमिट हुन्छ। सबमिट गर्नुअघि सबै प्रश्न जाँच गर्न सकिन्छ।"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }

        if (filtered.isEmpty()) {
            item {
                EmptyStateView(
                    icon = Icons.Outlined.Assignment,
                    title = tr("No mock tests available", "कुनै नमुना परीक्षा छैन"),
                    subtitle = tr("Admins can create new mock tests from the Admin Panel.", "एडमिन प्यानलबाट नयाँ सेट थप्न सकिन्छ।")
                )
            }
        } else {
            items(filtered, key = { it.id }) { mock ->
                val cat = categories.firstOrNull { it.id == mock.categoryId }
                val totalMarks = mock.totalQuestions * mock.marksPerQuestion
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.75f)),
                    tonalElevation = 1.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            if (cat != null) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(cat.colorHex).copy(alpha = 0.14f)
                                ) {
                                    Text(
                                        text = if (isNepali) cat.nameNe else cat.nameEn,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(cat.colorHex),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (mock.negativeMarking > 0) CrimsonSoft else EmeraldSoft
                            ) {
                                Text(
                                    text = if (mock.negativeMarking > 0) "-${mock.negativeMarking} Negative" else "No Negative",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (mock.negativeMarking > 0) CrimsonError else EmeraldSuccess,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = if (isNepali) mock.titleNe else mock.titleEn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            MockMetaItem(Icons.Outlined.Quiz, "${mock.totalQuestions} Q")
                            MockMetaItem(Icons.Outlined.Schedule, "${mock.durationMinutes} min")
                            MockMetaItem(Icons.Outlined.Stars, "$totalMarks marks")
                        }
                        Spacer(Modifier.height(12.dp))
                        Button(
                            onClick = { onStartMock(mock) },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("start_mock_${mock.id}")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(tr("Start Mock Exam", "परीक्षा सुरु गर्नुहोस्"), fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MockMetaItem(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(4.dp))
        Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun MockExamRunner(
    session: ActiveQuizSession,
    onAnswer: (Long, Int) -> Unit,
    onToggleFlag: (Long) -> Unit,
    onMoveIndex: (Int) -> Unit,
    onSubmit: () -> Unit,
    onClose: () -> Unit
) {
    val isNepali = LocalIsNepali.current
    val result = session.completedResult

    if (result != null) {
        QuizResultSummaryView(
            title = session.title,
            correct = result.correct,
            wrong = result.wrong,
            skipped = result.skipped,
            total = result.totalQuestions,
            marks = result.marksObtained,
            totalMarks = result.totalMarks,
            accuracy = result.accuracyPercent,
            onDone = onClose
        )
        return
    }

    val totalDurationSec = session.durationMinutes * 60
    var remainingSec by remember(session.startedAtMillis) { mutableIntStateOf(totalDurationSec) }
    var showReviewDialog by remember { mutableStateOf(false) }
    var showExitConfirm by remember { mutableStateOf(false) }

    LaunchedEffect(session.startedAtMillis, session.completedResult) {
        while (remainingSec > 0 && session.completedResult == null) {
            delay(1000L)
            remainingSec--
            if (remainingSec == 0) {
                onSubmit()
            }
        }
    }

    val question = session.questions[session.currentIndex]
    val picked = session.answers[question.id]
    val isFlagged = question.id in session.flaggedIds
    val options = if (isNepali) {
        listOf(question.optionANe, question.optionBNe, question.optionCNe, question.optionDNe)
    } else {
        listOf(question.optionAEn, question.optionBEn, question.optionCEn, question.optionDEn)
    }
    val urgent = remainingSec <= 60

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        // Timer Exam Header
        Surface(color = if (urgent) CrimsonError else NavyDeep, tonalElevation = 4.dp) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { showExitConfirm = true }) {
                        Icon(Icons.Rounded.Close, "Exit exam", tint = Color.White)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = session.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Q ${session.currentIndex + 1}/${session.questions.size} • Answered ${session.answers.size}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = Color.White.copy(alpha = 0.18f),
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Rounded.Timer, null, tint = if (urgent) Color.White else GoldBright, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = formatTimer(remainingSec),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
                LinearProgressIndicator(
                    progress = { remainingSec.toFloat() / totalDurationSec.coerceAtLeast(1).toFloat() },
                    color = if (urgent) Color.White else GoldBright,
                    trackColor = Color.White.copy(alpha = 0.2f),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = Subjects.label(question.subject, isNepali),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                FilterChip(
                    selected = isFlagged,
                    onClick = { onToggleFlag(question.id) },
                    label = { Text(tr("Mark for Review", "पुनर्विचार")) },
                    leadingIcon = {
                        Icon(
                            if (isFlagged) Icons.Rounded.Flag else Icons.Outlined.Flag,
                            null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                )
            }

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (isNepali) question.questionNe else question.questionEn,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(18.dp)
                )
            }

            val letters = listOf("A", "B", "C", "D")
            options.forEachIndexed { idx, opt ->
                val selected = picked == idx
                Surface(
                    onClick = { onAnswer(question.id, idx) },
                    shape = RoundedCornerShape(14.dp),
                    color = if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f) else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        width = if (selected) 2.dp else 1.dp,
                        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                    ),
                    modifier = Modifier.fillMaxWidth().testTag("mock_option_$idx")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = letters[idx],
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(opt, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        // Bottom Exam Bar
        Surface(tonalElevation = 4.dp, color = MaterialTheme.colorScheme.surface) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { onMoveIndex(session.currentIndex - 1) },
                    enabled = session.currentIndex > 0,
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Text(tr("Prev", "अघिल्लो"))
                }
                OutlinedButton(
                    onClick = { showReviewDialog = true },
                    modifier = Modifier.weight(1f).height(48.dp).testTag("review_mock_btn")
                ) {
                    Text(tr("Review", "जाँच"))
                }
                if (session.currentIndex == session.questions.lastIndex) {
                    Button(
                        onClick = { showReviewDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess),
                        modifier = Modifier.weight(1f).height(48.dp).testTag("submit_mock_btn")
                    ) {
                        Text(tr("Submit", "सबमिट"))
                    }
                } else {
                    Button(
                        onClick = { onMoveIndex(session.currentIndex + 1) },
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        Text(tr("Next", "अर्को"))
                    }
                }
            }
        }
    }

    if (showReviewDialog) {
        AlertDialog(
            onDismissRequest = { showReviewDialog = false },
            title = { Text(tr("Review Answers & Submit", "उत्तर जाँच र सबमिट")) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Answered: ${session.answers.size}", color = EmeraldSuccess, fontWeight = FontWeight.Bold)
                        Text("Flagged: ${session.flaggedIds.size}", color = GoldAccent, fontWeight = FontWeight.Bold)
                        Text("Left: ${session.questions.size - session.answers.size}", color = CrimsonError, fontWeight = FontWeight.Bold)
                    }
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(5),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.heightIn(max = 220.dp)
                    ) {
                        itemsIndexed(session.questions) { idx, q ->
                            val isAns = session.answers.containsKey(q.id)
                            val isFlg = q.id in session.flaggedIds
                            val bg = when {
                                isFlg -> GoldBright
                                isAns -> RoyalBlue
                                else -> MaterialTheme.colorScheme.surfaceContainer
                            }
                            Surface(
                                onClick = {
                                    onMoveIndex(idx)
                                    showReviewDialog = false
                                },
                                shape = RoundedCornerShape(8.dp),
                                color = bg,
                                modifier = Modifier.aspectRatio(1f)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "${idx + 1}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (isAns || isFlg) Color.White else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showReviewDialog = false
                        onSubmit()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess)
                ) {
                    Text(tr("Submit Final", "अन्तिम सबमिट"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showReviewDialog = false }) {
                    Text(tr("Keep Going", "जारी राख्नुहोस्"))
                }
            }
        )
    }

    if (showExitConfirm) {
        AlertDialog(
            onDismissRequest = { showExitConfirm = false },
            title = { Text(tr("Exit Mock Exam?", "परीक्षा छोड्ने हो?")) },
            text = { Text(tr("Your progress in this attempt will not be saved.", "यो प्रयासको प्रगति सेभ हुने छैन।")) },
            confirmButton = {
                Button(
                    onClick = { showExitConfirm = false; onClose() },
                    colors = ButtonDefaults.buttonColors(containerColor = CrimsonError)
                ) {
                    Text(tr("Exit", "निस्कनुहोस्"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitConfirm = false }) {
                    Text(tr("Stay", "बस्नुहोस्"))
                }
            }
        )
    }
}
