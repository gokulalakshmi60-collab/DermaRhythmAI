package com.example.dermarhythmai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.MoodRecord
import com.example.dermarhythmai.data.model.MoodType
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.MoodFaceIcon
import com.example.dermarhythmai.ui.components.MonthlyLavenderCalendar
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.components.PurpleBarChart
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.AppConstants
import com.example.dermarhythmai.util.DateUtils
import java.util.Calendar

/**
 * Screen 18 — DayMood Calendar Screen (Calendar & Mood Graph tabs).
 */
@Composable
fun DayMoodCalendarScreen(
    moodRecords: Map<String, MoodRecord>,
    onBackClick: () -> Unit,
    onLogMoodClick: (String) -> Unit
) {
    val cal = remember { Calendar.getInstance() }
    var year by remember { mutableIntStateOf(cal.get(Calendar.YEAR)) }
    var month by remember { mutableIntStateOf(cal.get(Calendar.MONTH)) }
    var selectedDateKey by remember { mutableStateOf(DateUtils.todayKey()) }
    var selectedTab by remember { mutableIntStateOf(0) }

    val selectedMood = moodRecords[selectedDateKey]
    val recentEntries = moodRecords.entries.sortedBy { it.key }.takeLast(7)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        DermaRhythmTopBar(
            title = "DayMood Calendar",
            subtitle = "Track daily emotional wellness",
            onBackClick = onBackClick
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Calendar / Mood Graph tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(LavenderCard)
                .padding(4.dp)
        ) {
            listOf("Calendar", "Mood Graph").forEachIndexed { idx, label ->
                val active = selectedTab == idx
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(18.dp))
                        .background(if (active) PrimaryPurple else Color.Transparent)
                        .clickable { selectedTab = idx }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (active) PureWhite else DarkPurple
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (selectedTab == 0) {
            MonthlyLavenderCalendar(
                year = year,
                monthZeroIndexed = month,
                selectedDateKey = selectedDateKey,
                moodByDate = moodRecords.mapValues { it.value.mood },
                onPreviousMonth = {
                    if (month == 0) {
                        month = 11; year -= 1
                    } else month -= 1
                },
                onNextMonth = {
                    if (month == 11) {
                        month = 0; year += 1
                    } else month += 1
                },
                onSelectDate = { selectedDateKey = it }
            )
        } else {
            LavenderSurfaceCard(containerColor = LavenderMist) {
                Text(
                    text = "Recent Mood Scale (1–5)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkPurple
                )
                Spacer(modifier = Modifier.height(12.dp))
                if (recentEntries.isEmpty()) {
                    Text(
                        text = "No mood entries saved yet.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedPurple
                    )
                } else {
                    PurpleBarChart(
                        labels = recentEntries.map { DateUtils.formatShort(it.key).substringAfter(" ") },
                        values = recentEntries.map { it.value.mood.score.toFloat() },
                        maxValue = 5f,
                        height = 175.dp
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = AppConstants.MOOD_DISCLAIMER,
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedPurple
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LavenderSurfaceCard(containerColor = LavenderCard) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                MoodFaceIcon(
                    mood = selectedMood?.mood ?: MoodType.CALM,
                    size = 56.dp,
                    faceColor = LavenderMist
                )
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Today's Mood • ${DateUtils.formatShort(selectedDateKey)}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MutedPurple
                    )
                    Text(
                        text = selectedMood?.mood?.label ?: "Not logged yet",
                        style = MaterialTheme.typography.titleLarge,
                        color = DarkPurple
                    )
                    if (!selectedMood?.note.isNullOrBlank()) {
                        Text(
                            text = selectedMood!!.note,
                            style = MaterialTheme.typography.labelMedium,
                            color = MutedPurple
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            PrimaryLavenderButton(
                text = "Log Mood",
                onClick = { onLogMoodClick(selectedDateKey) }
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}
