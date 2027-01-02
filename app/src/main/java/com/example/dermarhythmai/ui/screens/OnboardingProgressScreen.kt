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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Compare
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.LavenderTextLink
import com.example.dermarhythmai.ui.components.OnboardingDots
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.components.PurpleBarChart
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.AppConstants

/**
 * Screen 04 — Onboarding: Skin Progress Tracking.
 */
@Composable
fun OnboardingProgressScreen(
    onNextClick: () -> Unit,
    onSkipClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .padding(horizontal = 24.dp, vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = AppConstants.APP_NAME,
                style = MaterialTheme.typography.titleMedium,
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Bold,
                color = DarkPurple
            )
            LavenderTextLink(text = "Skip", onClick = onSkipClick)
        }

        Spacer(modifier = Modifier.height(14.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(270.dp)
                .clip(RoundedCornerShape(30.dp))
                .background(LavenderCard)
                .padding(22.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.AutoAwesome,
                contentDescription = null,
                tint = PrimaryPurple,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(28.dp)
            )
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Bottom
            ) {
                PurpleBarChart(
                    labels = listOf("D1", "D3", "D5", "D7", "D10"),
                    values = listOf(45f, 56f, 64f, 75f, 88f),
                    maxValue = 100f,
                    height = 165.dp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "See your progress",
            style = MaterialTheme.typography.headlineLarge,
            color = DarkPurple,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Compare your daily skin check-ins and observe calm, steady shifts with simple charts.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedPurple,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        LavenderSurfaceCard(containerColor = LavenderMist) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(LavenderCard),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.Compare, contentDescription = null, tint = PrimaryPurple)
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text = "GoCompare",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkPurple
                    )
                    Text(
                        text = "Place Day 1 and Day 10 check-ins side by side.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedPurple
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        OnboardingDots(selectedIndex = 1)
        Spacer(modifier = Modifier.height(18.dp))
        PrimaryLavenderButton(text = "Next", onClick = onNextClick)
        Spacer(modifier = Modifier.height(8.dp))
    }
}
