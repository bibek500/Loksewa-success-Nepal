package com.example.ui.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf

val LocalIsNepali = compositionLocalOf { false }

@Composable
fun tr(en: String, ne: String): String = if (LocalIsNepali.current) ne else en

object Subjects {
    val all = listOf(
        "All",
        "GK",
        "Constitution",
        "IQ",
        "Computer",
        "Banking",
        "Nepali",
        "English",
        "Math",
        "Current Affairs"
    )

    fun label(subject: String, isNepali: Boolean): String {
        if (!isNepali) return subject
        return when (subject) {
            "All" -> "सबै"
            "GK" -> "सामान्य ज्ञान"
            "Constitution" -> "संविधान"
            "IQ" -> "आइक्यु"
            "Computer" -> "कम्प्युटर"
            "Banking" -> "बैंकिङ"
            "Nepali" -> "नेपाली"
            "English" -> "अंग्रेजी"
            "Math" -> "गणित"
            "Current Affairs" -> "समसामयिक"
            else -> subject
        }
    }
}
