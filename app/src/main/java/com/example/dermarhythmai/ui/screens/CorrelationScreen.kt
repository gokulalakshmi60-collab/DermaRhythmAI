package com.example.dermarhythmai.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.MoodRecord
import com.example.dermarhythmai.data.model.SkinAnalysisResult
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.GroupedCorrelationChart
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.components.TimeRangeFilterBar
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PastelPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.AppConstants
import com.example.dermarhythmai.util.DateUtils

/**
 * Screen 23 — Skin & Mood Correlation Screen.
 */
@Composable
fun CorrelationScreen(
    selectedRangeDays: Int,
    skinChecks: List<SkinAnalysisResult>,
    moodRecords: Map<String, MoodRecord>,
    onSelectRangeDays: (Int) -> Unit,
    onBackClick: () -> Unit,
    onViewDiaryClick: () -> Unit
) {
    val paired = skinChecks.mapNotNull { check ->
        val mood = moodRecords[check.dateKey]
        if (mood != null) Triple(DateUtils.formatShort(check.dateKey).substringAfter(" "), mood.mood.score.toFloat(), check.skinComfortScore.toFloat())
        else null
    }.takeLast(selectedRangeDays.coerceAtMost(7))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        DermaRhythmTopBar(
            title = "Skin & mood",
            subtitle = "Side-by-side daily comparison",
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
                text = "Mood vs. Skin Comfort (1–5)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LegendChip(color = PastelPurple, label = "Mood")
                LegendChip(color = PrimaryPurple, label = "Skin Comfort")
            }
            Spacer(modifier = Modifier.height(14.dp))
            if (paired.size >= 2) {
                GroupedCorrelationChart(
                    labels = paired.map { it.first },
                    moodValues = paired.map { it.second },
                    skinValues = paired.map { it.third },
                    maxValue = 5f,
                    height = 185.dp
                )
            } else {
                Text(
                    text = "Not enough paired skin check and mood entries yet for this range. Keep logging to see both bars side by side.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedPurple
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LavenderSurfaceCard(containerColor = LavenderCard) {
            Text(
                text = "Thoughtful Insight",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = AppConstants.CORRELATION_DISCLAIMER,
                style = MaterialTheme.typography.bodyMedium,
                color = DarkPurple
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        PrimaryLavenderButton(
            text = "View Diary Entries",
            onClick = onViewDiaryClick
        )
        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun LegendChip(color: androidx.compose.ui.graphics.Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = label, style = MaterialTheme.typography.labelMedium, color = DarkPurple)
    }
}
