package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.data.local.*
import com.example.ui.util.Subjects
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun QuestionEditorDialog(
    initial: QuestionEntity?,
    categories: List<CategoryEntity>,
    onDismiss: () -> Unit,
    onSave: (QuestionEntity) -> Unit
) {
    var catId by remember { mutableStateOf(initial?.categoryId ?: categories.firstOrNull()?.id ?: "nayab_subba") }
    var subject by remember { mutableStateOf(initial?.subject ?: "GK") }
    var qEn by remember { mutableStateOf(initial?.questionEn ?: "") }
    var qNe by remember { mutableStateOf(initial?.questionNe ?: "") }
    var optA by remember { mutableStateOf(initial?.optionAEn ?: "") }
    var optB by remember { mutableStateOf(initial?.optionBEn ?: "") }
    var optC by remember { mutableStateOf(initial?.optionCEn ?: "") }
    var optD by remember { mutableStateOf(initial?.optionDEn ?: "") }
    var correctIdx by remember { mutableIntStateOf(initial?.correctIndex ?: 0) }
    var explanation by remember { mutableStateOf(initial?.explanationEn ?: "") }
    var year by remember { mutableStateOf(initial?.year ?: "2082") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) "Add MCQ Question" else "Edit MCQ Question") },
        text = {
            Column(
                modifier = Modifier.heightIn(max = 420.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject (GK, IQ, Constitution...)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = catId, onValueChange = { catId = it }, label = { Text("Category ID (e.g. nayab_subba)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = qEn, onValueChange = { qEn = it }, label = { Text("Question (English)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = qNe, onValueChange = { qNe = it }, label = { Text("Question (Nepali optional)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optA, onValueChange = { optA = it }, label = { Text("Option A") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optB, onValueChange = { optB = it }, label = { Text("Option B") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optC, onValueChange = { optC = it }, label = { Text("Option C") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optD, onValueChange = { optD = it }, label = { Text("Option D") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                Text("Correct Answer:", style = MaterialTheme.typography.labelMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("A", "B", "C", "D").forEachIndexed { i, letter ->
                        FilterChip(selected = correctIdx == i, onClick = { correctIdx = i }, label = { Text(letter) })
                    }
                }
                OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("Explanation") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = year, onValueChange = { year = it }, label = { Text("Exam Year (BS)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(
                enabled = qEn.isNotBlank() && optA.isNotBlank() && optB.isNotBlank() && optC.isNotBlank() && optD.isNotBlank(),
                onClick = {
                    val neText = qNe.ifBlank { qEn }
                    onSave(
                        QuestionEntity(
                            id = initial?.id ?: 0L,
                            categoryId = catId.trim().ifBlank { "nayab_subba" },
                            subject = subject.trim().ifBlank { Subjects.all[1] },
                            questionEn = qEn.trim(),
                            questionNe = neText.trim(),
                            optionAEn = optA.trim(), optionBEn = optB.trim(),
                            optionCEn = optC.trim(), optionDEn = optD.trim(),
                            optionANe = optA.trim(), optionBNe = optB.trim(),
                            optionCNe = optC.trim(), optionDNe = optD.trim(),
                            correctIndex = correctIdx,
                            explanationEn = explanation.trim().ifBlank { "Verified by Admin." },
                            explanationNe = explanation.trim().ifBlank { "एडमिनद्वारा प्रमाणित।" },
                            year = year.trim(),
                            examTag = subject.trim(),
                            isReported = false,
                            reportReason = ""
                        )
                    )
                }
            ) {
                Text("Save MCQ")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
fun CategoryEditorDialog(onDismiss: () -> Unit, onSave: (CategoryEntity) -> Unit) {
    var nameEn by remember { mutableStateOf("") }
    var nameNe by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("New Exam Category") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = nameEn, onValueChange = { nameEn = it }, label = { Text("Name (English)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = nameNe, onValueChange = { nameNe = it }, label = { Text("Name (Nepali)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(enabled = nameEn.isNotBlank(), onClick = {
                val id = nameEn.trim().lowercase().replace(Regex("[^a-z0-9]+"), "_")
                onSave(
                    CategoryEntity(
                        id = id,
                        nameEn = nameEn.trim(),
                        nameNe = nameNe.trim().ifBlank { nameEn.trim() },
                        descriptionEn = desc.trim().ifBlank { "Loksewa exam category" },
                        descriptionNe = desc.trim().ifBlank { "लोकसेवा परीक्षा श्रेणी" },
                        iconKey = "work",
                        colorHex = 0xFF1D4ED8
                    )
                )
            }) { Text("Create") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
fun MockEditorDialog(
    categories: List<CategoryEntity>,
    onDismiss: () -> Unit,
    onSave: (MockTestEntity) -> Unit
) {
    var titleEn by remember { mutableStateOf("") }
    var catId by remember { mutableStateOf(categories.firstOrNull()?.id ?: "nayab_subba") }
    var duration by remember { mutableStateOf("15") }
    var totalQ by remember { mutableStateOf("10") }
    var negMark by remember { mutableStateOf("0.4") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Create Mock Test") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Mock Test Title") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = catId, onValueChange = { catId = it }, label = { Text("Category ID") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = duration, onValueChange = { duration = it }, label = { Text("Duration (minutes)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = totalQ, onValueChange = { totalQ = it }, label = { Text("Question Count") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = negMark, onValueChange = { negMark = it }, label = { Text("Negative Marking per Wrong") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(enabled = titleEn.isNotBlank(), onClick = {
                onSave(
                    MockTestEntity(
                        categoryId = catId.trim().ifBlank { "nayab_subba" },
                        titleEn = titleEn.trim(),
                        titleNe = titleEn.trim(),
                        durationMinutes = duration.toIntOrNull()?.coerceAtLeast(1) ?: 15,
                        totalQuestions = totalQ.toIntOrNull()?.coerceAtLeast(1) ?: 10,
                        marksPerQuestion = 2.0,
                        negativeMarking = negMark.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
                    )
                )
            }) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
fun PaperEditorDialog(
    categories: List<CategoryEntity>,
    onDismiss: () -> Unit,
    onSave: (OldPaperEntity) -> Unit
) {
    val context = LocalContext.current
    var title by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("2082") }
    var subject by remember { mutableStateOf("GK & IQ") }
    var content by remember { mutableStateOf("") }
    var answerKey by remember { mutableStateOf("") }
    var pdfUri by remember { mutableStateOf("") }

    val pdfPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            } catch (_: Exception) {}
            pdfUri = uri.toString()
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Upload Old Question Paper") },
        text = {
            Column(
                modifier = Modifier.heightIn(max = 380.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Paper Title") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = year, onValueChange = { year = it }, label = { Text("Year (BS)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedButton(onClick = { pdfPicker.launch(arrayOf("application/pdf")) }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (pdfUri.isBlank()) "Attach PDF File (Optional)" else "PDF Attached ✓")
                }
                OutlinedTextField(value = content, onValueChange = { content = it }, label = { Text("Paper Summary / Questions") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = answerKey, onValueChange = { answerKey = it }, label = { Text("Answer Key") }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(enabled = title.isNotBlank(), onClick = {
                onSave(
                    OldPaperEntity(
                        categoryId = categories.firstOrNull()?.id ?: "nayab_subba",
                        titleEn = title.trim(),
                        titleNe = title.trim(),
                        year = year.trim().ifBlank { "2082" },
                        subject = subject.trim().ifBlank { "GK" },
                        totalQuestions = 50,
                        pdfUri = pdfUri,
                        paperContent = content.trim().ifBlank { "See attached PDF file for complete paper." },
                        answerKeyText = answerKey.trim().ifBlank { "Refer to official PSC answer key." }
                    )
                )
            }) { Text("Save Paper") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
fun NoteEditorDialog(onDismiss: () -> Unit, onSave: (StudyMaterialEntity) -> Unit) {
    val context = LocalContext.current
    var subject by remember { mutableStateOf("GK") }
    var title by remember { mutableStateOf("") }
    var summary by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    var pdfUri by remember { mutableStateOf("") }

    val pdfPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            } catch (_: Exception) {}
            pdfUri = uri.toString()
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Study Material") },
        text = {
            Column(
                modifier = Modifier.heightIn(max = 380.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = summary, onValueChange = { summary = it }, label = { Text("Short Summary") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = body, onValueChange = { body = it }, label = { Text("Content Body") }, modifier = Modifier.fillMaxWidth())
                OutlinedButton(onClick = { pdfPicker.launch(arrayOf("application/pdf")) }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (pdfUri.isBlank()) "Attach PDF (Optional)" else "PDF Attached ✓")
                }
            }
        },
        confirmButton = {
            Button(enabled = title.isNotBlank(), onClick = {
                onSave(
                    StudyMaterialEntity(
                        subject = subject.trim().ifBlank { "GK" },
                        titleEn = title.trim(),
                        titleNe = title.trim(),
                        summaryEn = summary.trim().ifBlank { "Loksewa revision note" },
                        summaryNe = summary.trim().ifBlank { "लोकसेवा नोट" },
                        contentBody = body.trim().ifBlank { summary.trim() },
                        pdfUri = pdfUri
                    )
                )
            }) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
fun NoticeEditorDialog(onDismiss: () -> Unit, onSave: (NoticeEntity) -> Unit) {
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("EXAM") }
    val today = remember { SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(Date()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Publish Notice") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Notice Title") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = body, onValueChange = { body = it }, label = { Text("Details") }, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("EXAM", "MOCK", "QUESTION", "MATERIAL").forEach { cat ->
                        FilterChip(selected = category == cat, onClick = { category = cat }, label = { Text(cat) })
                    }
                }
            }
        },
        confirmButton = {
            Button(enabled = title.isNotBlank() && body.isNotBlank(), onClick = {
                onSave(
                    NoticeEntity(
                        titleEn = title.trim(),
                        titleNe = title.trim(),
                        bodyEn = body.trim(),
                        bodyNe = body.trim(),
                        category = category,
                        publishedDate = today
                    )
                )
            }) { Text("Publish") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
