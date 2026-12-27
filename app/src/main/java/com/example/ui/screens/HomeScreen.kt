package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.local.*
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.util.LocalIsNepali
import com.example.ui.util.tr
import com.example.ui.viewmodel.AppScreen
import kotlin.math.roundToInt

@Composable
fun HomeScreen(
    user: UserEntity,
    categories: List<CategoryEntity>,
    questions: List<QuestionEntity>,
    results: List<TestResultEntity>,
    notices: List<NoticeEntity>,
    bookmarkedCount: Int,
    onStartDailyQuiz: () -> Unit,
    onOpenPractice: () -> Unit,
    onOpenCategory: (String) -> Unit,
    onNavigate: (AppScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    val isNepali = LocalIsNepali.current
    val unreadNotices = notices.count { !it.isRead }
    val avgAccuracy = if (results.isEmpty()) 0 else results.map { it.accuracyPercent }.average().roundToInt()
    val targetCat = categories.firstOrNull { it.id == user.selectedExamId }
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_hero_dashboard)
    } else null

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Banner Header
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .height(196.dp)
            ) {
                AsyncImage(
                    model = R.drawable.img_hero_dashboard,
                    contentDescription = "Loksewa dashboard banner",
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    NavyDeep.copy(alpha = 0.92f),
                                    NavyDeep.copy(alpha = 0.62f),
                                    NavyDeep.copy(alpha = 0.25f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = tr("Namaste,", "नमस्ते,"),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                            Text(
                                text = user.fullName,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (targetCat != null) {
                                Spacer(Modifier.height(4.dp))
                                Surface(
                                    color = GoldBright.copy(alpha = 0.22f),
                                    shape = RoundedCornerShape(20.dp),
                                    border = BorderStroke(1.dp, GoldBright.copy(alpha = 0.5f))
                                ) {
                                    Text(
                                        text = if (isNepali) targetCat.nameNe else targetCat.nameEn,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFFEF3C7),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }

                        // Notice Bell
                        IconButton(
                            onClick = { onNavigate(AppScreen.NOTICES) },
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.16f))
                                .testTag("home_notices_button")
                        ) {
                            BadgedBox(
                                badge = {
                                    if (unreadNotices > 0) {
                                        Badge(containerColor = CrimsonError) {
                                            Text(unreadNotices.toString())
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Notifications,
                                    contentDescription = tr("Notices", "सूचनाहरू"),
                                    tint = Color.White
                                )
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = onStartDailyQuiz,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = GoldBright,
                                contentColor = NavyDeep
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("daily_quiz_button")
                        ) {
                            Icon(Icons.Rounded.Bolt, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = tr("Daily Quiz", "दैनिक क्विज"),
                                fontWeight = FontWeight.Bold
                            )
                        }
                        FilledTonalButton(
                            onClick = onOpenPractice,
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = Color.White.copy(alpha = 0.2f),
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("daily_practice_button")
                        ) {
                            Text(tr("Practice", "अभ्यास"))
                        }
                    }
                }
            }
        }

        // KPI Summary 2x2 Grid
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatBadgeCard(
                        label = tr("Total MCQs", "कुल प्रश्नहरू"),
                        value = questions.size.toString(),
                        icon = Icons.Rounded.Quiz,
                        accent = RoyalBlue,
                        modifier = Modifier.weight(1f)
                    )
                    StatBadgeCard(
                        label = tr("Tests Done", "दिएका परीक्षा"),
                        value = results.size.toString(),
                        icon = Icons.Rounded.TaskAlt,
                        accent = EmeraldSuccess,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatBadgeCard(
                        label = tr("Accuracy", "सटीकता"),
                        value = "$avgAccuracy%",
                        icon = Icons.Rounded.TrendingUp,
                        accent = GoldAccent,
                        modifier = Modifier.weight(1f)
                    )
                    StatBadgeCard(
                        label = tr("Bookmarks", "बुकमार्क"),
                        value = bookmarkedCount.toString(),
                        icon = Icons.Rounded.Bookmark,
                        accent = Color(0xFF7C3AED),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Quick Hub Strip: Old Papers, Study Materials, Mock Tests, Notices
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                SectionHeader(title = tr("Quick Preparation", "छिटो तयारी"))
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickHubTile(
                        title = tr("Past Papers", "पुराना प्रश्नपत्र"),
                        icon = Icons.Rounded.HistoryEdu,
                        color = Color(0xFF1D4ED8),
                        onClick = { onNavigate(AppScreen.OLD_PAPERS) },
                        modifier = Modifier.weight(1f).testTag("hub_old_papers")
                    )
                    QuickHubTile(
                        title = tr("Study Notes", "अध्ययन सामग्री"),
                        icon = Icons.Rounded.MenuBook,
                        color = Color(0xFF0D9488),
                        onClick = { onNavigate(AppScreen.STUDY_MATERIALS) },
                        modifier = Modifier.weight(1f).testTag("hub_study_materials")
                    )
                    QuickHubTile(
                        title = tr("Notices", "सूचनाहरू"),
                        icon = Icons.Rounded.Campaign,
                        color = Color(0xFFD97706),
                        badgeCount = unreadNotices,
                        onClick = { onNavigate(AppScreen.NOTICES) },
                        modifier = Modifier.weight(1f).testTag("hub_notices")
                    )
                }
            }
        }

        // Exam Categories Grid
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                SectionHeader(
                    title = tr("Exam Categories", "परीक्षा श्रेणीहरू"),
                    actionLabel = tr("All MCQs", "सबै प्रश्न"),
                    onActionClick = onOpenPractice
                )
                Spacer(Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    categories.chunked(2).forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rowItems.forEach { cat ->
                                val qCount = questions.count { it.categoryId == cat.id }
                                CategoryGridCard(
                                    category = cat,
                                    questionCount = qCount,
                                    isNepali = isNepali,
                                    onClick = { onOpenCategory(cat.id) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (rowItems.size == 1) Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        // Latest Notice Preview
        if (notices.isNotEmpty()) {
            val latest = notices.first()
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SectionHeader(
                        title = tr("Latest Notice", "नवीनतम सूचना"),
                        actionLabel = tr("View All", "सबै हेर्नुहोस्"),
                        onActionClick = { onNavigate(AppScreen.NOTICES) }
                    )
                    Spacer(Modifier.height(8.dp))
                    Surface(
                        onClick = { onNavigate(AppScreen.NOTICES) },
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.primary),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Campaign,
                                    contentDescription = null,
                                    tint = Color.White
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isNepali) latest.titleNe else latest.titleEn,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = if (isNepali) latest.bodyNe else latest.bodyEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.Rounded.ChevronRight, null, tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }

        // Recently Attempted Tests
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                SectionHeader(
                    title = tr("Recent Attempts", "हालका प्रयासहरू"),
                    actionLabel = if (results.isNotEmpty()) tr("Analytics", "विश्लेषण") else null,
                    onActionClick = { onNavigate(AppScreen.RESULTS) }
                )
            }
        }

        if (results.isEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.EmojiEvents,
                            contentDescription = null,
                            tint = GoldAccent,
                            modifier = Modifier.size(34.dp)
                        )
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = tr("Start your first test today", "आजै आफ्नो पहिलो परीक्षा सुरु गर्नुहोस्"),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = tr("Your score history and progress charts will appear here.", "तपाईंको नतिजा र प्रगति यहाँ देखिनेछ।"),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        } else {
            items(results.take(3)) { res ->
                RecentResultRow(
                    result = res,
                    onClick = { onNavigate(AppScreen.RESULTS) },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun QuickHubTile(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    badgeCount: Int = 0,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
        tonalElevation = 1.dp,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BadgedBox(
                badge = {
                    if (badgeCount > 0) {
                        Badge(containerColor = CrimsonError) { Text("$badgeCount") }
                    }
                }
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(color.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = title, tint = color, modifier = Modifier.size(22.dp))
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun CategoryGridCard(
    category: CategoryEntity,
    questionCount: Int,
    isNepali: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = Color(category.colorHex)
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
        tonalElevation = 1.dp,
        modifier = modifier.testTag("cat_${category.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(11.dp))
                        .background(accent.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = categoryIcon(category.iconKey),
                        contentDescription = category.nameEn,
                        tint = accent,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = accent.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = "$questionCount Q",
                        style = MaterialTheme.typography.labelSmall,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = if (isNepali) category.nameNe else category.nameEn,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = if (isNepali) category.descriptionNe else category.descriptionEn,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun RecentResultRow(
    result: TestResultEntity,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val badgeColor = when {
        result.accuracyPercent >= 70 -> EmeraldSuccess
        result.accuracyPercent >= 45 -> GoldAccent
        else -> CrimsonError
    }
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(badgeColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${result.accuracyPercent.roundToInt()}%",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = badgeColor
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = result.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${result.mode} • ${result.correct}/${result.totalQuestions} • ${formatDate(result.createdAt)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(Icons.Rounded.ChevronRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
