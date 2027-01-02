package com.example.dermarhythmai.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dermarhythmai.R
import com.example.dermarhythmai.ui.components.DermaLogo
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.DermaRhythmAITheme
import com.example.dermarhythmai.ui.theme.ErrorPlum
import com.example.dermarhythmai.ui.theme.InputBackground
import com.example.dermarhythmai.ui.theme.InputBorder
import com.example.dermarhythmai.ui.theme.PlaceholderText
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.AppConstants
import com.example.dermarhythmai.util.Validators
import kotlinx.coroutines.delay

/**
 * Screen 06 — Login Screen for DermaRhythm AI.
 *
 * Recreates the reference design with:
 * - Subtle #F5EFFF lavender gradient background
 * - Rounded purple D-leaf logo (`R.drawable.derma_logo`) & bold serif "DermaRhythm AI"
 * - Blended princess, skincare & cute cat illustration (`R.drawable.login_illustration`)
 * - "Welcome back!" serif heading & "Continue your skin journey." subtitle
 * - Rounded #FCF8FF Email & Password fields with outlined icons & visibility toggle
 * - Remember me checkbox & Forgot password? link
 * - Full-width #7951B1 Log In button with loading state & duplicate-tap guard
 * - "New here? Create an account" link
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LoginScreen(
    rememberedEmail: String,
    onForgotPasswordClick: () -> Unit,
    onCreateAccountClick: () -> Unit,
    onAttemptLogin: (email: String, password: String, rememberMe: Boolean) -> Result<Unit>,
    onLoginSuccess: () -> Unit,
    @Suppress("UNUSED_PARAMETER") onContinueAsGuestClick: () -> Unit = {}
) {
    var email by rememberSaveable { mutableStateOf(rememberedEmail) }
    var password by rememberSaveable { mutableStateOf("") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    var rememberMe by rememberSaveable { mutableStateOf(rememberedEmail.isNotBlank()) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var authError by remember { mutableStateOf<String?>(null) }
    var isLoggingIn by remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current

    fun submitLogin() {
        if (isLoggingIn) return
        val eErr = Validators.validateEmail(email)
        val pErr = Validators.validatePassword(password)
        emailError = eErr
        passwordError = pErr
        authError = null
        if (eErr == null && pErr == null) {
            isLoggingIn = true
        }
    }

    LaunchedEffect(isLoggingIn) {
        if (isLoggingIn) {
            delay(350L)
            val result = onAttemptLogin(email, password, rememberMe)
            isLoggingIn = false
            if (result.isSuccess) {
                onLoginSuccess()
            } else {
                authError = result.exceptionOrNull()?.message
                    ?: "Unable to sign in with these demo credentials."
            }
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        SoftLavender,
                        Color(0xFFF0E7FE),
                        Color(0xFFECE0FD),
                        SoftLavender
                    )
                )
            )
    ) {
        val isCompact = maxHeight < 740.dp
        val illustrationHeight = if (isCompact) 210.dp else 258.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(if (isCompact) 14.dp else 24.dp))

            // 1. Centered rounded purple D-leaf logo (78 × 66 dp)
            DermaLogo(
                width = 78.dp,
                height = 66.dp,
                cornerRadius = 18.dp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 2. Application Name: "DermaRhythm AI"
            Text(
                text = AppConstants.APP_NAME,
                fontSize = 29.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.2).sp,
                color = DarkPurple,
                textAlign = TextAlign.Center,
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(if (isCompact) 10.dp else 14.dp))

            // 3. Princess & Cat Illustration blended into the lavender background
            Image(
                painter = painterResource(id = R.drawable.login_illustration),
                contentDescription = "Princess applying skincare cream with cute lavender cat",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .height(illustrationHeight)
                    .aspectRatio(700f / 605f)
                    .graphicsLayer(compositingStrategy = CompositingStrategy.Offscreen)
                    .drawWithContent {
                        drawContent()
                        // Soft radial edge fade so no rectangular edge is visible
                        drawRect(
                            brush = Brush.radialGradient(
                                0.0f to Color.Black,
                                0.86f to Color.Black,
                                1.0f to Color.Transparent
                            ),
                            blendMode = BlendMode.DstIn
                        )
                    }
            )

            Spacer(modifier = Modifier.height(if (isCompact) 10.dp else 18.dp))

            // 4. Welcome Heading & Subtitle
            Text(
                text = "Welcome back!",
                fontSize = if (isCompact) 36.sp else 40.sp,
                lineHeight = 44.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                color = DarkPurple,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Continue your skin journey.",
                fontSize = 19.sp,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Normal,
                color = DarkPurple,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(if (isCompact) 18.dp else 24.dp))

            // 5. Rounded Email Input Field
            LoginRoundedInputField(
                value = email,
                onValueChange = { email = it; emailError = null; authError = null },
                placeholder = "Email address",
                leadingIcon = Icons.Outlined.Email,
                isError = emailError != null,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                )
            )
            if (emailError != null) {
                Text(
                    text = emailError.orEmpty(),
                    style = MaterialTheme.typography.labelMedium,
                    color = ErrorPlum,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 12.dp, top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 6. Rounded Password Input Field
            LoginRoundedInputField(
                value = password,
                onValueChange = { password = it; passwordError = null; authError = null },
                placeholder = "Password",
                leadingIcon = Icons.Outlined.Lock,
                isError = passwordError != null,
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        focusManager.clearFocus()
                        submitLogin()
                    }
                ),
                trailingContent = {
                    IconButton(
                        onClick = { passwordVisible = !passwordVisible },
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                            contentDescription = "Toggle password visibility",
                            tint = DarkPurple,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            )
            if (passwordError != null) {
                Text(
                    text = passwordError.orEmpty(),
                    style = MaterialTheme.typography.labelMedium,
                    color = ErrorPlum,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 12.dp, top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 7. Remember me & Forgot password? Row
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { rememberMe = !rememberMe }
                        .padding(vertical = 4.dp, horizontal = 2.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (rememberMe) PrimaryPurple else Color.Transparent)
                            .border(
                                width = 1.6.dp,
                                color = if (rememberMe) PrimaryPurple else DarkPurple,
                                shape = RoundedCornerShape(6.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (rememberMe) {
                            Text(
                                text = "✓",
                                color = PureWhite,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Remember me",
                        fontSize = 15.5.sp,
                        color = DarkPurple
                    )
                }

                Text(
                    text = "Forgot password?",
                    fontSize = 15.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PrimaryPurple,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(onClick = onForgotPasswordClick)
                        .padding(vertical = 4.dp, horizontal = 4.dp)
                )
            }

            if (authError != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = authError.orEmpty(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = ErrorPlum,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 8. Full-width Log In Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(PrimaryPurple, Color(0xFF6E47A6))
                        )
                    )
                    .clickable(enabled = !isLoggingIn, onClick = ::submitLogin),
                contentAlignment = Alignment.Center
            ) {
                if (isLoggingIn) {
                    CircularProgressIndicator(
                        color = PureWhite,
                        strokeWidth = 2.2.dp,
                        modifier = Modifier.size(22.dp)
                    )
                } else {
                    Text(
                        text = "Log In",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = PureWhite
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 9. "New here? Create an account"
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = DarkPurple)) {
                        append("New here? ")
                    }
                    withStyle(
                        SpanStyle(
                            color = PrimaryPurple,
                            fontWeight = FontWeight.Bold,
                            textDecoration = TextDecoration.Underline
                        )
                    ) {
                        append("Create an account")
                    }
                },
                fontSize = 16.5.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onCreateAccountClick)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun LoginRoundedInputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: ImageVector,
    isError: Boolean,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    trailingContent: (@Composable () -> Unit)? = null
) {
    val shape = RoundedCornerShape(18.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clip(shape)
            .background(InputBackground)
            .border(
                width = 1.dp,
                color = if (isError) ErrorPlum else InputBorder,
                shape = shape
            )
            .padding(start = 16.dp, end = if (trailingContent != null) 4.dp else 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = leadingIcon,
            contentDescription = null,
            tint = DarkPurple,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Box(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            if (value.isEmpty()) {
                Text(
                    text = placeholder,
                    fontSize = 17.sp,
                    color = PlaceholderText,
                    maxLines = 1
                )
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(
                    fontSize = 17.sp,
                    color = DarkPurple,
                    fontFamily = FontFamily.SansSerif
                ),
                cursorBrush = SolidColor(PrimaryPurple),
                visualTransformation = visualTransformation,
                keyboardOptions = keyboardOptions,
                keyboardActions = keyboardActions,
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (trailingContent != null) {
            trailingContent()
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun LoginScreenPreview() {
    DermaRhythmAITheme {
        LoginScreen(
            rememberedEmail = "",
            onForgotPasswordClick = {},
            onCreateAccountClick = {},
            onAttemptLogin = { _, _, _ -> Result.success(Unit) },
            onLoginSuccess = {}
        )
    }
}
