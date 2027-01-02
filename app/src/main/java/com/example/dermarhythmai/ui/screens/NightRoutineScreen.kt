package com.example.dermarhythmai.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.RoutineTask
import com.example.dermarhythmai.ui.components.CuteCatBadge
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.components.SkincareBottlesIllustration
import com.example.dermarhythmai.ui.components.SoftSecondaryButton
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender

/**
 * Screen 28 — Night Skincare Routine Screen (stored separately from AM routine).
 */
@Composable
fun NightRoutineScreen(
    tasks: List<RoutineTask>,
    onBackClick: () -> Unit,
    onToggleTask: (String) -> Unit,
    onCompleteRemaining: () -> Unit,
    onSwitchToMorningClick: () -> Unit
) {
    val completedCount = tasks.count { it.isCompleted }
    val allDone = tasks.isNotEmpty() && completedCount == tasks.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        DermaRhythmTopBar(
            title = "Night routine",
            subtitle = "Calm PM skincare wind-down",
            onBackClick = onBackClick,
            trailingContent = {
                Icon(Icons.Rounded.DarkMode, contentDescription = null, tint = DarkPurple)
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        LavenderSurfaceCard(containerColor = LavenderCard) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SkincareBottlesIllustration(
                    isNight = true,
                    modifier = Modifier
                        .width(120.dp)
                        .height(84.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "$completedCount of ${tasks.size} completed",
                        style = MaterialTheme.typography.titleLarge,
                        color = DarkPurple,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { if (tasks.isEmpty()) 0f else completedCount.toFloat() / tasks.size },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(9.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        color = DarkPurple,
                        trackColor = LavenderMist
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            tasks.forEach { task ->
                LavenderSurfaceCard(
                    containerColor = if (task.isCompleted) LavenderCard else LavenderMist,
                    modifier = Modifier
                        .clip(RoundedCornerShape(24.dp))
                        .clickable { onToggleTask(task.id) }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = task.isCompleted,
                            onCheckedChange = { onToggleTask(task.id) },
                            colors = CheckboxDefaults.colors(checkedColor = PrimaryPurple)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (task.isOptional) "${task.title} (Optional)" else task.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = DarkPurple
                            )
                            Text(
                                text = task.subtitle,
                                style = MaterialTheme.typography.labelMedium,
                                color = MutedPurple
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LavenderSurfaceCard(containerColor = LavenderMist) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CuteCatBadge(badgeSize = 86.dp, celebrating = allDone)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (allDone) "Sweet dreams! Night routine done." else "Whenever you're ready",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DarkPurple
                )
                Text(
                    text = if (allDone) {
                        "Your skin can rest calmly overnight."
                    } else {
                        "Even one gentle step counts tonight — no pressure."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedPurple
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (!allDone) {
            PrimaryLavenderButton(
                text = "Complete Remaining Steps",
                onClick = onCompleteRemaining
            )
            Spacer(modifier = Modifier.height(10.dp))
        }

        SoftSecondaryButton(
            text = "Switch to Morning Routine",
            onClick = onSwitchToMorningClick
        )
        Spacer(modifier = Modifier.height(12.dp))
    }
}
