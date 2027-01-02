package com.example.dermarhythmai.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.DailyHabitsRecord
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.LavenderTextField
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.DateUtils

/**
 * Screen 26 — Daily Habits Monitoring Screen (no rigid prescriptive targets).
 */
@Composable
fun DailyHabitsScreen(
    todayRecord: DailyHabitsRecord,
    onBackClick: () -> Unit,
    onSaveHabits: (DailyHabitsRecord) -> Unit
) {
    var sleepHours by remember(todayRecord) { mutableFloatStateOf(todayRecord.sleepHours) }
    var waterGlasses by remember(todayRecord) { mutableIntStateOf(todayRecord.waterGlasses) }
    var dietNote by remember(todayRecord) { mutableStateOf(todayRecord.dietNote) }
    var lifestyleNote by remember(todayRecord) { mutableStateOf(todayRecord.lifestyleNote) }
    var savedConfirm by remember { mutableStateOf(false) }

    val draft = DailyHabitsRecord(
        dateKey = todayRecord.dateKey.ifBlank { DateUtils.todayKey() },
        sleepHours = sleepHours,
        waterGlasses = waterGlasses,
        dietNote = dietNote,
        lifestyleNote = lifestyleNote
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        DermaRhythmTopBar(
            title = "Daily Habits",
            subtitle = DateUtils.formatDisplay(draft.dateKey),
            onBackClick = onBackClick
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Prominent purple Today's Habit Log card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(26.dp))
                .background(Brush.linearGradient(listOf(PrimaryPurple, DarkPurple)))
                .padding(20.dp)
        ) {
            Text(
                text = "Today's Habit Log",
                style = MaterialTheme.typography.headlineMedium,
                color = PureWhite
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${draft.completedCount} of 4 habit areas logged",
                style = MaterialTheme.typography.bodyMedium,
                color = PureWhite.copy(alpha = 0.88f)
            )
            Spacer(modifier = Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { draft.completedCount / 4f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(9.dp)
                    .clip(RoundedCornerShape(6.dp)),
                color = LavenderCard,
                trackColor = PureWhite.copy(alpha = 0.25f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Sleep
        LavenderSurfaceCard(containerColor = LavenderMist) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.Bedtime, contentDescription = null, tint = PrimaryPurple)
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Sleep: ${"%.1f".format(sleepHours)} hrs",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkPurple
                )
            }
            Slider(
                value = sleepHours,
                onValueChange = { sleepHours = it; savedConfirm = false },
                valueRange = 0f..12f,
                colors = SliderDefaults.colors(
                    thumbColor = PrimaryPurple,
                    activeTrackColor = PrimaryPurple,
                    inactiveTrackColor = LavenderCard
                )
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Water
        LavenderSurfaceCard(containerColor = LavenderMist) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.WaterDrop, contentDescription = null, tint = PrimaryPurple)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Water: $waterGlasses glass(es)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkPurple
                    )
                }
                Row {
                    TextButton(onClick = { if (waterGlasses > 0) { waterGlasses -= 1; savedConfirm = false } }) {
                        Text("−", style = MaterialTheme.typography.titleLarge, color = DarkPurple)
                    }
                    TextButton(onClick = { waterGlasses += 1; savedConfirm = false }) {
                        Text("+", style = MaterialTheme.typography.titleLarge, color = PrimaryPurple)
                    }
                }
            }
            Text(
                text = "Hydration needs vary per person — log whatever feels comfortable for you.",
                style = MaterialTheme.typography.labelSmall,
                color = MutedPurple
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Diet Diary
        LavenderSurfaceCard(containerColor = LavenderMist) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.Restaurant, contentDescription = null, tint = PrimaryPurple)
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Diet Diary",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkPurple
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            LavenderTextField(
                value = dietNote,
                onValueChange = { dietNote = it; savedConfirm = false },
                label = "Meals & observations"
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Lifestyle
        LavenderSurfaceCard(containerColor = LavenderMist) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.SelfImprovement, contentDescription = null, tint = PrimaryPurple)
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Lifestyle",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkPurple
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            LavenderTextField(
                value = lifestyleNote,
                onValueChange = { lifestyleNote = it; savedConfirm = false },
                label = "Activity & stress observations"
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        PrimaryLavenderButton(
            text = if (savedConfirm) "Today's Habits Saved ✓" else "Save Today's Habits",
            onClick = {
                onSaveHabits(draft)
                savedConfirm = true
            }
        )
        Spacer(modifier = Modifier.height(12.dp))
    }
}
