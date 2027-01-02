package com.example.dermarhythmai.ui.components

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.DeepPlum
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PaleOrchid
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.AppConstants

/**
 * Reusable responsive layout shared across OnboardingScreenOne, OnboardingScreenTwo,
 * and OnboardingScreenThree.
 */
@Composable
fun ReusableOnboardingLayout(
    title: String,
    description: String,
    cardIcon: ImageVector,
    cardTitle: String,
    cardDescription: String,
    selectedPageIndex: Int,
    buttonText: String,
    onButtonClick: () -> Unit,
    onSkipClick: () -> Unit,
    footnote: String? = null,
    illustration: @Composable (Modifier) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top row: Purple D logo + DermaRhythm AI on left, clickable Skip on right
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                PurpleDLeafLogo(size = 36.dp, letterSize = 20.sp)
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = AppConstants.APP_NAME,
                    style = MaterialTheme.typography.titleMedium,
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Bold,
                    color = DarkPurple
                )
            }
            LavenderTextLink(text = "Skip", onClick = onSkipClick)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Circular illustration area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(265.dp),
            contentAlignment = Alignment.Center
        ) {
            illustration(Modifier.size(255.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            color = DarkPurple,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = MutedPurple,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Rounded lavender info card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = LavenderMist
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(LavenderCard),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = cardIcon,
                        contentDescription = null,
                        tint = PrimaryPurple,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = cardTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = DeepPlum
                    )
                    Text(
                        text = cardDescription,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedPurple
                    )
                }
            }
        }

        if (footnote != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = footnote,
                style = MaterialTheme.typography.labelSmall,
                color = MutedPurple,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.weight(1f, fill = true))
        Spacer(modifier = Modifier.height(18.dp))

        // 3 onboarding indicator dots
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            for (index in 0..2) {
                val isSelected = index == selectedPageIndex
                Box(
                    modifier = Modifier
                        .height(8.dp)
                        .width(if (isSelected) 24.dp else 8.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) PrimaryPurple else PaleOrchid)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        PrimaryLavenderButton(
            text = buttonText,
            onClick = onButtonClick
        )

        Spacer(modifier = Modifier.height(8.dp))
    }
}
