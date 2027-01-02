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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.SkinAnalysisResult
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.FaceScanGuideFrame
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.LocalPhotoImage
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.components.SoftSecondaryButton
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender

/**
 * Screen 24 — GoCompare: Side-by-side Skin Progress Comparison Screen.
 */
@Composable
fun GoCompareScreen(
    skinChecks: List<SkinAnalysisResult>,
    onBackClick: () -> Unit,
    onSaveComparison: (firstId: String, secondId: String, note: String) -> Unit
) {
    var firstIdx by remember(skinChecks) { mutableIntStateOf(0) }
    var secondIdx by remember(skinChecks) { mutableIntStateOf((skinChecks.lastIndex).coerceAtLeast(0)) }
    var showDatePickerDialog by remember { mutableStateOf(false) }
    var savedBanner by remember { mutableStateOf(false) }

    val first = skinChecks.getOrNull(firstIdx)
    val second = skinChecks.getOrNull(secondIdx)

    if (showDatePickerDialog) {
        AlertDialog(
            onDismissRequest = { showDatePickerDialog = false },
            containerColor = LavenderMist,
            title = { Text("Choose comparison pair", color = DarkPurple) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    skinChecks.forEachIndexed { idx, item ->
                        Text(
                            text = "${item.dateLabel} — ${if (idx == firstIdx) "[First]" else if (idx == secondIdx) "[Second]" else "Tap to set"}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (idx == firstIdx || idx == secondIdx) PrimaryPurple else DarkPurple,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(LavenderCard.copy(alpha = 0.6f))
                                .clickable {
                                    if (firstIdx == secondIdx) {
                                        secondIdx = idx
                                    } else {
                                        firstIdx = secondIdx
                                        secondIdx = idx
                                    }
                                    savedBanner = false
                                }
                                .padding(10.dp)
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showDatePickerDialog = false }) {
                    Text("Done", color = PrimaryPurple)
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
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        DermaRhythmTopBar(
            title = "GoCompare",
            subtitle = "Side-by-side skin check view",
            onBackClick = onBackClick
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CompareImageCard(
                label = first?.dateLabel ?: "Day 1",
                photoPath = first?.photoPath,
                modifier = Modifier.weight(1f)
            )
            CompareImageCard(
                label = second?.dateLabel ?: "Day 10",
                photoPath = second?.photoPath,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        LavenderSurfaceCard(containerColor = LavenderCard) {
            Text(
                text = "Comparison Summary (Sample / Observational)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "• Texture notes: ${first?.visibleTextureLabel ?: "—"} → ${second?.visibleTextureLabel ?: "—"}",
                style = MaterialTheme.typography.bodyMedium,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "• Lighting check: ${first?.lightingConsistency ?: "—"} vs ${second?.lightingConsistency ?: "—"}",
                style = MaterialTheme.typography.bodyMedium,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Visual comparisons depend heavily on lighting and angle and do not indicate clinical outcomes.",
                style = MaterialTheme.typography.labelSmall,
                color = MutedPurple
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        SoftSecondaryButton(
            text = "Choose Other Dates",
            onClick = { if (skinChecks.isNotEmpty()) showDatePickerDialog = true }
        )
        Spacer(modifier = Modifier.height(10.dp))
        PrimaryLavenderButton(
            text = if (savedBanner) "Comparison Saved ✓" else "Save Comparison",
            onClick = {
                if (first != null && second != null) {
                    onSaveComparison(first.id, second.id, "${first.dateLabel} vs ${second.dateLabel}")
                    savedBanner = true
                }
            }
        )
        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun CompareImageCard(
    label: String,
    photoPath: String?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .background(LavenderMist)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(185.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(LavenderCard),
            contentAlignment = Alignment.Center
        ) {
            LocalPhotoImage(
                photoPath = photoPath,
                contentDescription = label,
                modifier = Modifier.fillMaxSize()
            ) {
                FaceScanGuideFrame(modifier = Modifier.size(110.dp), showCornerGuides = false)
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = DarkPurple
        )
        if (photoPath == null) {
            Text(
                text = "Photo placeholder",
                style = MaterialTheme.typography.labelSmall,
                color = MutedPurple
            )
        }
    }
}
