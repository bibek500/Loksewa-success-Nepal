package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.local.CategoryEntity
import com.example.data.local.TestResultEntity
import com.example.data.local.UserEntity
import com.example.ui.components.StatBadgeCard
import com.example.ui.theme.*
import com.example.ui.util.LocalIsNepali
import com.example.ui.util.tr
import com.example.ui.viewmodel.AppScreen
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    user: UserEntity,
    categories: List<CategoryEntity>,
    results: List<TestResultEntity>,
    onUpdateProfile: (String, String, String) -> Unit,
    onUpdatePhoto: (String) -> Unit,
    onNavigate: (AppScreen) -> Unit,
    onLogout: () -> Unit
) {
    val context = LocalContext.current
    val isNepali = LocalIsNepali.current
    var showEditDialog by remember { mutableStateOf(false) }

    // Zero-permission Android Photo Picker
    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: Exception) {
                // Non-persistable URI still works for session display
            }
            onUpdatePhoto(uri.toString())
        }
    }

    val targetCat = categories.firstOrNull { it.id == user.selectedExamId }
    val totalAttempted = results.sumOf { it.attempted }
    val avgAccuracy = if (results.isEmpty()) 0 else results.map { it.accuracyPercent }.average().roundToInt()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Profile Header Card
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = NavyDeep,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(contentAlignment = Alignment.BottomEnd) {
                        if (user.photoUri.isNotBlank()) {
                            AsyncImage(
                                model = user.photoUri,
                                contentDescription = "Profile Photo",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(88.dp)
                                    .clip(CircleShape)
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .size(88.dp)
                                    .clip(CircleShape)
                                    .background(RoyalBlue),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = user.fullName.take(2).uppercase(),
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                        SmallFloatingActionButton(
                            onClick = {
                                photoPicker.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            },
                            containerColor = GoldBright,
                            contentColor = NavyDeep,
                            shape = CircleShape,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(Icons.Rounded.CameraAlt, contentDescription = "Change Photo", modifier = Modifier.size(16.dp))
                        }
                    }

                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = user.fullName,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = user.email,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    if (user.phone.isNotBlank()) {
                        Text(
                            text = user.phone,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.72f)
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (targetCat != null) {
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = Color.White.copy(alpha = 0.16f)
                            ) {
                                Text(
                                    text = if (isNepali) targetCat.nameNe else targetCat.nameEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                )
                            }
                        }
                        if (user.isAdmin) {
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = GoldBright
                            ) {
                                Text(
                                    text = "ADMIN",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = NavyDeep,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = { showEditDialog = true },
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.5f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                    ) {
                        Icon(Icons.Rounded.Edit, null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(tr("Edit Profile", "प्रोफाइल सम्पादन"))
                    }
                }
            }
        }

        // Prep Stats
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatBadgeCard(
                    label = tr("Tests Completed", "पूरा परीक्षा"),
                    value = "${results.size}",
                    icon = Icons.Rounded.TaskAlt,
                    accent = EmeraldSuccess,
                    modifier = Modifier.weight(1f)
                )
                StatBadgeCard(
                    label = tr("Qs Attempted", "हल गरेका प्रश्न"),
                    value = "$totalAttempted",
                    icon = Icons.Rounded.Quiz,
                    accent = RoyalBlue,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(tr("Preparation Progress", "तयारी प्रगति"), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("$avgAccuracy%", style = MaterialTheme.typography.labelLarge, color = RoyalBlue, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { avgAccuracy / 100f },
                        modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp))
                    )
                }
            }
        }

        // Admin Panel Entry (only visible to admins!)
        if (user.isAdmin) {
            item {
                Surface(
                    onClick = { onNavigate(AppScreen.ADMIN) },
                    shape = RoundedCornerShape(16.dp),
                    color = GoldSoft,
                    border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth().testTag("open_admin_panel_btn")
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.AdminPanelSettings, null, tint = GoldAccent, modifier = Modifier.size(28.dp))
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = tr("Admin Dashboard", "एडमिन ड्यासबोर्ड"),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = NavyDeep
                            )
                            Text(
                                text = tr("Manage MCQs, mock tests, papers, notes, notices & students", "प्रश्न, परीक्षा, नोट र विद्यार्थी व्यवस्थापन"),
                                style = MaterialTheme.typography.bodySmall,
                                color = NavyDeep.copy(alpha = 0.78f)
                            )
                        }
                        Icon(Icons.Rounded.ChevronRight, null, tint = NavyDeep)
                    }
                }
            }
        }

        // Menu Items
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                ProfileMenuRow(
                    icon = Icons.Outlined.HistoryEdu,
                    title = tr("Old Question Papers", "पुराना प्रश्नपत्रहरू"),
                    onClick = { onNavigate(AppScreen.OLD_PAPERS) }
                )
                ProfileMenuRow(
                    icon = Icons.Outlined.MenuBook,
                    title = tr("Study Materials", "अध्ययन सामग्री"),
                    onClick = { onNavigate(AppScreen.STUDY_MATERIALS) }
                )
                ProfileMenuRow(
                    icon = Icons.Outlined.Notifications,
                    title = tr("Notices & Reminders", "सूचना र रिमाइन्डर"),
                    onClick = { onNavigate(AppScreen.NOTICES) }
                )
                ProfileMenuRow(
                    icon = Icons.Outlined.Settings,
                    title = tr("Settings", "सेटिङहरू"),
                    onClick = { onNavigate(AppScreen.SETTINGS) },
                    modifier = Modifier.testTag("open_settings_btn")
                )
                ProfileMenuRow(
                    icon = Icons.Rounded.Logout,
                    title = tr("Logout", "लगआउट"),
                    tint = CrimsonError,
                    onClick = onLogout
                )
            }
        }
    }

    if (showEditDialog) {
        var name by remember { mutableStateOf(user.fullName) }
        var phone by remember { mutableStateOf(user.phone) }
        var examId by remember { mutableStateOf(user.selectedExamId) }
        var expanded by remember { mutableStateOf(false) }

        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text(tr("Edit Profile", "प्रोफाइल सम्पादन")) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text(tr("Full Name", "पूरा नाम")) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text(tr("Phone Number", "फोन नम्बर")) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {
                        val selected = categories.firstOrNull { it.id == examId }
                        OutlinedTextField(
                            value = if (isNepali) selected?.nameNe ?: "" else selected?.nameEn ?: "",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text(tr("Target Examination", "लक्षित परीक्षा")) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                            modifier = Modifier.menuAnchor().fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            categories.forEach { cat ->
                                DropdownMenuItem(
                                    text = { Text(if (isNepali) cat.nameNe else cat.nameEn) },
                                    onClick = { examId = cat.id; expanded = false }
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    onUpdateProfile(name, phone, examId)
                    showEditDialog = false
                }) {
                    Text(tr("Save", "सेभ गर्नुहोस्"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text(tr("Cancel", "रद्द"))
                }
            }
        )
    }
}

@Composable
private fun ProfileMenuRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    tint: Color = MaterialTheme.colorScheme.onSurface,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, null, tint = tint)
            Spacer(Modifier.width(12.dp))
            Text(title, style = MaterialTheme.typography.bodyLarge, color = tint, modifier = Modifier.weight(1f))
            Icon(Icons.Rounded.ChevronRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
