package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.TestResultEntity
import com.example.ui.components.EmptyStateView
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatBadgeCard
import com.example.ui.components.formatDate
import com.example.ui.theme.*
import com.example.ui.util.LocalIsNepali
import com.example.ui.util.Subjects
import com.example.ui.util.tr
import kotlin.math.roundToInt

@Composable
fun ResultsScreen(
    results: List<TestResultEntity>,
    onStartPractice: () -> Unit
) {
    val isNepali = LocalIsNepali.current
    var selectedDetail by remember { mutableStateOf<TestResultEntity?>(null) }

    val totalTests = results.size
    val totalAttempted = results.sumOf { it.attempted }
    val totalCorrect = results.sumOf { it.correct }
    val totalWrong = results.sumOf { it.wrong }
    val bestScore = results.maxOfOrNull { it.accuracyPercent }?.roundToInt() ?: 0
    val avgAccuracy = if (totalAttempted == 0) 0 else ((totalCorrect.toDouble() / totalAttempted) * 100.0).roundToInt()

    // Compute real subject-wise performance
    val subjectStats = remember(results) {
        val map = mutableMapOf<String, Pair<Int, Int>>()
        results.forEach { res ->
            res.subjectBreakdown.split(";").forEach { entry ->
                val parts = entry.split(":")
                if (parts.size == 2) {
                    val sub = parts[0]
                    val counts = parts[1].split("/")
                    if (counts.size == 2) {
                        val c = counts[0].toIntOrNull() ?: 0
                        val t = counts[1].toIntOrNull() ?: 0
                        val prev = map[sub] ?: (0 to 0)
                        map[sub] = (prev.first + c) to (prev.second + t)
                    }
                }
            }
        }
        map.entries.sortedByDescending { it.value.second }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = tr("Results & Performance", "नतिजा र प्रगति विश्लेषण"),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = tr(
                    "Track your accuracy, personal bests, and subject strengths",
                    "सटीकता, उत्कृष्ट स्कोर र विषयगत क्षमता ट्र्याक गर्नुहोस्"
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        if (results.isEmpty()) {
            item {
                EmptyStateView(
                    icon = Icons.Outlined.Analytics,
                    title = tr("No test results yet", "कुनै नतिजा छैन"),
                    subtitle = tr(
                        "Complete a Practice Quiz or Mock Exam to unlock detailed analytics and progress charts.",
                        "विस्तृत विश्लेषण हेर्न अभ्यास क्विज वा नमुना परीक्षा दिनुहोस्।"
                    ),
                    actionLabel = tr("Start Practice", "अभ्यास सुरु गर्नुहोस्"),
                    onAction = onStartPractice
                )
            }
        } else {
            // 2x2 Summary KPIs
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatBadgeCard(
                            label = tr("Personal Best", "उत्कृष्ट स्कोर"),
                            value = "$bestScore%",
                            icon = Icons.Rounded.EmojiEvents,
                            accent = GoldAccent,
                            modifier = Modifier.weight(1f)
                        )
                        StatBadgeCard(
                            label = tr("Avg Accuracy", "औसत सटीकता"),
                            value = "$avgAccuracy%",
                            icon = Icons.Rounded.TrendingUp,
                            accent = EmeraldSuccess,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatBadgeCard(
                            label = tr("Attempted", "हल गरेका प्रश्न"),
                            value = "$totalAttempted",
                            icon = Icons.Rounded.EditNote,
                            accent = RoyalBlue,
                            modifier = Modifier.weight(1f)
                        )
                        StatBadgeCard(
                            label = tr("Correct / Wrong", "सही / गलत"),
                            value = "$totalCorrect / $totalWrong",
                            icon = Icons.Rounded.FactCheck,
                            accent = NavyDeep,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Progress Trend Chart
            item {
                val points = results.take(10).reversed().map { it.accuracyPercent.toFloat() }
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        SectionHeader(title = tr("Accuracy Trend (Recent Tests)", "प्रगति ग्राफ"))
                        Spacer(Modifier.height(12.dp))
                        AccuracyLineChart(
                            values = if (points.size == 1) listOf(points.first(), points.first()) else points,
                            lineColor = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.fillMaxWidth().height(150.dp)
                        )
                    }
                }
            }

            // Subject-wise Performance
            if (subjectStats.isNotEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            SectionHeader(title = tr("Subject-wise Performance", "विषयगत प्रदर्शन"))
                            subjectStats.forEach { (subject, pair) ->
                                val ratio = if (pair.second == 0) 0f else pair.first.toFloat() / pair.second.toFloat()
                                val pct = (ratio * 100).roundToInt()
                                val barColor = when {
                                    pct >= 70 -> EmeraldSuccess
                                    pct >= 45 -> GoldAccent
                                    else -> CrimsonError
                                }
                                Column {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = Subjects.label(subject, isNepali),
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Text(
                                            text = "${pair.first}/${pair.second} ($pct%)",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = barColor
                                        )
                                    }
                                    Spacer(Modifier.height(4.dp))
                                    LinearProgressIndicator(
                                        progress = { ratio },
                                        color = barColor,
                                        trackColor = MaterialTheme.colorScheme.surfaceContainer,
                                        modifier = Modifier.fillMaxWidth().height(8.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // History Header
            item {
                SectionHeader(title = "${tr("Test History", "परीक्षा इतिहास")} ($totalTests)")
            }

            items(results, key = { it.id }) { res ->
                RecentResultRow(result = res, onClick = { selectedDetail = res })
            }
        }
    }

    selectedDetail?.let { res ->
        AlertDialog(
            onDismissRequest = { selectedDetail = null },
            title = { Text(res.title) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    DetailLine(tr("Mode", "प्रकार"), res.mode)
                    DetailLine(tr("Date", "मिति"), formatDate(res.createdAt))
                    DetailLine(tr("Marks", "प्राप्ताङ्क"), "${res.marksObtained} / ${res.totalMarks}")
                    DetailLine(tr("Attempted", "हल गरेको"), "${res.attempted} / ${res.totalQuestions}")
                    DetailLine(tr("Correct", "सही"), "${res.correct}")
                    DetailLine(tr("Wrong", "गलत"), "${res.wrong}")
                    DetailLine(tr("Skipped", "छुटेको"), "${res.skipped}")
                    DetailLine(tr("Accuracy", "सटीकता"), "${res.accuracyPercent}%")
                    DetailLine(tr("Time Spent", "समय"), "${res.durationSeconds} sec")
                }
            },
            confirmButton = {
                Button(onClick = { selectedDetail = null }) {
                    Text(tr("Close", "बन्द"))
                }
            }
        )
    }
}

@Composable
private fun DetailLine(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun AccuracyLineChart(
    values: List<Float>,
    lineColor: Color,
    modifier: Modifier = Modifier
) {
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val pad = 16.dp.toPx()
        val chartW = (w - pad * 2).coerceAtLeast(1f)
        val chartH = (h - pad * 2).coerceAtLeast(1f)

        // Horizontal grid lines (0%, 50%, 100%)
        listOf(0f, 0.5f, 1f).forEach { frac ->
            val y = pad + chartH * (1f - frac)
            drawLine(gridColor, Offset(pad, y), Offset(w - pad, y), strokeWidth = 1.dp.toPx())
        }

        if (values.isEmpty()) return@Canvas
        val stepX = if (values.size > 1) chartW / (values.size - 1) else chartW
        val pts = values.mapIndexed { idx, v ->
            val x = pad + idx * stepX
            val y = pad + chartH * (1f - (v.coerceIn(0f, 100f) / 100f))
            Offset(x, y)
        }

        val fillPath = Path().apply {
            moveTo(pts.first().x, pad + chartH)
            pts.forEach { lineTo(it.x, it.y) }
            lineTo(pts.last().x, pad + chartH)
            close()
        }
        drawPath(
            path = fillPath,
            brush = Brush.verticalGradient(
                colors = listOf(lineColor.copy(alpha = 0.25f), Color.Transparent),
                startY = pad,
                endY = pad + chartH
            )
        )

        val linePath = Path().apply {
            moveTo(pts.first().x, pts.first().y)
            pts.drop(1).forEach { lineTo(it.x, it.y) }
        }
        drawPath(linePath, color = lineColor, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))

        pts.forEach { pt ->
            drawCircle(color = Color.White, radius = 6.dp.toPx(), center = pt)
            drawCircle(color = lineColor, radius = 4.dp.toPx(), center = pt)
        }
    }
}
