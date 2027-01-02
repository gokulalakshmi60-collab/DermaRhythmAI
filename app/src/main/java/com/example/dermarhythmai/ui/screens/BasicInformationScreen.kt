package com.example.dermarhythmai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.UserProfile
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.LavenderTextField
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.components.SetupStepIndicator
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.AppConstants

/**
 * Screen 10 — Basic Information Screen (Step 2 of 3).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BasicInformationScreen(
    userProfile: UserProfile,
    onBackClick: () -> Unit,
    onContinueClick: (age: Int, gender: String, primaryGoal: String, trackingGoals: Set<String>) -> Unit
) {
    var ageText by remember(userProfile.age) { mutableStateOf(userProfile.age.toString()) }
    var selectedGender by remember(userProfile.gender) { mutableStateOf(userProfile.gender) }
    var primaryGoal by remember(userProfile.primaryGoal) { mutableStateOf(userProfile.primaryGoal) }
    var selectedChips by remember(userProfile.trackingGoals) { mutableStateOf(userProfile.trackingGoals) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        DermaRhythmTopBar(title = "", onBackClick = onBackClick)
        SetupStepIndicator(currentStep = 2)
        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "A little more about you",
            style = MaterialTheme.typography.headlineLarge,
            color = DarkPurple
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Help personalize your gentle tracking focus.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedPurple
        )

        Spacer(modifier = Modifier.height(18.dp))

        LavenderTextField(
            value = ageText,
            onValueChange = { if (it.length <= 3 && it.all(Char::isDigit)) ageText = it },
            label = "Age",
            leadingIcon = Icons.Rounded.Badge,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = "Gender (optional)",
            style = MaterialTheme.typography.titleMedium,
            color = DarkPurple
        )
        Spacer(modifier = Modifier.height(8.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            AppConstants.GENDER_OPTIONS.forEach { option ->
                val selected = selectedGender == option
                FilterChip(
                    selected = selected,
                    onClick = { selectedGender = option },
                    label = { Text(option) },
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

        Spacer(modifier = Modifier.height(14.dp))
        LavenderTextField(
            value = primaryGoal,
            onValueChange = { primaryGoal = it },
            label = "Primary skin-tracking goal",
            leadingIcon = Icons.Rounded.AutoAwesome
        )

        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "What would you like to track?",
            style = MaterialTheme.typography.titleMedium,
            color = DarkPurple
        )
        Spacer(modifier = Modifier.height(8.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            AppConstants.TRACKING_GOALS.forEach { goal ->
                val selected = goal in selectedChips
                FilterChip(
                    selected = selected,
                    onClick = {
                        selectedChips = if (selected) selectedChips - goal else selectedChips + goal
                    },
                    label = { Text(goal) },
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

        Spacer(modifier = Modifier.height(28.dp))
        PrimaryLavenderButton(
            text = "Continue",
            onClick = {
                val age = ageText.toIntOrNull()?.coerceIn(10, 120) ?: userProfile.age
                onContinueClick(age, selectedGender, primaryGoal, selectedChips)
            }
        )
        Spacer(modifier = Modifier.height(12.dp))
    }
}
