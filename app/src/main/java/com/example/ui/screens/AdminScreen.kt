package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.*
import com.example.ui.components.StatBadgeCard
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.*
import com.example.ui.util.tr
import kotlin.math.roundToInt

private enum class AdminTab(val label: String) {
    OVERVIEW("Overview"),
    MCQS("MCQs"),
    CATEGORIES("Categories"),
    MOCKS("Mock Tests"),
    PAPERS("Papers"),
    NOTES("Notes"),
    NOTICES("Notices"),
    STUDENTS("Students")
}

@Composable
fun AdminScreen(
    currentUser: UserEntity,
    categories: List<CategoryEntity>,
    questions: List<QuestionEntity>,
    oldPapers: List<OldPaperEntity>,
    mockTests: List<MockTestEntity>,
    studyMaterials: List<StudyMaterialEntity>,
    notices: List<NoticeEntity>,
    allUsers: List<UserEntity>,
    allResults: List<TestResultEntity>,
    onSaveQuestion: (QuestionEntity) -> Unit,
    onDeleteQuestion: (Long) -> Unit,
    onClearReport: (Long) -> Unit,
    onSaveCategory: (CategoryEntity) -> Unit,
    onDeleteCategory: (String) -> Unit,
    onSaveMockTest: (MockTestEntity) -> Unit,
    onDeleteMockTest: (Long) -> Unit,
    onSaveOldPaper: (OldPaperEntity) -> Unit,
    onDeleteOldPaper: (Long) -> Unit,
    onSaveStudyMaterial: (StudyMaterialEntity) -> Unit,
    onDeleteStudyMaterial: (Long) -> Unit,
    onSaveNotice: (NoticeEntity) -> Unit,
    onDeleteNotice: (Long) -> Unit,
    onDeleteStudent: (Long) -> Unit,
    onBack: () -> Unit
) {
    if (!currentUser.isAdmin) {
        Column(modifier = Modifier.fillMaxSize()) {
            SubScreenTopBar(title = tr("Restricted", "प्रतिबन्धित"), onBack = onBack)
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(tr("Admin access required.", "एडमिन अनुमति आवश्यक छ।"))
            }
        }
        return
    }

    var activeTab by remember { mutableStateOf(AdminTab.OVERVIEW) }
    var editingQuestion by remember { mutableStateOf<QuestionEntity?>(null) }
    var showAddQuestion by remember { mutableStateOf(false) }
    var showAddCategory by remember { mutableStateOf(false) }
    var showAddMock by remember { mutableStateOf(false) }
    var showAddPaper by remember { mutableStateOf(false) }
    var showAddNote by remember { mutableStateOf(false) }
    var showAddNotice by remember { mutableStateOf(false) }

    val reportedCount = questions.count { it.isReported }

    Scaffold(
        topBar = {
            SubScreenTopBar(
                title = tr("Admin Dashboard", "एडमिन ड्यासबोर्ड"),
                onBack = onBack
            )
        },
        floatingActionButton = {
            when (activeTab) {
                AdminTab.MCQS -> FloatingActionButton(onClick = { editingQuestion = null; showAddQuestion = true }) {
                    Icon(Icons.Rounded.Add, "Add MCQ")
                }
                AdminTab.CATEGORIES -> FloatingActionButton(onClick = { showAddCategory = true }) {
                    Icon(Icons.Rounded.Add, "Add Category")
                }
                AdminTab.MOCKS -> FloatingActionButton(onClick = { showAddMock = true }) {
                    Icon(Icons.Rounded.Add, "Add Mock")
                }
                AdminTab.PAPERS -> FloatingActionButton(onClick = { showAddPaper = true }) {
                    Icon(Icons.Rounded.Add, "Add Paper")
                }
                AdminTab.NOTES -> FloatingActionButton(onClick = { showAddNote = true }) {
                    Icon(Icons.Rounded.Add, "Add Study Note")
                }
                AdminTab.NOTICES -> FloatingActionButton(onClick = { showAddNotice = true }) {
                    Icon(Icons.Rounded.Add, "Publish Notice")
                }
                else -> {}
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(AdminTab.entries) { tab ->
                    FilterChip(
                        selected = activeTab == tab,
                        onClick = { activeTab = tab },
                        label = {
                            val badge = if (tab == AdminTab.MCQS && reportedCount > 0) " ($reportedCount!)" else ""
                            Text(tab.label + badge)
                        }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 88.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                when (activeTab) {
                    AdminTab.OVERVIEW -> {
                        item {
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                StatBadgeCard("Students", "${allUsers.count { !it.isAdmin }}", Icons.Rounded.People, RoyalBlue, Modifier.weight(1f))
                                StatBadgeCard("MCQs", "${questions.size}", Icons.Rounded.Quiz, NavyDeep, Modifier.weight(1f))
                            }
                        }
                        item {
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                StatBadgeCard("Tests Taken", "${allResults.size}", Icons.Rounded.Assessment, EmeraldSuccess, Modifier.weight(1f))
                                StatBadgeCard("Reported", "$reportedCount", Icons.Rounded.Flag, if (reportedCount > 0) CrimsonError else GoldAccent, Modifier.weight(1f))
                            }
                        }
                        item {
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                StatBadgeCard("Mock Sets", "${mockTests.size}", Icons.Rounded.Timer, Color(0xFF7C3AED), Modifier.weight(1f))
                                StatBadgeCard("Notes/Papers", "${studyMaterials.size + oldPapers.size}", Icons.Rounded.MenuBook, Color(0xFF0D9488), Modifier.weight(1f))
                            }
                        }
                        if (reportedCount > 0) {
                            item {
                                Text("Reported Questions", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = CrimsonError)
                            }
                            items(questions.filter { it.isReported }, key = { it.id }) { q ->
                                AdminItemCard(
                                    title = q.questionEn,
                                    subtitle = "Reason: ${q.reportReason}",
                                    onEdit = { editingQuestion = q; showAddQuestion = true },
                                    onDelete = { onDeleteQuestion(q.id) },
                                    extraActionLabel = "Clear Flag",
                                    onExtraAction = { onClearReport(q.id) }
                                )
                            }
                        }
                    }

                    AdminTab.MCQS -> {
                        items(questions, key = { it.id }) { q ->
                            AdminItemCard(
                                title = q.questionEn,
                                subtitle = "${q.subject} • ${q.categoryId}${if (q.isReported) " • REPORTED" else ""}",
                                onEdit = { editingQuestion = q; showAddQuestion = true },
                                onDelete = { onDeleteQuestion(q.id) },
                                extraActionLabel = if (q.isReported) "Clear Flag" else null,
                                onExtraAction = if (q.isReported) ({ onClearReport(q.id) }) else null
                            )
                        }
                    }

                    AdminTab.CATEGORIES -> {
                        items(categories, key = { it.id }) { cat ->
                            AdminItemCard(
                                title = "${cat.nameEn} (${cat.nameNe})",
                                subtitle = cat.descriptionEn,
                                onDelete = { onDeleteCategory(cat.id) }
                            )
                        }
                    }

                    AdminTab.MOCKS -> {
                        items(mockTests, key = { it.id }) { m ->
                            AdminItemCard(
                                title = m.titleEn,
                                subtitle = "${m.totalQuestions} Q • ${m.durationMinutes} min • -${m.negativeMarking} neg",
                                onDelete = { onDeleteMockTest(m.id) }
                            )
                        }
                    }

                    AdminTab.PAPERS -> {
                        items(oldPapers, key = { it.id }) { p ->
                            AdminItemCard(
                                title = p.titleEn,
                                subtitle = "${p.year} BS • ${p.subject} • ${if (p.pdfUri.isNotBlank()) "PDF attached" else "Built-in text"}",
                                onDelete = { onDeleteOldPaper(p.id) }
                            )
                        }
                    }

                    AdminTab.NOTES -> {
                        items(studyMaterials, key = { it.id }) { mat ->
                            AdminItemCard(
                                title = mat.titleEn,
                                subtitle = "${mat.subject} • ${mat.readMinutes} min read",
                                onDelete = { onDeleteStudyMaterial(mat.id) }
                            )
                        }
                    }

                    AdminTab.NOTICES -> {
                        items(notices, key = { it.id }) { n ->
                            AdminItemCard(
                                title = n.titleEn,
                                subtitle = "${n.category} • ${n.publishedDate}",
                                onDelete = { onDeleteNotice(n.id) }
                            )
                        }
                    }

                    AdminTab.STUDENTS -> {
                        items(allUsers, key = { it.id }) { u ->
                            val studentResults = allResults.filter { it.userId == u.id }
                            val avg = if (studentResults.isEmpty()) 0 else studentResults.map { it.accuracyPercent }.average().roundToInt()
                            AdminItemCard(
                                title = "${u.fullName}${if (u.isAdmin) " (ADMIN)" else ""}",
                                subtitle = "${u.email} • ${studentResults.size} tests • $avg% avg",
                                onDelete = if (u.id != currentUser.id) ({ onDeleteStudent(u.id) }) else null
                            )
                        }
                    }
                }
            }
        }
    }

    if (showAddQuestion) {
        QuestionEditorDialog(
            initial = editingQuestion,
            categories = categories,
            onDismiss = { showAddQuestion = false },
            onSave = { onSaveQuestion(it); showAddQuestion = false }
        )
    }
    if (showAddCategory) {
        CategoryEditorDialog(
            onDismiss = { showAddCategory = false },
            onSave = { onSaveCategory(it); showAddCategory = false }
        )
    }
    if (showAddMock) {
        MockEditorDialog(
            categories = categories,
            onDismiss = { showAddMock = false },
            onSave = { onSaveMockTest(it); showAddMock = false }
        )
    }
    if (showAddPaper) {
        PaperEditorDialog(
            categories = categories,
            onDismiss = { showAddPaper = false },
            onSave = { onSaveOldPaper(it); showAddPaper = false }
        )
    }
    if (showAddNote) {
        NoteEditorDialog(
            onDismiss = { showAddNote = false },
            onSave = { onSaveStudyMaterial(it); showAddNote = false }
        )
    }
    if (showAddNotice) {
        NoticeEditorDialog(
            onDismiss = { showAddNotice = false },
            onSave = { onSaveNotice(it); showAddNotice = false }
        )
    }
}

@Composable
private fun AdminItemCard(
    title: String,
    subtitle: String,
    onEdit: (() -> Unit)? = null,
    onDelete: (() -> Unit)? = null,
    extraActionLabel: String? = null,
    onExtraAction: (() -> Unit)? = null
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    Spacer(Modifier.height(2.dp))
                    Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
                }
                if (onEdit != null) {
                    IconButton(onClick = onEdit) {
                        Icon(Icons.Rounded.Edit, "Edit", tint = RoyalBlue)
                    }
                }
                if (onDelete != null) {
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Rounded.DeleteOutline, "Delete", tint = CrimsonError)
                    }
                }
            }
            if (extraActionLabel != null && onExtraAction != null) {
                TextButton(onClick = onExtraAction) {
                    Text(extraActionLabel)
                }
            }
        }
    }
}
