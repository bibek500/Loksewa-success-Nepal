package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.CategoryEntity
import com.example.data.local.OldPaperEntity
import com.example.ui.components.EmptyStateView
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.GoldAccent
import com.example.ui.util.LocalIsNepali
import com.example.ui.util.tr

@Composable
fun OldPapersScreen(
    categories: List<CategoryEntity>,
    papers: List<OldPaperEntity>,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val isNepali = LocalIsNepali.current
    var search by remember { mutableStateOf("") }
    var selectedYear by remember { mutableStateOf("All") }
    var selectedPaper by remember { mutableStateOf<OldPaperEntity?>(null) }

    val years = remember(papers) { listOf("All") + papers.map { it.year }.distinct().sortedDescending() }
    val filtered = remember(papers, search, selectedYear) {
        papers.filter { p ->
            val matchYear = selectedYear == "All" || p.year == selectedYear
            val q = search.trim().lowercase()
            val matchQ = q.isBlank() || p.titleEn.lowercase().contains(q) ||
                p.titleNe.contains(q) || p.subject.lowercase().contains(q) || p.paperContent.lowercase().contains(q)
            matchYear && matchQ
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenTopBar(
            title = tr("Old Question Papers", "पुराना प्रश्नपत्रहरू"),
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
                    placeholder = { Text(tr("Search year, exam, or keywords...", "वर्ष, परीक्षा वा शब्द खोज्नुहोस्...")) },
                    leadingIcon = { Icon(Icons.Rounded.Search, null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(years) { yr ->
                        FilterChip(
                            selected = selectedYear == yr,
                            onClick = { selectedYear = yr },
                            label = { Text(if (yr == "All") tr("All Years", "सबै वर्ष") else "$yr BS") }
                        )
                    }
                }
            }
            if (filtered.isEmpty()) {
                item {
                    EmptyStateView(
                        icon = Icons.Outlined.Description,
                        title = tr("No papers found", "प्रश्नपत्र भेटिएन"),
                        subtitle = tr("Try a different year or search query.", "अर्को वर्ष छान्नुहोस्।")
                    )
                }
            } else {
                items(filtered, key = { it.id }) { paper ->
                    val cat = categories.firstOrNull { it.id == paper.categoryId }
                    Surface(
                        onClick = { selectedPaper = paper },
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
                                    Icon(
                                        Icons.Rounded.PictureAsPdf,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isNepali) paper.titleNe else paper.titleEn,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${paper.year} BS • ${paper.subject} • ${paper.totalQuestions} Q",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (cat != null) {
                                    Text(
                                        text = if (isNepali) cat.nameNe else cat.nameEn,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                            Icon(Icons.Rounded.ChevronRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }

    selectedPaper?.let { paper ->
        AlertDialog(
            onDismissRequest = { selectedPaper = null },
            title = { Text(if (isNepali) paper.titleNe else paper.titleEn) },
            text = {
                Column(
                    modifier = Modifier
                        .heightIn(max = 420.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = paper.paperContent,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.Key, null, tint = GoldAccent, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(tr("Answer Key", "उत्तरकुञ्जिका"), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            }
                            Spacer(Modifier.height(4.dp))
                            Text(paper.answerKeyText, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            },
            confirmButton = {
                if (paper.pdfUri.isNotBlank()) {
                    Button(onClick = {
                        try {
                            val intent = Intent(Intent.ACTION_VIEW).apply {
                                setDataAndType(Uri.parse(paper.pdfUri), "application/pdf")
                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            }
                            context.startActivity(intent)
                        } catch (_: Exception) {
                            onShowMessage("No PDF viewer installed or file unavailable.")
                        }
                    }) {
                        Text(tr("Open PDF", "PDF खोल्नुहोस्"))
                    }
                } else {
                    Button(onClick = { selectedPaper = null }) {
                        Text(tr("Done", "ठीक छ"))
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedPaper = null }) {
                    Text(tr("Close", "बन्द"))
                }
            }
        )
    }
}
