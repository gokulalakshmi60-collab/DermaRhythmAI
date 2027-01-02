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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.LavenderTextLink
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.ErrorPlum
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.ui.theme.SoftLilac
import com.example.dermarhythmai.util.Validators

/**
 * Screen 16 — Diary Password Protection Screen (supports PIN Setup & Verification).
 * PINs are hashed with salted SHA-256 and never stored in plain text.
 */
@Composable
fun DiaryPasswordScreen(
    isPinConfigured: Boolean,
    onBackClick: () -> Unit,
    onSetupPin: (String) -> Unit,
    onVerifyPin: (String) -> Boolean,
    onResetPin: () -> Unit,
    onUnlockedSuccess: () -> Unit
) {
    var pinValue by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf<String?>(null) }
    var showForgotDialog by remember { mutableStateOf(false) }

    if (showForgotDialog) {
        AlertDialog(
            onDismissRequest = { showForgotDialog = false },
            containerColor = LavenderMist,
            title = { Text("Reset diary PIN?", color = DarkPurple) },
            text = {
                Text(
                    "In demo mode, resetting clears the stored hashed PIN so you can set a new one.",
                    color = MutedPurple
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    onResetPin()
                    showForgotDialog = false
                    pinValue = ""
                }) { Text("Reset PIN", color = PrimaryPurple) }
            },
            dismissButton = {
                TextButton(onClick = { showForgotDialog = false }) { Text("Cancel", color = DarkPurple) }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DermaRhythmTopBar(title = "", onBackClick = onBackClick)

        Spacer(modifier = Modifier.height(18.dp))

        Box(
            modifier = Modifier
                .size(84.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(LavenderCard),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Rounded.Lock, contentDescription = null, tint = PrimaryPurple, modifier = Modifier.size(40.dp))
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = if (isPinConfigured) "Unlock your diary" else "Set your diary PIN",
            style = MaterialTheme.typography.headlineLarge,
            color = DarkPurple,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = if (isPinConfigured) {
                "Enter your 4-digit PIN to read private reflections."
            } else {
                "Create a 4-digit PIN to keep your personal skin diary private."
            },
            style = MaterialTheme.typography.bodyMedium,
            color = MutedPurple,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(26.dp))

        // Four rounded masked PIN boxes
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            for (i in 0 until 4) {
                val filled = i < pinValue.length
                Box(
                    modifier = Modifier
                        .size(58.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(if (filled) LavenderCard else SoftLilac),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (filled) "●" else "",
                        style = MaterialTheme.typography.headlineMedium,
                        color = PrimaryPurple
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = pinValue,
            onValueChange = { input ->
                if (input.length <= 4 && input.all(Char::isDigit)) {
                    pinValue = input
                    errorText = null
                }
            },
            label = { Text("4-digit PIN") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PrimaryPurple,
                unfocusedBorderColor = LavenderCard,
                focusedTextColor = DarkPurple,
                unfocusedTextColor = DarkPurple
            ),
            modifier = Modifier.fillMaxWidth(0.75f)
        )

        if (errorText != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = errorText.orEmpty(),
                style = MaterialTheme.typography.labelMedium,
                color = ErrorPlum
            )
        }

        Spacer(modifier = Modifier.height(22.dp))

        PrimaryLavenderButton(
            text = if (isPinConfigured) "Unlock Diary" else "Save PIN & Continue",
            onClick = {
                val validation = Validators.validatePin(pinValue)
                if (validation != null) {
                    errorText = validation
                } else if (isPinConfigured) {
                    if (onVerifyPin(pinValue)) {
                        onUnlockedSuccess()
                    } else {
                        errorText = "Incorrect PIN. Please try again."
                    }
                } else {
                    onSetupPin(pinValue)
                    onUnlockedSuccess()
                }
            }
        )

        if (isPinConfigured) {
            Spacer(modifier = Modifier.height(8.dp))
            LavenderTextLink(text = "Forgot PIN?", onClick = { showForgotDialog = true })
        }

        Spacer(modifier = Modifier.height(20.dp))

        LavenderSurfaceCard(containerColor = LavenderMist) {
            Text(
                text = "Privacy note",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = DarkPurple
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Your PIN is stored locally using a salted SHA-256 hash — never as plain text.",
                style = MaterialTheme.typography.bodyMedium,
                color = MutedPurple
            )
        }
    }
}
