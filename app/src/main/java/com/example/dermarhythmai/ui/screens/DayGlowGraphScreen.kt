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
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.Mood
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.SkinAnalysisResult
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

/**
 * Screen 20 — DayGlow Graph Screen.
 */
@Composable
fun DayGlowGraphScreen(
    selectedRangeDays: Int,
    skinChecks: List<SkinAnalysisResult>,
    onSelectRangeDays: (Int) -> Unit,
    onMoodTrendClick: () -> Unit,
    onSkinTrendClick: () -> Unit,
    onCorrelationClick: () -> Unit
) {
    val chartLabels = when (selectedRangeDays) {
        30 -> listOf("W1", "W2", "W3", "W4")
        90 -> listOf("M1", "M2", "M3")
        else -> listOf("D1", "D2", "D3", "D4", "D5", "D6", "D7")
    }
    val chartValues = when (selectedRangeDays) {
        30 -> listOf(4f, 5f, 6f, 6f)
        90 -> listOf(16f, 21f, 24f)
        else -> listOf(1f, 1f, 0f, 1f, 1f, 1f, 1f)
    }
    val maxVal = when (selectedRangeDays) {
        30 -> 7f
        90 -> 30f
        else -> 1f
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
            title = "DayGlow Graph",
            subtitle = "Your check-in rhythm at a glance"
        )

        Spacer(modifier = Modifier.height(10.dp))
        TimeRangeFilterBar(
            selectedDays = selectedRangeDays,
            onSelectDays = onSelectRangeDays
        )
        Spacer(modifier = Modifier.height(16.dp))

        LavenderSurfaceCard(containerColor = LavenderMist) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Check-In Consistency",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkPurple
                )
                Text(
                    text = "${skinChecks.size} saved",
                    style = MaterialTheme.typography.labelMedium,
                    color = PrimaryPurple
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            PurpleBarChart(
                labels = chartLabels,
                values = chartValues,
                maxValue = maxVal,
                height = 170.dp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Demonstration data shown for longer ranges until real check-in history grows.",
                style = MaterialTheme.typography.labelSmall,
                color = MutedPurple
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        TrendNavCard(
            title = "Mood Trend",
            subtitle = "Explore your daily mood ratings (1–5)",
            icon = Icons.Rounded.Mood,
            onClick = onMoodTrendClick
        )
        Spacer(modifier = Modifier.height(12.dp))
        TrendNavCard(
            title = "Skin Trend",
            subtitle = "Review visible texture & redness logs",
            icon = Icons.Rounded.AutoAwesome,
            onClick = onSkinTrendClick
        )
        Spacer(modifier = Modifier.height(12.dp))
        TrendNavCard(
            title = "Correlation",
            subtitle = "Compare skin comfort alongside mood",
            icon = Icons.Rounded.CompareArrows,
            onClick = onCorrelationClick
        )
    }
}

@Composable
private fun TrendNavCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    LavenderSurfaceCard(
        containerColor = LavenderCard,
        modifier = Modifier
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
    ) {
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
                    text = subtitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = MutedPurple
                )
            }
            Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null, tint = DarkPurple)
        }
    }
}
