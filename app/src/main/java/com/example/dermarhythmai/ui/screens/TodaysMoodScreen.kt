package com.example.dermarhythmai.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.MoodRecord
import com.example.dermarhythmai.data.model.MoodType
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.LavenderTextField
import com.example.dermarhythmai.ui.components.MoodFaceIcon
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.AppConstants
import com.example.dermarhythmai.util.DateUtils

/**
 * Screen 19 — Today's Mood Screen (2x3 mood grid with Canvas purple faces).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TodaysMoodScreen(
    dateKey: String,
    existingMood: MoodRecord?,
    onBackClick: () -> Unit,
    onSaveMood: (mood: MoodType, factors: Set<String>, note: String) -> Unit
) {
    var selectedMood by remember(existingMood) { mutableStateOf(existingMood?.mood ?: MoodType.CALM) }
    var selectedFactors by remember(existingMood) { mutableStateOf(existingMood?.factors ?: emptySet()) }
    var note by remember(existingMood) { mutableStateOf(existingMood?.note ?: "") }

    val moodRows = MoodType.entries.chunked(3)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        DermaRhythmTopBar(
            title = "How do you feel today?",
            subtitle = DateUtils.formatDisplay(dateKey),
            onBackClick = onBackClick
        )

        Spacer(modifier = Modifier.height(14.dp))

        moodRows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                row.forEach { mood ->
                    val selected = mood == selectedMood
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(22.dp))
                            .clickable { selectedMood = mood },
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (selected) LavenderCard else LavenderMist
                        ),
                        border = if (selected) BorderStroke(2.dp, PrimaryPurple) else null,
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            MoodFaceIcon(mood = mood, size = 46.dp)
                            Text(
                                text = mood.label,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                color = DarkPurple
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "What influenced your mood?",
            style = MaterialTheme.typography.titleMedium,
            color = DarkPurple
        )
        Spacer(modifier = Modifier.height(8.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            AppConstants.MOOD_FACTORS.forEach { factor ->
                val selected = factor in selectedFactors
                FilterChip(
                    selected = selected,
                    onClick = {
                        selectedFactors = if (selected) selectedFactors - factor else selectedFactors + factor
                    },
                    label = { Text(factor) },
                    shape = RoundedCornerShape(18.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = LavenderCard,
                        labelColor = DarkPurple,
                        selectedContainerColor = PrimaryPurple,
                        selectedLabelColor = PureWhite
                    ),
                    border = null
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        LavenderTextField(
            value = note,
            onValueChange = { note = it },
            label = "Optional reflection note"
        )

        Spacer(modifier = Modifier.height(24.dp))
        PrimaryLavenderButton(
            text = "Save Mood",
            onClick = { onSaveMood(selectedMood, selectedFactors, note) }
        )
        Spacer(modifier = Modifier.height(12.dp))
    }
}
