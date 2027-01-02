package com.example.dermarhythmai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.MoodRecord
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.PurpleBarChart
import com.example.dermarhythmai.ui.components.TimeRangeFilterBar
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.AppConstants
import com.example.dermarhythmai.util.DateUtils

/**
 * Screen 21 — Mood Trend Screen.
 */
@Composable
fun MoodTrendScreen(
    selectedRangeDays: Int,
    moodRecords: Map<String, MoodRecord>,
    onSelectRangeDays: (Int) -> Unit,
    onBackClick: () -> Unit
) {
    val sorted = moodRecords.entries.sortedBy { it.key }.takeLast(selectedRangeDays.coerceAtMost(10))
    val chartLabels = if (sorted.isNotEmpty()) {
        sorted.map { DateUtils.formatShort(it.key).substringAfter(" ") }
    } else {
        listOf("D1", "D2", "D3", "D4", "D5")
    }
    val chartValues = if (sorted.isNotEmpty()) {
        sorted.map { it.value.mood.score.toFloat() }
    } else {
        listOf(3f, 4f, 3f, 5f, 4f)
    }

    val topMood = moodRecords.values.groupingBy { it.mood }.eachCount().maxByOrNull { it.value }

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
            title = "Mood Trend",
            subtitle = "Self-reported scale (1–5)",
            onBackClick = onBackClick
        )

        Spacer(modifier = Modifier.height(10.dp))
        TimeRangeFilterBar(
            selectedDays = selectedRangeDays,
            onSelectDays = onSelectRangeDays
        )
        Spacer(modifier = Modifier.height(16.dp))

        LavenderSurfaceCard(containerColor = LavenderMist) {
            Text(
                text = "Daily Mood Ratings ($selectedRangeDays Days)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(12.dp))
            PurpleBarChart(
                labels = chartLabels,
                values = chartValues,
                maxValue = 5f,
                height = 185.dp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        LavenderSurfaceCard(containerColor = LavenderCard) {
            Text(
                text = "Most Frequent Mood",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(6.dp))
            if (topMood != null) {
                Text(
                    text = "${topMood.key.label} — ${topMood.value} recorded day(s)",
                    style = MaterialTheme.typography.titleLarge,
                    color = PrimaryPurple
                )
            } else {
                Text(
                    text = "No mood entries recorded yet.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedPurple
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        LavenderSurfaceCard(containerColor = LavenderMist) {
            Text(
                text = AppConstants.MOOD_DISCLAIMER,
                style = MaterialTheme.typography.labelMedium,
                color = MutedPurple
            )
        }
    }
}
