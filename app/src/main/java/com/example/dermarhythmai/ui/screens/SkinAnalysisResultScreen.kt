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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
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
import com.example.dermarhythmai.util.AppConstants

/**
 * Screen 14 — AI Skin Analysis Result Screen (explicitly labelled mock/demo results).
 */
@Composable
fun SkinAnalysisResultScreen(
    result: SkinAnalysisResult?,
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit,
    onCompareProgressClick: () -> Unit
) {
    var savedConfirmation by remember { mutableStateOf(false) }

    val displayResult = result ?: SkinAnalysisResult(
        id = "demo-preview",
        dateKey = "",
        dateLabel = "Sample Preview",
        visibleTextureScore = 76,
        visibleTextureLabel = "Balanced (sample)",
        visibleRednessScore = 28,
        visibleRednessLabel = "Low (sample)",
        skinComfortScore = 4,
        lightingConsistency = "Sample reference lighting",
        summary = "Sample demonstration observation shown until a Python AI backend is connected.",
        isSampleData = true
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        DermaRhythmTopBar(
            title = "Your skin check",
            subtitle = "${displayResult.dateLabel} • Demo Results",
            onBackClick = onBackClick
        )

        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .clip(RoundedCornerShape(26.dp))
                .background(LavenderCard),
            contentAlignment = Alignment.Center
        ) {
            LocalPhotoImage(
                photoPath = displayResult.photoPath,
                contentDescription = "Skin check preview",
                modifier = Modifier.fillMaxSize()
            ) {
                FaceScanGuideFrame(modifier = Modifier.size(160.dp), showCornerGuides = false)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            LavenderSurfaceCard(containerColor = LavenderMist, modifier = Modifier.weight(1f)) {
                Text(
                    text = "Visible Texture",
                    style = MaterialTheme.typography.labelMedium,
                    color = MutedPurple
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "${displayResult.visibleTextureScore}%",
                    style = MaterialTheme.typography.headlineMedium,
                    color = DarkPurple,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { displayResult.visibleTextureScore / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = PrimaryPurple,
                    trackColor = LavenderCard
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = displayResult.visibleTextureLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedPurple
                )
            }

            LavenderSurfaceCard(containerColor = LavenderMist, modifier = Modifier.weight(1f)) {
                Text(
                    text = "Visible Redness",
                    style = MaterialTheme.typography.labelMedium,
                    color = MutedPurple
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "${displayResult.visibleRednessScore}%",
                    style = MaterialTheme.typography.headlineMedium,
                    color = DarkPurple,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { displayResult.visibleRednessScore / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = PrimaryPurple,
                    trackColor = LavenderCard
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = displayResult.visibleRednessLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedPurple
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        LavenderSurfaceCard(containerColor = LavenderCard) {
            Text(
                text = "Observation Summary (Sample / Demo)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = displayResult.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Lighting note: ${displayResult.lightingConsistency}",
                style = MaterialTheme.typography.labelMedium,
                color = MutedPurple
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        LavenderSurfaceCard(containerColor = LavenderMist) {
            Text(
                text = AppConstants.AI_EDUCATIONAL_DISCLAIMER,
                style = MaterialTheme.typography.labelMedium,
                color = MutedPurple
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        PrimaryLavenderButton(
            text = if (savedConfirmation) "Saved to Skin History ✓" else "Save Skin Check",
            onClick = {
                onSaveClick()
                savedConfirmation = true
            }
        )
        Spacer(modifier = Modifier.height(10.dp))
        SoftSecondaryButton(
            text = "Compare Progress",
            onClick = onCompareProgressClick
        )
        Spacer(modifier = Modifier.height(12.dp))
    }
}
