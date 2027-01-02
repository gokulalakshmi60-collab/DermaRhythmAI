package com.example.dermarhythmai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.LavenderTextField
import com.example.dermarhythmai.ui.components.LavenderTextLink
import com.example.dermarhythmai.ui.components.PrincessEnvelopeLockIllustration
import com.example.dermarhythmai.ui.components.PurpleDLeafLogo
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.DermaRhythmAITheme
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.AppConstants
import com.example.dermarhythmai.util.Validators
import kotlinx.coroutines.delay

/**
 * Screen 08 — Forgot Password Screen (Honest demo-mode reset guidance).
 */
@Composable
fun ForgotPasswordScreen(
    onBackToLoginClick: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var showDemoNotice by remember { mutableStateOf(false) }

    LaunchedEffect(isLoading) {
        if (isLoading) {
            delay(850L)
            isLoading = false
            showDemoNotice = true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1, 2 & 3. Back arrow top-left + centered purple D-leaf logo + app name
        Box(modifier = Modifier.fillMaxWidth()) {
            IconButton(
                onClick = onBackToLoginClick,
                modifier = Modifier.align(Alignment.TopStart)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back to Login",
                    tint = DarkPurple
                )
            }
            Column(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                PurpleDLeafLogo(size = 56.dp, letterSize = 32.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = AppConstants.APP_NAME,
                    fontSize = 22.sp,
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Bold,
                    color = DarkPurple
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 4, 5 & 6. Princess holding lavender envelope with lock + cute lavender cat in circular background
        PrincessEnvelopeLockIllustration(
            modifier = Modifier.size(190.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // 7. Large dark purple serif heading
        Text(
            text = "Forgot password?",
            style = MaterialTheme.typography.headlineLarge,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            color = DarkPurple,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        // 8. Centered description
        Text(
            text = "Enter your email address to reset your password.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedPurple,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(18.dp))

        // 9. Rounded Email Address input field with envelope icon
        LavenderTextField(
            value = email,
            onValueChange = { email = it; emailError = null; showDemoNotice = false },
            label = "Email Address",
            leadingIcon = Icons.Rounded.Email,
            errorText = emailError,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 10. Full-width purple "Send Reset Link" button with loading state
        Button(
            onClick = {
                if (!isLoading) {
                    emailError = Validators.validateEmail(email)
                    if (emailError == null) {
                        showDemoNotice = false
                        isLoading = true
                    }
                }
            },
            enabled = !isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(27.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryPurple,
                contentColor = PureWhite,
                disabledContainerColor = PrimaryPurple.copy(alpha = 0.72f),
                disabledContentColor = PureWhite
            )
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = PureWhite,
                    strokeWidth = 2.dp
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text("Sending...", style = MaterialTheme.typography.labelLarge)
            } else {
                Text(
                    text = "Send Reset Link",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        if (showDemoNotice) {
            Spacer(modifier = Modifier.height(14.dp))
            LavenderSurfaceCard(containerColor = LavenderCard) {
                Text(
                    text = "Demo Mode Notice",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkPurple
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "No email was actually sent to \"$email\" because the backend reset service is not connected yet.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedPurple
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 11. Rounded lavender info card with purple lock icon
        LavenderSurfaceCard(containerColor = LavenderMist) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.Lock,
                    contentDescription = null,
                    tint = PrimaryPurple
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Keep your account safe",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkPurple
                    )
                    Text(
                        text = "Never share your password or reset code.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedPurple
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 12. Clickable "Back to Log In" near bottom
        LavenderTextLink(
            text = "Back to Log In",
            onClick = onBackToLoginClick
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ForgotPasswordScreenPreview() {
    DermaRhythmAITheme {
        ForgotPasswordScreen(onBackToLoginClick = {})
    }
}
