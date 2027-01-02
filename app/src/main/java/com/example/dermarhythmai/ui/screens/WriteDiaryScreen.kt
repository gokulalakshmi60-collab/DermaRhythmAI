package com.example.dermarhythmai.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.DiaryEntry
import com.example.dermarhythmai.data.model.SkinAnalysisResult
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.LavenderTextField
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.DeepPlum
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.ui.theme.SoftLilac
import com.example.dermarhythmai.util.AppConstants
import com.example.dermarhythmai.util.DateUtils

/**
 * Screen 17 — Write Diary Screen.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WriteDiaryScreen(
    selectedDateKey: String,
    existingEntry: DiaryEntry?,
    latestSkinCheck: SkinAnalysisResult?,
    onBackClick: () -> Unit,
    onSaveEntry: (title: String, content: String, feelings: Set<String>, linkedCheckId: String?) -> Unit
) {
    var title by remember(existingEntry) { mutableStateOf(existingEntry?.title ?: "") }
    var content by remember(existingEntry) { mutableStateOf(existingEntry?.content ?: "") }
    var feelings by remember(existingEntry) { mutableStateOf(existingEntry?.skinFeelings ?: emptySet()) }
    var attachLatest by remember(existingEntry) {
        mutableStateOf(existingEntry?.linkedSkinCheckId != null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        DermaRhythmTopBar(
            title = "Today’s diary",
            subtitle = DateUtils.formatDisplay(selectedDateKey),
            onBackClick = onBackClick
        )

        Spacer(modifier = Modifier.height(12.dp))

        LavenderTextField(
            value = title,
            onValueChange = { title = it },
            label = "Diary title"
        )

        Spacer(modifier = Modifier.height(14.dp))

        TextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("How did your skin feel today?") },
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            shape = RoundedCornerShape(22.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = SoftLilac,
                unfocusedContainerColor = SoftLilac,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedLabelColor = PrimaryPurple,
                unfocusedLabelColor = MutedPurple,
                focusedTextColor = DeepPlum,
                unfocusedTextColor = DeepPlum,
                cursorColor = PrimaryPurple
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Skin feeling",
            style = MaterialTheme.typography.titleMedium,
            color = DarkPurple
        )
        Spacer(modifier = Modifier.height(8.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            AppConstants.SKIN_FEELINGS.forEach { feeling ->
                val selected = feeling in feelings
                FilterChip(
                    selected = selected,
                    onClick = {
                        feelings = if (selected) feelings - feeling else feelings + feeling
                    },
                    label = { Text(feeling) },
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

        LavenderSurfaceCard(
            containerColor = if (attachLatest) LavenderCard else LavenderMist,
            modifier = Modifier
                .clip(RoundedCornerShape(24.dp))
                .clickable { if (latestSkinCheck != null) attachLatest = !attachLatest }
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (attachLatest) Icons.Rounded.CheckCircle else Icons.Rounded.CameraAlt,
                    contentDescription = null,
                    tint = PrimaryPurple
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Attach Skin Check",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkPurple
                    )
                    Text(
                        text = when {
                            latestSkinCheck == null -> "No saved skin check available yet."
                            attachLatest -> "Attached: ${latestSkinCheck.dateLabel}"
                            else -> "Tap to link ${latestSkinCheck.dateLabel}"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = MutedPurple
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        PrimaryLavenderButton(
            text = "Save Entry",
            onClick = {
                onSaveEntry(
                    title,
                    content,
                    feelings,
                    if (attachLatest) latestSkinCheck?.id else null
                )
            }
        )
        Spacer(modifier = Modifier.height(12.dp))
    }
}
