package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
import com.example.data.local.QuestionEntity
import com.example.ui.components.EmptyStateView
import com.example.ui.theme.*
import com.example.ui.util.LocalIsNepali
import com.example.ui.util.Subjects
import com.example.ui.util.tr
import com.example.ui.viewmodel.ActiveQuizSession
import kotlin.math.roundToInt

@Composable
fun PracticeScreen(
    categories: List<CategoryEntity>,
    questions: List<QuestionEntity>,
    bookmarkedIds: Set<Long>,
    initialCategory: String,
    activeSession: ActiveQuizSession?,
    onStartPractice: (String, List<QuestionEntity>, String, String) -> Unit,
    onAnswerQuestion: (Long, Int) -> Unit,
    onMoveIndex: (Int) -> Unit,
    onFinishPractice: () -> Unit,
    onClosePractice: () -> Unit,
    onToggleBookmark: (Long) -> Unit,
    onReportQuestion: (Long, String) -> Unit
) {
    if (activeSession != null) {
        PracticeQuizRunner(
            session = activeSession,
            bookmarkedIds = bookmarkedIds,
            onAnswer = onAnswerQuestion,
            onMoveIndex = onMoveIndex,
            onFinish = onFinishPractice,
            onClose = onClosePractice,
            onToggleBookmark = onToggleBookmark,
            onReport = onReportQuestion
        )
        return
    }

    val isNepali = LocalIsNepali.current
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember(initialCategory) { mutableStateOf(initialCategory) }
    var selectedSubject by remember { mutableStateOf("All") }
    var onlyBookmarked by remember { mutableStateOf(false) }

    val filtered = remember(questions, searchQuery, selectedCategory, selectedSubject, onlyBookmarked, bookmarkedIds) {
        questions.filter { q ->
            val matchCat = selectedCategory == "All" || q.categoryId == selectedCategory
            val matchSub = selectedSubject == "All" || q.subject == selectedSubject
            val matchBm = !onlyBookmarked || q.id in bookmarkedIds
            val query = searchQuery.trim().lowercase()
            val matchSearch = query.isBlank() ||
                q.questionEn.lowercase().contains(query) ||
                q.questionNe.contains(query) ||
                q.subject.lowercase().contains(query) ||
                q.year.contains(query)
            matchCat && matchSub && matchBm && matchSearch
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = tr("MCQ Practice Bank", "बहुवैकल्पिक अभ्यास संग्रह"),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = tr(
                    "Instant answers, Nepali & English explanations, bookmarks & random drills",
                    "तुरुन्त उत्तर, विस्तृत व्याख्या, बुकमार्क र अनियमित अभ्यास"
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Search
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text(tr("Search questions, subject, or year...", "प्रश्न, विषय वा वर्ष खोज्नुहोस्...")) },
                leadingIcon = { Icon(Icons.Rounded.Search, null) },
                trailingIcon = {
                    if (searchQuery.isNotBlank()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Rounded.Close, "Clear")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().testTag("practice_search")
            )
        }

        // Subject filter chips
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = onlyBookmarked,
                        onClick = { onlyBookmarked = !onlyBookmarked },
                        label = { Text(tr("Saved (${bookmarkedIds.size})", "बुकमार्क (${bookmarkedIds.size})")) },
                        leadingIcon = {
                            Icon(
                                if (onlyBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                                null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    )
                }
                items(Subjects.all) { sub ->
                    FilterChip(
                        selected = selectedSubject == sub,
                        onClick = { selectedSubject = sub },
                        label = { Text(Subjects.label(sub, isNepali)) }
                    )
                }
            }
        }

        // Category filter chips
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    AssistChip(
                        onClick = { selectedCategory = "All" },
                        label = { Text(tr("All Exams", "सबै परीक्षा")) },
                        colors = if (selectedCategory == "All") {
                            AssistChipDefaults.assistChipColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                labelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        } else AssistChipDefaults.assistChipColors()
                    )
                }
                items(categories) { cat ->
                    val active = selectedCategory == cat.id
                    AssistChip(
                        onClick = { selectedCategory = cat.id },
                        label = { Text(if (isNepali) cat.nameNe else cat.nameEn) },
                        colors = if (active) {
                            AssistChipDefaults.assistChipColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                labelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        } else AssistChipDefaults.assistChipColors()
                    )
                }
            }
        }

        // Start Practice Actions
        item {
            val practiceTitle = if (selectedSubject == "All") {
                if (isNepali) "MCQ अभ्यास सेट" else "MCQ Practice Set"
            } else {
                "${Subjects.label(selectedSubject, isNepali)} Practice"
            }
            val randomTitle = if (isNepali) "अनियमित MCQ अभ्यास" else "Random MCQ Drill"
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = {
                        onStartPractice(practiceTitle, filtered, "PRACTICE", selectedCategory)
                    },
                    enabled = filtered.isNotEmpty(),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f).height(50.dp).testTag("start_practice_btn")
                ) {
                    Icon(Icons.Rounded.PlayArrow, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(tr("Start (${filtered.size})", "सुरु (${filtered.size})"))
                }
                OutlinedButton(
                    onClick = {
                        onStartPractice(
                            randomTitle,
                            filtered.shuffled().take(15),
                            "PRACTICE",
                            selectedCategory
                        )
                    },
                    enabled = filtered.isNotEmpty(),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f).height(50.dp).testTag("random_practice_btn")
                ) {
                    Icon(Icons.Rounded.Shuffle, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(tr("Random Quiz", "अनियमित"))
                }
            }
        }

        if (filtered.isEmpty()) {
            item {
                EmptyStateView(
                    icon = Icons.Outlined.SearchOff,
                    title = tr("No matching questions", "कुनै प्रश्न भेटिएन"),
                    subtitle = tr("Try changing your search or filters.", "खोज शब्द वा फिल्टर परिवर्तन गर्नुहोस्।")
                )
            }
        } else {
            items(filtered, key = { it.id }) { q ->
                val isBookmarked = q.id in bookmarkedIds
                Surface(
                    onClick = {
                        val idx = filtered.indexOfFirst { it.id == q.id }.coerceAtLeast(0)
                        val reordered = filtered.drop(idx) + filtered.take(idx)
                        onStartPractice(q.subject + " Practice", reordered, "PRACTICE", q.categoryId)
                    },
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = Subjects.label(q.subject, isNepali),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            if (q.year.isNotBlank()) {
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = q.year,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(Modifier.weight(1f))
                            IconButton(onClick = { onToggleBookmark(q.id) }) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = "Bookmark",
                                    tint = if (isBookmarked) GoldAccent else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Text(
                            text = if (isNepali) q.questionNe else q.questionEn,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PracticeQuizRunner(
    session: ActiveQuizSession,
    bookmarkedIds: Set<Long>,
    onAnswer: (Long, Int) -> Unit,
    onMoveIndex: (Int) -> Unit,
    onFinish: () -> Unit,
    onClose: () -> Unit,
    onToggleBookmark: (Long) -> Unit,
    onReport: (Long, String) -> Unit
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

    val question = session.questions[session.currentIndex]
    val picked = session.answers[question.id]
    val isAnswered = picked != null
    val isBookmarked = question.id in bookmarkedIds
    var showNavSheet by remember { mutableStateOf(false) }
    var showReportDialog by remember { mutableStateOf(false) }

    val options = if (isNepali) {
        listOf(question.optionANe, question.optionBNe, question.optionCNe, question.optionDNe)
    } else {
        listOf(question.optionAEn, question.optionBEn, question.optionCEn, question.optionDEn)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header bar
        Surface(tonalElevation = 2.dp, color = MaterialTheme.colorScheme.surface) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onClose) {
                        Icon(Icons.Rounded.Close, contentDescription = "Close")
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = session.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${tr("Question", "प्रश्न")} ${session.currentIndex + 1} / ${session.questions.size}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { onToggleBookmark(question.id) }) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = "Bookmark",
                            tint = if (isBookmarked) GoldAccent else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { showReportDialog = true }) {
                        Icon(Icons.Outlined.Flag, contentDescription = "Report question")
                    }
                    IconButton(onClick = { showNavSheet = true }) {
                        Icon(Icons.Rounded.GridView, contentDescription = "Question grid")
                    }
                }
                LinearProgressIndicator(
                    progress = { (session.currentIndex + 1f) / session.questions.size.toFloat() },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Scrollable Question Body
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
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
                if (question.examTag.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer
                    ) {
                        Text(
                            text = question.examTag,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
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
            options.forEachIndexed { idx, optText ->
                val isCorrect = idx == question.correctIndex
                val isSelected = idx == picked
                val bgColor = when {
                    isAnswered && isCorrect -> EmeraldSoft
                    isAnswered && isSelected && !isCorrect -> CrimsonSoft
                    else -> MaterialTheme.colorScheme.surface
                }
                val borderColor = when {
                    isAnswered && isCorrect -> EmeraldSuccess
                    isAnswered && isSelected && !isCorrect -> CrimsonError
                    else -> MaterialTheme.colorScheme.outline
                }
                val labelColor = when {
                    isAnswered && isCorrect -> Color(0xFF065F46)
                    isAnswered && isSelected && !isCorrect -> Color(0xFF991B1B)
                    else -> MaterialTheme.colorScheme.onSurface
                }

                Surface(
                    onClick = { onAnswer(question.id, idx) },
                    shape = RoundedCornerShape(14.dp),
                    color = bgColor,
                    border = BorderStroke(1.5.dp, borderColor),
                    modifier = Modifier.fillMaxWidth().testTag("practice_option_$idx")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isAnswered && isCorrect -> EmeraldSuccess
                                        isAnswered && isSelected -> CrimsonError
                                        else -> MaterialTheme.colorScheme.surfaceContainer
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = letters[idx],
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (isAnswered && (isCorrect || isSelected)) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = optText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = labelColor,
                            modifier = Modifier.weight(1f)
                        )
                        if (isAnswered && isCorrect) {
                            Icon(Icons.Rounded.CheckCircle, null, tint = EmeraldSuccess)
                        } else if (isAnswered && isSelected) {
                            Icon(Icons.Rounded.Cancel, null, tint = CrimsonError)
                        }
                    }
                }
            }

            AnimatedVisibility(visible = isAnswered) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Lightbulb, null, tint = GoldAccent, modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = tr("Explanation", "व्याख्या"),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = if (isNepali) question.explanationNe else question.explanationEn,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }

        // Bottom Controls
        Surface(tonalElevation = 4.dp, color = MaterialTheme.colorScheme.surface) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { onMoveIndex(session.currentIndex - 1) },
                    enabled = session.currentIndex > 0,
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Icon(Icons.Rounded.ArrowBack, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(tr("Previous", "अघिल्लो"))
                }
                if (session.currentIndex == session.questions.lastIndex) {
                    Button(
                        onClick = onFinish,
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess),
                        modifier = Modifier.weight(1f).height(48.dp).testTag("finish_practice_btn")
                    ) {
                        Text(tr("Finish & Score", "नतिजा हेर्नुहोस्"))
                    }
                } else {
                    Button(
                        onClick = { onMoveIndex(session.currentIndex + 1) },
                        modifier = Modifier.weight(1f).height(48.dp).testTag("next_practice_btn")
                    ) {
                        Text(tr("Next", "अर्को"))
                        Spacer(Modifier.width(6.dp))
                        Icon(Icons.Rounded.ArrowForward, null, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }

    if (showNavSheet) {
        AlertDialog(
            onDismissRequest = { showNavSheet = false },
            title = { Text(tr("Question Navigator", "प्रश्न तालिका")) },
            text = {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(5),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.heightIn(max = 260.dp)
                ) {
                    itemsIndexed(session.questions) { idx, q ->
                        val ans = session.answers[q.id]
                        val bg = when {
                            ans == null -> MaterialTheme.colorScheme.surfaceContainer
                            ans == q.correctIndex -> EmeraldSuccess
                            else -> CrimsonError
                        }
                        Surface(
                            onClick = {
                                onMoveIndex(idx)
                                showNavSheet = false
                            },
                            shape = RoundedCornerShape(10.dp),
                            color = bg,
                            border = if (idx == session.currentIndex) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null,
                            modifier = Modifier.aspectRatio(1f)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${idx + 1}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (ans != null) Color.White else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    showNavSheet = false
                    onFinish()
                }) {
                    Text(tr("Finish Quiz", "समाप्त गर्नुहोस्"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showNavSheet = false }) {
                    Text(tr("Close", "बन्द"))
                }
            }
        )
    }

    if (showReportDialog) {
        var reason by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showReportDialog = false },
            title = { Text(tr("Report Incorrect Question", "गलत प्रश्न रिपोर्ट गर्नुहोस्")) },
            text = {
                OutlinedTextField(
                    value = reason,
                    onValueChange = { reason = it },
                    label = { Text(tr("What seems wrong?", "समस्या के हो?")) },
                    placeholder = { Text(tr("e.g. Wrong answer key or typo", "जस्तै: गलत उत्तर")) },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(onClick = {
                    onReport(question.id, reason)
                    showReportDialog = false
                }) {
                    Text(tr("Submit Report", "पठाउनुहोस्"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showReportDialog = false }) {
                    Text(tr("Cancel", "रद्द"))
                }
            }
        )
    }
}

@Composable
fun QuizResultSummaryView(
    title: String,
    correct: Int,
    wrong: Int,
    skipped: Int,
    total: Int,
    marks: Double,
    totalMarks: Double,
    accuracy: Double,
    onDone: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .size(110.dp)
                .clip(CircleShape)
                .background(
                    if (accuracy >= 50) EmeraldSoft else GoldSoft
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (accuracy >= 50) Icons.Rounded.EmojiEvents else Icons.Rounded.AutoGraph,
                contentDescription = null,
                tint = if (accuracy >= 50) EmeraldSuccess else GoldAccent,
                modifier = Modifier.size(56.dp)
            )
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text = if (accuracy >= 70) tr("Excellent Performance!", "उत्कृष्ट नतिजा!")
            else if (accuracy >= 45) tr("Good Effort!", "राम्रो प्रयास!")
            else tr("Keep Practicing!", "अभ्यास जारी राख्नुहोस्!"),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(20.dp))

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(tr("Total Score", "कुल प्राप्ताङ्क"), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        text = "$marks / $totalMarks",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                HorizontalDivider()
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    ResultMiniStat(tr("Correct", "सही"), "$correct", EmeraldSuccess)
                    ResultMiniStat(tr("Wrong", "गलत"), "$wrong", CrimsonError)
                    ResultMiniStat(tr("Skipped", "छुटेको"), "$skipped", MaterialTheme.colorScheme.onSurfaceVariant)
                    ResultMiniStat(tr("Accuracy", "सटीकता"), "${accuracy.roundToInt()}%", RoyalBlue)
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onDone,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth().height(52.dp).testTag("result_done_btn")
        ) {
            Text(tr("Back to Tests", "फर्कनुहोस्"), fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ResultMiniStat(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = color)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
