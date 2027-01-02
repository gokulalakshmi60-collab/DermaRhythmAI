package com.example.dermarhythmai.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.dermarhythmai.ui.components.PrincessDiaryMoodIllustration
import com.example.dermarhythmai.ui.components.ReusableOnboardingLayout
import com.example.dermarhythmai.ui.theme.DermaRhythmAITheme

/**
 * Screen 05 — Onboarding Screen Three: Make space for you.
 */
@Composable
fun OnboardingScreenThree(
    onGetStartedClick: () -> Unit,
    onSkipClick: () -> Unit
) {
    ReusableOnboardingLayout(
        title = "Make space for you",
        description = "Record your skin observations, daily moods and personal reflections.",
        cardIcon = Icons.Rounded.Favorite,
        cardTitle = "Your Personal Diary",
        cardDescription = "Reflect, track and understand.",
        selectedPageIndex = 2,
        buttonText = "Get Started",
        onButtonClick = onGetStartedClick,
        onSkipClick = onSkipClick
    ) { modifier ->
        PrincessDiaryMoodIllustration(modifier = modifier)
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun OnboardingScreenThreePreview() {
    DermaRhythmAITheme {
        OnboardingScreenThree(onGetStartedClick = {}, onSkipClick = {})
    }
}
