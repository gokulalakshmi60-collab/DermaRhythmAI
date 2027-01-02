package com.example.dermarhythmai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.dermarhythmai.ui.theme.PastelPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.DateUtils

/**
 * Screen 22 — Skin Trend Screen.
 */
@Composable
fun SkinTrendScreen(
    selectedRangeDays: Int,
    skinChecks: List<SkinAnalysisResult>,
    onSelectRangeDays: (Int) -> Unit,
    onBackClick: () -> Unit
) {
    val shown = skinChecks.takeLast(selectedRangeDays.coerceAtMost(7))
    val latest = skinChecks.lastOrNull()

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
            title = "Skin Trend",
            subtitle = "Sample & saved observation logs",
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
                text = "Visible Texture Score ($selectedRangeDays Days)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(12.dp))
            if (shown.isNotEmpty()) {
                PurpleBarChart(
                    labels = shown.map { DateUtils.formatShort(it.dateKey).substringAfter(" ") },
                    values = shown.map { it.visibleTextureScore.toFloat() },
                    maxValue = 100f,
                    height = 175.dp
                )
            } else {
                Text("No skin check entries recorded yet.", color = MutedPurple)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LavenderSurfaceCard(containerColor = LavenderCard) {
            Text(
                text = "Recent Observations",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Visible Texture: ${latest?.visibleTextureLabel ?: "No record"} (${latest?.visibleTextureScore ?: 0}%)",
                style = MaterialTheme.typography.bodyMedium,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { (latest?.visibleTextureScore ?: 0) / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = PrimaryPurple,
                trackColor = LavenderMist
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Visible Redness: ${latest?.visibleRednessLabel ?: "No record"} (${latest?.visibleRednessScore ?: 0}%)",
                style = MaterialTheme.typography.bodyMedium,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { (latest?.visibleRednessScore ?: 0) / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = PastelPurple,
                trackColor = LavenderMist
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
        LavenderSurfaceCard(containerColor = LavenderMist) {
            Text(
                text = "Photo quality, camera angle, and lighting consistency affect visual comparisons. Displayed values include clearly labelled sample data and are not medical conclusions.",
                style = MaterialTheme.typography.labelMedium,
                color = MutedPurple
            )
        }
    }
}
