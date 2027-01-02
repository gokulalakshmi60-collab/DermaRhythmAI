package com.example.dermarhythmai.ui.screens

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.UserProfile
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.LocalPhotoImage
import com.example.dermarhythmai.ui.components.SoftSecondaryButton
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.AppConstants

/**
 * Screen 30 — Profile and Settings Screen.
 */
@Composable
fun ProfileSettingsScreen(
    userProfile: UserProfile,
    onEditProfileClick: () -> Unit,
    onPersonalInfoClick: () -> Unit,
    onSkinPreferencesClick: () -> Unit,
    onDiaryPrivacyClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onExportData: () -> String,
    onLogOutConfirmed: () -> Unit
) {
    val context = LocalContext.current
    var showHelpDialog by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    if (showHelpDialog) {
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            containerColor = LavenderMist,
            title = { Text("Help & Privacy", color = DarkPurple) },
            text = {
                Text(
                    "${AppConstants.AI_EDUCATIONAL_DISCLAIMER}\n\n" +
                        "${AppConstants.MOOD_DISCLAIMER}\n\n" +
                        "All demo entries, hashed credentials, and diary PINs are stored locally on this device.",
                    color = MutedPurple
                )
            },
            confirmButton = {
                TextButton(onClick = { showHelpDialog = false }) {
                    Text("Got it", color = PrimaryPurple)
                }
            }
        )
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            containerColor = LavenderMist,
            title = { Text("Log out?", color = DarkPurple) },
            text = {
                Text(
                    "Your local demo session will be cleared, while your saved skin logs remain safely on this device.",
                    color = MutedPurple
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    showLogoutDialog = false
                    onLogOutConfirmed()
                }) {
                    Text("Log Out", color = PrimaryPurple)
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text("Cancel", color = DarkPurple)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(top = 12.dp, bottom = 104.dp)
    ) {
        DermaRhythmTopBar(
            title = "Your profile",
            subtitle = "Account & preferences"
        )

        Spacer(modifier = Modifier.height(10.dp))

        LavenderSurfaceCard(containerColor = LavenderCard) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LocalPhotoImage(
                    photoPath = userProfile.avatarPath,
                    contentDescription = "User avatar",
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(LavenderMist)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Person,
                        contentDescription = null,
                        tint = PrimaryPurple,
                        modifier = Modifier.size(32.dp)
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = userProfile.fullName,
                        style = MaterialTheme.typography.titleLarge,
                        color = DarkPurple,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${userProfile.skinType.label} skin",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedPurple
                    )
                }
                TextButton(onClick = onEditProfileClick) {
                    Text("Edit", color = PrimaryPurple, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            SettingsRowCard(Icons.Rounded.Person, "Personal Information", onPersonalInfoClick)
            SettingsRowCard(Icons.Rounded.Spa, "Skin Preferences", onSkinPreferencesClick)
            SettingsRowCard(Icons.Rounded.Lock, "Diary Privacy", onDiaryPrivacyClick)
            SettingsRowCard(Icons.Rounded.Notifications, "Notifications", onNotificationsClick)
            SettingsRowCard(Icons.Rounded.Download, "Export My Data") {
                val jsonSummary = onExportData()
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, "DermaRhythm AI Data Export")
                    putExtra(Intent.EXTRA_TEXT, jsonSummary)
                }
                context.startActivity(Intent.createChooser(shareIntent, "Export DermaRhythm AI Data"))
            }
            SettingsRowCard(Icons.Rounded.HelpOutline, "Help & Privacy") { showHelpDialog = true }
        }

        Spacer(modifier = Modifier.height(22.dp))

        SoftSecondaryButton(
            text = "Log Out",
            onClick = { showLogoutDialog = true }
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.Logout,
                contentDescription = null,
                tint = MutedPurple,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "DermaRhythm AI • B.Sc. CS Final-Year Prototype",
                style = MaterialTheme.typography.labelSmall,
                color = MutedPurple
            )
        }
    }
}

@Composable
private fun SettingsRowCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    onClick: () -> Unit
) {
    LavenderSurfaceCard(
        containerColor = LavenderMist,
        modifier = Modifier
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = PrimaryPurple)
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = DarkPurple,
                modifier = Modifier.weight(1f)
            )
            Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null, tint = DarkPurple)
        }
    }
}
