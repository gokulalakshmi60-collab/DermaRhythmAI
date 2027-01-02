package com.example.dermarhythmai.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Mood
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.dermarhythmai.data.model.NotificationPreferences
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.ReminderScheduler

/**
 * Screen 29 — Notifications Screen with reminder toggles, permission request, and AlarmManager scheduling.
 */
@Composable
fun NotificationsScreen(
    currentPrefs: NotificationPreferences,
    onBackClick: () -> Unit,
    onSavePreferences: (NotificationPreferences) -> Unit
) {
    val context = LocalContext.current
    var skinCheckEnabled by remember(currentPrefs) { mutableStateOf(currentPrefs.dailySkinCheckEnabled) }
    var diaryEnabled by remember(currentPrefs) { mutableStateOf(currentPrefs.diaryReminderEnabled) }
    var nightEnabled by remember(currentPrefs) { mutableStateOf(currentPrefs.nightRoutineEnabled) }
    var statusMessage by remember { mutableStateOf<String?>(null) }

    val applySchedules: (NotificationPreferences) -> Unit = { prefs ->
        if (prefs.dailySkinCheckEnabled) {
            ReminderScheduler.scheduleDailyReminder(context, 2001, 9, 30, "Skin Check Reminder", "Take a gentle skin check-in photo in natural light.")
        } else {
            ReminderScheduler.cancelReminder(context, 2001)
        }
        if (prefs.diaryReminderEnabled) {
            ReminderScheduler.scheduleDailyReminder(context, 2002, 20, 30, "Diary Reminder", "Write a brief reflection in your DermaRhythm diary.")
        } else {
            ReminderScheduler.cancelReminder(context, 2002)
        }
        if (prefs.nightRoutineEnabled) {
            ReminderScheduler.scheduleDailyReminder(context, 2003, 21, 45, "Night Routine", "Wind down with your gentle PM skincare routine.")
        } else {
            ReminderScheduler.cancelReminder(context, 2003)
        }
    }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        val updated = currentPrefs.copy(
            dailySkinCheckEnabled = skinCheckEnabled,
            diaryReminderEnabled = diaryEnabled,
            nightRoutineEnabled = nightEnabled
        )
        onSavePreferences(updated)
        if (granted) {
            applySchedules(updated)
            statusMessage = "Reminder preferences saved & scheduled."
        } else {
            statusMessage = "Preferences saved. Enable notification permission in Settings to receive alerts."
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        DermaRhythmTopBar(
            title = "Notifications",
            subtitle = "Gentle daily reminders",
            onBackClick = onBackClick
        )

        Spacer(modifier = Modifier.height(10.dp))

        NotificationItemCard(Icons.Rounded.WbSunny, "Morning Routine", currentPrefs.morningRoutineTime)
        Spacer(modifier = Modifier.height(10.dp))
        NotificationItemCard(Icons.Rounded.CameraAlt, "Skin Check Reminder", currentPrefs.skinCheckTime)
        Spacer(modifier = Modifier.height(10.dp))
        NotificationItemCard(Icons.Rounded.Mood, "Mood Check-In", currentPrefs.moodCheckInTime)

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Reminder Preferences",
            style = MaterialTheme.typography.titleLarge,
            color = DarkPurple
        )
        Spacer(modifier = Modifier.height(10.dp))

        LavenderSurfaceCard(containerColor = LavenderMist) {
            ReminderToggleRow("Daily Skin Check", skinCheckEnabled) { skinCheckEnabled = it; statusMessage = null }
            Spacer(modifier = Modifier.height(8.dp))
            ReminderToggleRow("Diary Reminder", diaryEnabled) { diaryEnabled = it; statusMessage = null }
            Spacer(modifier = Modifier.height(8.dp))
            ReminderToggleRow("Night Routine", nightEnabled) { nightEnabled = it; statusMessage = null }
        }

        if (statusMessage != null) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = statusMessage.orEmpty(),
                style = MaterialTheme.typography.labelMedium,
                color = PrimaryPurple
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        PrimaryLavenderButton(
            text = "Save Preferences",
            onClick = {
                val updated = currentPrefs.copy(
                    dailySkinCheckEnabled = skinCheckEnabled,
                    diaryReminderEnabled = diaryEnabled,
                    nightRoutineEnabled = nightEnabled
                )
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                    ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED
                ) {
                    notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                } else {
                    onSavePreferences(updated)
                    applySchedules(updated)
                    statusMessage = "Reminder preferences saved & scheduled."
                }
            }
        )
        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun NotificationItemCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    timeLabel: String
) {
    LavenderSurfaceCard(containerColor = LavenderCard) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = PrimaryPurple)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkPurple
                )
                Text(
                    text = "Scheduled for $timeLabel",
                    style = MaterialTheme.typography.labelMedium,
                    color = MutedPurple
                )
            }
        }
    }
}

@Composable
private fun ReminderToggleRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = DarkPurple
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = PureWhite,
                checkedTrackColor = PrimaryPurple,
                uncheckedThumbColor = DarkPurple,
                uncheckedTrackColor = LavenderCard
            )
        )
    }
}
