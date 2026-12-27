package com.example.ui.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.prefs.AppPrefsState
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.CrimsonError
import com.example.ui.util.tr

@Composable
fun SettingsScreen(
    prefs: AppPrefsState,
    onSetDarkMode: (Boolean) -> Unit,
    onSetLanguageNepali: (Boolean) -> Unit,
    onSetNotifQuestions: (Boolean) -> Unit,
    onSetNotifMocks: (Boolean) -> Unit,
    onSetNotifMaterials: (Boolean) -> Unit,
    onSetNotifNotices: (Boolean) -> Unit,
    onSetDailyReminder: (Boolean) -> Unit,
    onSetReminderTime: (String) -> Unit,
    onChangePassword: (String, String, (Result<Unit>) -> Unit) -> Unit,
    onLogout: () -> Unit,
    onDeleteAccount: () -> Unit,
    onBack: () -> Unit
) {
    var showChangePw by remember { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }
    var infoDialog by remember { mutableStateOf<Pair<String, String>?>(null) }

    val notifPermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        onSetDailyReminder(granted)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenTopBar(
            title = tr("Settings", "सेटिङहरू"),
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SettingsSectionCard(title = tr("Appearance & Language", "रुपरङ्ग र भाषा")) {
                    SettingsSwitchRow(
                        icon = Icons.Outlined.DarkMode,
                        title = tr("Dark Mode", "डार्क मोड"),
                        checked = prefs.darkMode,
                        onCheckedChange = onSetDarkMode
                    )
                    HorizontalDivider()
                    SettingsSwitchRow(
                        icon = Icons.Rounded.Translate,
                        title = tr("Nepali Language (नेपाली)", "नेपाली भाषा सक्रिय"),
                        checked = prefs.isNepali,
                        onCheckedChange = onSetLanguageNepali
                    )
                }
            }

            item {
                SettingsSectionCard(title = tr("Notifications & Reminders", "सूचना र दैनिक रिमाइन्डर")) {
                    SettingsSwitchRow(
                        icon = Icons.Outlined.Quiz,
                        title = tr("New Question Alerts", "नयाँ प्रश्न अलर्ट"),
                        checked = prefs.notifQuestions,
                        onCheckedChange = onSetNotifQuestions
                    )
                    HorizontalDivider()
                    SettingsSwitchRow(
                        icon = Icons.Outlined.Timer,
                        title = tr("Mock Test Alerts", "नमुना परीक्षा अलर्ट"),
                        checked = prefs.notifMocks,
                        onCheckedChange = onSetNotifMocks
                    )
                    HorizontalDivider()
                    SettingsSwitchRow(
                        icon = Icons.Outlined.MenuBook,
                        title = tr("Study Material Alerts", "अध्ययन सामग्री अलर्ट"),
                        checked = prefs.notifMaterials,
                        onCheckedChange = onSetNotifMaterials
                    )
                    HorizontalDivider()
                    SettingsSwitchRow(
                        icon = Icons.Outlined.Campaign,
                        title = tr("Important Loksewa Notices", "महत्वपूर्ण लोकसेवा सूचना"),
                        checked = prefs.notifNotices,
                        onCheckedChange = onSetNotifNotices
                    )
                    HorizontalDivider()
                    SettingsSwitchRow(
                        icon = Icons.Outlined.Alarm,
                        title = tr("Daily Study Reminder (${prefs.reminderTime})", "दैनिक अध्ययन रिमाइन्डर (${prefs.reminderTime})"),
                        checked = prefs.dailyReminderEnabled,
                        onCheckedChange = { enable ->
                            if (enable && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                notifPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                            } else {
                                onSetDailyReminder(enable)
                            }
                        }
                    )
                    if (prefs.dailyReminderEnabled) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf("06:00 AM", "07:00 AM", "08:00 PM").forEach { t ->
                                FilterChip(
                                    selected = prefs.reminderTime == t,
                                    onClick = { onSetReminderTime(t) },
                                    label = { Text(t) }
                                )
                            }
                        }
                    }
                }
            }

            item {
                SettingsSectionCard(title = tr("Security & Account", "सुरक्षा र खाता")) {
                    SettingsActionRow(
                        icon = Icons.Outlined.LockReset,
                        title = tr("Change Password", "पासवर्ड परिवर्तन"),
                        onClick = { showChangePw = true }
                    )
                    HorizontalDivider()
                    SettingsActionRow(
                        icon = Icons.Rounded.Logout,
                        title = tr("Logout", "लगआउट"),
                        onClick = onLogout
                    )
                    HorizontalDivider()
                    SettingsActionRow(
                        icon = Icons.Outlined.DeleteForever,
                        title = tr("Delete Account", "खाता मेटाउनुहोस्"),
                        tint = CrimsonError,
                        onClick = { showDeleteConfirm = true }
                    )
                }
            }

            item {
                val privacyTitle = tr("Privacy Policy", "गोपनीयता नीति")
                val termsTitle = tr("Terms & Conditions", "नियम र सर्तहरू")
                val aboutTitle = tr("About Loksewa Success Nepal", "लोकसेवा सक्सेस नेपाल बारे")
                SettingsSectionCard(title = tr("Information & Help", "जानकारी र सहयोग")) {
                    SettingsActionRow(
                        icon = Icons.Outlined.PrivacyTip,
                        title = privacyTitle,
                        onClick = {
                            infoDialog = privacyTitle to
                                "Loksewa Success Nepal operates in secure On-Device Local Mode (Room SQLite). Your profile, passwords (salted SHA-256 hashed), bookmarks, and test results remain strictly on your device and are never sold or shared with third parties."
                        }
                    )
                    HorizontalDivider()
                    SettingsActionRow(
                        icon = Icons.Outlined.Gavel,
                        title = termsTitle,
                        onClick = {
                            infoDialog = termsTitle to
                                "This educational app is designed solely to help candidates prepare for Nepal Public Service Commission (Lok Sewa Aayog) examinations. It is not officially affiliated with any government agency. Always verify official exam notices from psc.gov.np."
                        }
                    )
                    HorizontalDivider()
                    SettingsActionRow(
                        icon = Icons.Outlined.Info,
                        title = tr("About App & Setup Info", "एपको बारेमा"),
                        onClick = {
                            infoDialog = aboutTitle to
                                "Version 1.0 • Native Android (Kotlin + Jetpack Compose + Material 3).\n\nData Layer: Room Database + DataStore Preferences (Offline-Ready).\n\nCloud Sync Note: Firebase setup was skipped during generation. You can enable Firebase Auth (Google Sign-In) and Cloud Firestore anytime to sync MCQs, mock tests, and profiles across devices."
                        }
                    )
                }
            }
        }
    }

    if (showChangePw) {
        var oldPw by remember { mutableStateOf("") }
        var newPw by remember { mutableStateOf("") }
        var err by remember { mutableStateOf<String?>(null) }
        AlertDialog(
            onDismissRequest = { showChangePw = false },
            title = { Text(tr("Change Password", "पासवर्ड परिवर्तन")) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = oldPw,
                        onValueChange = { oldPw = it; err = null },
                        label = { Text(tr("Current Password", "हालको पासवर्ड")) },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newPw,
                        onValueChange = { newPw = it; err = null },
                        label = { Text(tr("New Password (6+ chars)", "नयाँ पासवर्ड")) },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (err != null) {
                        Text(err!!, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    onChangePassword(oldPw, newPw) { res ->
                        res.onSuccess { showChangePw = false }.onFailure { err = it.message }
                    }
                }) {
                    Text(tr("Update", "अपडेट"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showChangePw = false }) {
                    Text(tr("Cancel", "रद्द"))
                }
            }
        )
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text(tr("Delete Account?", "खाता मेटाउने हो?")) },
            text = { Text(tr("This will permanently remove your profile, bookmarks, and test history from this device.", "यसले तपाईंको प्रोफाइल र सबै नतिजा सदाका लागि मेटाउनेछ।")) },
            confirmButton = {
                Button(
                    onClick = { showDeleteConfirm = false; onDeleteAccount() },
                    colors = ButtonDefaults.buttonColors(containerColor = CrimsonError)
                ) {
                    Text(tr("Delete", "मेटाउनुहोस्"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) {
                    Text(tr("Cancel", "रद्द"))
                }
            }
        )
    }

    infoDialog?.let { (title, body) ->
        AlertDialog(
            onDismissRequest = { infoDialog = null },
            title = { Text(title) },
            text = { Text(body, style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                Button(onClick = { infoDialog = null }) {
                    Text(tr("OK", "ठीक छ"))
                }
            }
        )
    }
}

@Composable
private fun SettingsSectionCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp), content = content)
        }
    }
}

@Composable
private fun SettingsSwitchRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.width(12.dp))
        Text(title, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun SettingsActionRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    tint: Color = MaterialTheme.colorScheme.onSurface,
    onClick: () -> Unit
) {
    Surface(onClick = onClick, color = Color.Transparent, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, null, tint = tint)
            Spacer(Modifier.width(12.dp))
            Text(title, style = MaterialTheme.typography.bodyMedium, color = tint, modifier = Modifier.weight(1f))
            Icon(Icons.Rounded.ChevronRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
