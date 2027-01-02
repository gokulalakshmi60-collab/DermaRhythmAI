package com.example.dermarhythmai.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ShowChart
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.dermarhythmai.ui.components.PrincessPhoneChartIllustration
import com.example.dermarhythmai.ui.components.ReusableOnboardingLayout
import com.example.dermarhythmai.ui.theme.DermaRhythmAITheme

/**
 * Screen 03 — Onboarding Screen One: Your skin, your rhythm.
 */
@Composable
fun OnboardingScreenOne(
    onNextClick: () -> Unit,
    onSkipClick: () -> Unit
) {
    ReusableOnboardingLayout(
        title = "Your skin, your rhythm.",
        description = "Track daily skin changes, reflect on your mood, and build healthier care routines.",
        cardIcon = Icons.Rounded.ShowChart,
        cardTitle = "Your personal skin journey",
        cardDescription = "Notice changes over time.",
        selectedPageIndex = 0,
        buttonText = "Next",
        onButtonClick = onNextClick,
        onSkipClick = onSkipClick
    ) { modifier ->
        PrincessPhoneChartIllustration(modifier = modifier)
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun OnboardingScreenOnePreview() {
    DermaRhythmAITheme {
        OnboardingScreenOne(onNextClick = {}, onSkipClick = {})
    }
}
