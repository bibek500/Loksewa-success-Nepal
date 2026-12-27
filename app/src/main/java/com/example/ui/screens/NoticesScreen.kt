package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.NoticeEntity
import com.example.ui.components.EmptyStateView
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.*
import com.example.ui.util.LocalIsNepali
import com.example.ui.util.tr

@Composable
fun NoticesScreen(
    notices: List<NoticeEntity>,
    onMarkRead: (Long) -> Unit,
    onMarkAllRead: () -> Unit,
    onBack: () -> Unit
) {
    val isNepali = LocalIsNepali.current
    var filterCat by remember { mutableStateOf("ALL") }
    val cats = listOf("ALL", "EXAM", "MOCK", "QUESTION", "MATERIAL", "GENERAL")
    val filtered = remember(notices, filterCat) {
        if (filterCat == "ALL") notices else notices.filter { it.category == filterCat }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenTopBar(
            title = tr("Notices & Alerts", "सूचना तथा अलर्ट"),
            onBack = onBack,
            actions = {
                TextButton(onClick = onMarkAllRead) {
                    Text(tr("Read All", "सबै पढियो"))
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(cats) { cat ->
                        FilterChip(
                            selected = filterCat == cat,
                            onClick = { filterCat = cat },
                            label = { Text(cat) }
                        )
                    }
                }
            }

            if (filtered.isEmpty()) {
                item {
                    EmptyStateView(
                        icon = Icons.Outlined.NotificationsNone,
                        title = tr("No notices here", "कुनै सूचना छैन"),
                        subtitle = tr("Stay tuned for Loksewa updates and mock alerts.", "नयाँ अपडेट यहाँ देखिनेछ।")
                    )
                }
            } else {
                items(filtered, key = { it.id }) { notice ->
                    val accent = when (notice.category) {
                        "MOCK" -> RoyalBlue
                        "QUESTION" -> EmeraldSuccess
                        "MATERIAL" -> Color(0xFF7C3AED)
                        "EXAM" -> CrimsonError
                        else -> GoldAccent
                    }
                    Surface(
                        onClick = { if (!notice.isRead) onMarkRead(notice.id) },
                        shape = RoundedCornerShape(16.dp),
                        color = if (!notice.isRead) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f) else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, if (!notice.isRead) accent.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(accent.copy(alpha = 0.14f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Rounded.Campaign, null, tint = accent, modifier = Modifier.size(20.dp))
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = notice.category,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = accent
                                    )
                                    Text(
                                        text = " • ${notice.publishedDate}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(Modifier.weight(1f))
                                    if (!notice.isRead) {
                                        Box(
                                            modifier = Modifier
                                                .size(8.dp)
                                                .clip(CircleShape)
                                                .background(CrimsonError)
                                        )
                                    }
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = if (isNepali) notice.titleNe else notice.titleEn,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = if (isNepali) notice.bodyNe else notice.bodyEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
