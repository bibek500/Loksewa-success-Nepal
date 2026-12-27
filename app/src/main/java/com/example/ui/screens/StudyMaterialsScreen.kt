package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.StudyMaterialEntity
import com.example.ui.components.EmptyStateView
import com.example.ui.components.SubScreenTopBar
import com.example.ui.util.LocalIsNepali
import com.example.ui.util.Subjects
import com.example.ui.util.tr

@Composable
fun StudyMaterialsScreen(
    materials: List<StudyMaterialEntity>,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val isNepali = LocalIsNepali.current
    var search by remember { mutableStateOf("") }
    var selectedSubject by remember { mutableStateOf("All") }
    var readingItem by remember { mutableStateOf<StudyMaterialEntity?>(null) }
    var pendingExport by remember { mutableStateOf<StudyMaterialEntity?>(null) }

    val saveDocLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/plain")
    ) { uri: Uri? ->
        val item = pendingExport
        if (uri != null && item != null) {
            try {
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    val content = "${item.titleEn} / ${item.titleNe}\nSubject: ${item.subject}\n\n${item.contentBody}"
                    out.write(content.toByteArray(Charsets.UTF_8))
                }
                onShowMessage("Saved study note to device.")
            } catch (_: Exception) {
                onShowMessage("Could not save file.")
            }
        }
        pendingExport = null
    }

    val filtered = remember(materials, search, selectedSubject) {
        materials.filter { m ->
            val matchSub = selectedSubject == "All" || m.subject == selectedSubject
            val q = search.trim().lowercase()
            val matchQ = q.isBlank() || m.titleEn.lowercase().contains(q) ||
                m.titleNe.contains(q) || m.subject.lowercase().contains(q) ||
                m.summaryEn.lowercase().contains(q)
            matchSub && matchQ
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenTopBar(
            title = tr("Study Materials", "अध्ययन सामग्री"),
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    placeholder = { Text(tr("Search notes, GK, Constitution...", "नोट, सामान्य ज्ञान, संविधान खोज्नुहोस्...")) },
                    leadingIcon = { Icon(Icons.Rounded.Search, null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(Subjects.all) { sub ->
                        FilterChip(
                            selected = selectedSubject == sub,
                            onClick = { selectedSubject = sub },
                            label = { Text(Subjects.label(sub, isNepali)) }
                        )
                    }
                }
            }
            if (filtered.isEmpty()) {
                item {
                    EmptyStateView(
                        icon = Icons.Outlined.MenuBook,
                        title = tr("No study notes found", "कुनै सामग्री भेटिएन"),
                        subtitle = tr("Try another subject filter.", "अर्को विषय छान्नुहोस्।")
                    )
                }
            } else {
                items(filtered, key = { it.id }) { mat ->
                    Surface(
                        onClick = { readingItem = mat },
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(48.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Rounded.MenuBook, null, tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = Subjects.label(mat.subject, isNepali),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = " • ${mat.readMinutes} min read",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = if (isNepali) mat.titleNe else mat.titleEn,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (isNepali) mat.summaryNe else mat.summaryEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            IconButton(onClick = {
                                pendingExport = mat
                                saveDocLauncher.launch("${mat.subject.lowercase()}_notes.txt")
                            }) {
                                Icon(Icons.Rounded.Download, contentDescription = "Download note")
                            }
                        }
                    }
                }
            }
        }
    }

    readingItem?.let { mat ->
        AlertDialog(
            onDismissRequest = { readingItem = null },
            title = { Text(if (isNepali) mat.titleNe else mat.titleEn) },
            text = {
                Column(
                    modifier = Modifier
                        .heightIn(max = 420.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(mat.contentBody, style = MaterialTheme.typography.bodyMedium)
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (mat.pdfUri.isNotBlank()) {
                        try {
                            val intent = Intent(Intent.ACTION_VIEW).apply {
                                setDataAndType(Uri.parse(mat.pdfUri), "application/pdf")
                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            }
                            context.startActivity(intent)
                        } catch (_: Exception) {
                            onShowMessage("No PDF viewer available.")
                        }
                    } else {
                        pendingExport = mat
                        saveDocLauncher.launch("${mat.subject.lowercase()}_notes.txt")
                    }
                }) {
                    Icon(Icons.Rounded.Download, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (mat.pdfUri.isNotBlank()) tr("Open PDF", "PDF खोल्नुहोस्") else tr("Save Offline", "सेभ गर्नुहोस्"))
                }
            },
            dismissButton = {
                TextButton(onClick = { readingItem = null }) {
                    Text(tr("Close", "बन्द"))
                }
            }
        )
    }
}
