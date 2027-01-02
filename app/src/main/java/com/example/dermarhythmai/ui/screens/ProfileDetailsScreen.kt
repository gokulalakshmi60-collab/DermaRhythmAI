package com.example.dermarhythmai.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddAPhoto
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.UserProfile
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.LavenderTextField
import com.example.dermarhythmai.ui.components.LocalPhotoImage
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.components.SetupStepIndicator
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.DateUtils
import com.example.dermarhythmai.util.LocalImageStorage
import com.example.dermarhythmai.util.Validators

/**
 * Screen 09 — Profile Details Screen (Step 1 of 3) with DatePicker and Android Photo Picker.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileDetailsScreen(
    userProfile: UserProfile,
    onBackClick: () -> Unit,
    onContinueClick: (fullName: String, preferredName: String, dob: String, avatarPath: String?) -> Unit
) {
    val context = LocalContext.current
    var fullName by remember(userProfile.fullName) { mutableStateOf(userProfile.fullName) }
    var preferredName by remember(userProfile.preferredName) { mutableStateOf(userProfile.preferredName) }
    var dateOfBirth by remember(userProfile.dateOfBirth) { mutableStateOf(userProfile.dateOfBirth) }
    var avatarPath by remember(userProfile.avatarPath) { mutableStateOf(userProfile.avatarPath) }
    var nameError by remember { mutableStateOf<String?>(null) }
    var showDatePicker by remember { mutableStateOf(false) }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            avatarPath = LocalImageStorage.copyUriToInternal(context, uri, prefix = "avatar")
        }
    }

    if (showDatePicker) {
        val pickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    pickerState.selectedDateMillis?.let { millis ->
                        dateOfBirth = DateUtils.parseEpochMillisToDateKey(millis)
                    }
                    showDatePicker = false
                }) {
                    Text("Select", color = PrimaryPurple)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel", color = DarkPurple)
                }
            }
        ) {
            DatePicker(state = pickerState)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DermaRhythmTopBar(title = "", onBackClick = onBackClick)
        SetupStepIndicator(currentStep = 1)
        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Tell us about you",
            style = MaterialTheme.typography.headlineLarge,
            color = DarkPurple,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        LavenderSurfaceCard(containerColor = LavenderMist) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        photoPicker.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LocalPhotoImage(
                    photoPath = avatarPath,
                    contentDescription = "Profile photo",
                    modifier = Modifier
                        .size(86.dp)
                        .clip(CircleShape)
                        .background(LavenderCard)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AddAPhoto,
                        contentDescription = "Add profile photo",
                        tint = PrimaryPurple,
                        modifier = Modifier.size(34.dp)
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Add profile photo",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium,
                    color = PrimaryPurple
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        LavenderTextField(
            value = fullName,
            onValueChange = { fullName = it; nameError = null },
            label = "Full Name",
            leadingIcon = Icons.Rounded.Person,
            errorText = nameError
        )
        Spacer(modifier = Modifier.height(12.dp))

        LavenderTextField(
            value = preferredName,
            onValueChange = { preferredName = it },
            label = "Preferred Name",
            leadingIcon = Icons.Rounded.Person
        )
        Spacer(modifier = Modifier.height(12.dp))

        LavenderTextField(
            value = DateUtils.formatDisplay(dateOfBirth),
            onValueChange = {},
            label = "Date of Birth",
            leadingIcon = Icons.Rounded.CalendarMonth,
            readOnly = true,
            trailingContent = {
                TextButton(onClick = { showDatePicker = true }) {
                    Text("Pick", color = PrimaryPurple)
                }
            }
        )

        Spacer(modifier = Modifier.height(26.dp))

        PrimaryLavenderButton(
            text = "Continue",
            onClick = {
                nameError = Validators.validateName(fullName)
                if (nameError == null) {
                    onContinueClick(fullName, preferredName, dateOfBirth, avatarPath)
                }
            }
        )
        Spacer(modifier = Modifier.height(12.dp))
    }
}
