package com.example.dermarhythmai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dermarhythmai.ui.components.LavenderTextField
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.components.PrincessCreamAndCatIllustration
import com.example.dermarhythmai.ui.components.PurpleDLeafLogo
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.DermaRhythmAITheme
import com.example.dermarhythmai.ui.theme.ErrorPlum
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.AppConstants
import com.example.dermarhythmai.util.Validators

/**
 * Screen 07 — Create Account Screen (Demo local salted-hash registration).
 */
@Composable
fun CreateAccountScreen(
    onBackClick: () -> Unit,
    onLoginLinkClick: () -> Unit,
    onRegisterSuccess: (fullName: String, email: String, password: String) -> Unit
) {
    var fullName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var showConfirm by remember { mutableStateOf(false) }
    var acceptedTerms by rememberSaveable { mutableStateOf(false) }
    var activePolicyDialog by remember { mutableStateOf<String?>(null) }

    var nameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passError by remember { mutableStateOf<String?>(null) }
    var confirmError by remember { mutableStateOf<String?>(null) }
    var termsError by remember { mutableStateOf<String?>(null) }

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
        // 1 & 2. Dark purple back arrow top-left + centered rounded purple D logo & title
        Box(modifier = Modifier.fillMaxWidth()) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.align(Alignment.TopStart)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    tint = DarkPurple
                )
            }
            Column(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                PurpleDLeafLogo(size = 54.dp, letterSize = 30.sp)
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

        Spacer(modifier = Modifier.height(8.dp))

        // 3 & 4. Princess applying cream + cute lavender cat in circular background
        PrincessCreamAndCatIllustration(
            modifier = Modifier.size(164.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 5. Large serif heading
        Text(
            text = "Create an account",
            style = MaterialTheme.typography.headlineLarge,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            color = DarkPurple,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(4.dp))

        // 6. Subtitle
        Text(
            text = "Begin your personal skin journey.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedPurple,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(14.dp))

        // 7 & 8. Four rounded input fields with purple icons & separate password toggles
        LavenderTextField(
            value = fullName,
            onValueChange = { fullName = it; nameError = null },
            label = "Full Name",
            leadingIcon = Icons.Rounded.Person,
            errorText = nameError
        )
        Spacer(modifier = Modifier.height(10.dp))

        LavenderTextField(
            value = email,
            onValueChange = { email = it; emailError = null },
            label = "Email Address",
            leadingIcon = Icons.Rounded.Email,
            errorText = emailError,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )
        Spacer(modifier = Modifier.height(10.dp))

        LavenderTextField(
            value = password,
            onValueChange = { password = it; passError = null },
            label = "Password",
            leadingIcon = Icons.Rounded.Lock,
            errorText = passError,
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingContent = {
                IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(
                        imageVector = if (showPassword) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                        contentDescription = "Toggle password",
                        tint = DarkPurple
                    )
                }
            }
        )
        Spacer(modifier = Modifier.height(10.dp))

        LavenderTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it; confirmError = null },
            label = "Confirm Password",
            leadingIcon = Icons.Rounded.Lock,
            errorText = confirmError,
            visualTransformation = if (showConfirm) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingContent = {
                IconButton(onClick = { showConfirm = !showConfirm }) {
                    Icon(
                        imageVector = if (showConfirm) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                        contentDescription = "Toggle confirm password",
                        tint = DarkPurple
                    )
                }
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 9 & 10. Checkbox with clickable Terms & Privacy Policy
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = acceptedTerms,
                onCheckedChange = { acceptedTerms = it; termsError = null },
                colors = CheckboxDefaults.colors(checkedColor = PrimaryPurple)
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "I agree to the ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = DarkPurple
                )
                Text(
                    text = "Terms",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = PrimaryPurple,
                        fontWeight = FontWeight.SemiBold,
                        textDecoration = TextDecoration.Underline
                    ),
                    modifier = Modifier.clickable { activePolicyDialog = "Terms of Use" }
                )
                Text(
                    text = " & ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = DarkPurple
                )
                Text(
                    text = "Privacy Policy",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = PrimaryPurple,
                        fontWeight = FontWeight.SemiBold,
                        textDecoration = TextDecoration.Underline
                    ),
                    modifier = Modifier.clickable { activePolicyDialog = "Privacy Policy" }
                )
            }
        }
        if (termsError != null) {
            Text(
                text = termsError.orEmpty(),
                style = MaterialTheme.typography.labelMedium,
                color = ErrorPlum,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 11. Full-width rounded purple Create Account button
        PrimaryLavenderButton(
            text = "Create Account",
            onClick = {
                nameError = Validators.validateName(fullName)
                emailError = Validators.validateEmail(email)
                passError = Validators.validateStrongPassword(password)
                confirmError = when {
                    confirmPassword.isEmpty() -> "Please confirm your password"
                    confirmPassword != password -> "Passwords do not match"
                    else -> null
                }
                termsError = if (!acceptedTerms) "Please accept the Terms & Privacy Policy" else null

                if (nameError == null && emailError == null && passError == null && confirmError == null && termsError == null) {
                    onRegisterSuccess(fullName.trim(), email.trim(), password)
                }
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = AppConstants.MOCK_AUTH_NOTICE,
            style = MaterialTheme.typography.labelSmall,
            color = MutedPurple,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        // 12. "Already have an account? Log In"
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(color = MutedPurple)) {
                    append("Already have an account? ")
                }
                withStyle(SpanStyle(color = PrimaryPurple, fontWeight = FontWeight.SemiBold)) {
                    append("Log In")
                }
            },
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.clickable(onClick = onLoginLinkClick)
        )

        Spacer(modifier = Modifier.height(10.dp))
    }

    if (activePolicyDialog != null) {
        val title = activePolicyDialog.orEmpty()
        AlertDialog(
            onDismissRequest = { activePolicyDialog = null },
            containerColor = LavenderMist,
            title = {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = DarkPurple
                )
            },
            text = {
                Text(
                    text = if (title == "Terms of Use") {
                        "DermaRhythm AI is an educational skincare & wellness companion. It does not provide medical diagnoses. In demo mode, your account and entries remain stored locally on this device."
                    } else {
                        "Your privacy matters. In demo mode, passwords and diary PINs are stored only as salted SHA-256 hashes on your device, never in plaintext, and no data is shared externally."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedPurple
                )
            },
            confirmButton = {
                TextButton(onClick = { activePolicyDialog = null }) {
                    Text("Close", color = PrimaryPurple, fontWeight = FontWeight.SemiBold)
                }
            }
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun CreateAccountScreenPreview() {
    DermaRhythmAITheme {
        CreateAccountScreen(
            onBackClick = {},
            onLoginLinkClick = {},
            onRegisterSuccess = { _, _, _ -> }
        )
    }
}
