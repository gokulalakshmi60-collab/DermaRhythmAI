package com.example.dermarhythmai.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Compare
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.dermarhythmai.ui.components.PrincessTabletCompareIllustration
import com.example.dermarhythmai.ui.components.ReusableOnboardingLayout
import com.example.dermarhythmai.ui.theme.DermaRhythmAITheme

/**
 * Screen 04 — Onboarding Screen Two: See your progress.
 */
@Composable
fun OnboardingScreenTwo(
    onNextClick: () -> Unit,
    onSkipClick: () -> Unit
) {
    ReusableOnboardingLayout(
        title = "See your progress",
        description = "Compare your skin check-ins and understand changes over time.",
        cardIcon = Icons.Rounded.Compare,
        cardTitle = "GoCompare",
        cardDescription = "Compare Day 1 and Day 10.",
        selectedPageIndex = 1,
        buttonText = "Next",
        onButtonClick = onNextClick,
        onSkipClick = onSkipClick,
        footnote = "Sample educational visuals only — not a medical result or guaranteed outcome."
    ) { modifier ->
        PrincessTabletCompareIllustration(modifier = modifier)
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun OnboardingScreenTwoPreview() {
    DermaRhythmAITheme {
        OnboardingScreenTwo(onNextClick = {}, onSkipClick = {})
    }
}
