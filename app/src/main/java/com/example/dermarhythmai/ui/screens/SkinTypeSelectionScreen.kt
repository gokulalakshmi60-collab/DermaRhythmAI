package com.example.dermarhythmai.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Opacity
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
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
import com.example.dermarhythmai.data.model.SkinType
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.components.SetupStepIndicator
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender

/**
 * Screen 11 — Skin Type Selection Screen (Step 3 of 3).
 */
@Composable
fun SkinTypeSelectionScreen(
    initialSkinType: SkinType,
    onBackClick: () -> Unit,
    onFinishSetupClick: (SkinType) -> Unit
) {
    var selectedType by remember(initialSkinType) { mutableStateOf(initialSkinType) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        DermaRhythmTopBar(title = "", onBackClick = onBackClick)
        SetupStepIndicator(currentStep = 3)
        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "What is your skin type?",
            style = MaterialTheme.typography.headlineLarge,
            color = DarkPurple
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "You can update this anytime in Profile & Settings.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedPurple
        )
        Spacer(modifier = Modifier.height(18.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SkinType.entries.forEach { skinType ->
                val isSelected = selectedType == skinType
                val icon = when (skinType) {
                    SkinType.NORMAL -> Icons.Rounded.CheckCircle
                    SkinType.DRY -> Icons.Rounded.Opacity
                    SkinType.OILY -> Icons.Rounded.WaterDrop
                    SkinType.COMBINATION -> Icons.Rounded.AutoAwesome
                    SkinType.SENSITIVE -> Icons.Rounded.Spa
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .clickable { selectedType = skinType },
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) LavenderCard else LavenderMist
                    ),
                    border = if (isSelected) BorderStroke(2.dp, PrimaryPurple) else null,
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(if (isSelected) LavenderMist else LavenderCard),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(icon, contentDescription = null, tint = PrimaryPurple)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = skinType.label,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = DarkPurple
                            )
                            Text(
                                text = skinType.summary,
                                style = MaterialTheme.typography.labelMedium,
                                color = MutedPurple
                            )
                        }
                        RadioButton(
                            selected = isSelected,
                            onClick = { selectedType = skinType },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = PrimaryPurple,
                                unselectedColor = MutedPurple
                            )
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        PrimaryLavenderButton(
            text = "Finish Setup",
            onClick = { onFinishSetupClick(selectedType) }
        )
        Spacer(modifier = Modifier.height(12.dp))
    }
}
