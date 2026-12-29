package com.example.dermarhythmai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay

// ============================================================================
// 1. DERMARHYTHM AI — COLOUR PALETTE & MATERIAL 3 THEME
// ============================================================================

val Ivory = Color(0xFF9BF4ED)          // Highlights & progress indicators
val Blush = Color(0xFFE9C7BE)          // Soft cards & feminine accents
val Sage = Color(0xFF9BABBE)           // Secondary elements
val Terracotta = Color(0xFFC0755A)     // Primary buttons & active highlights
val Cocoa = Color(0xFF5B3E32)          // Headings & readable primary text

// Supporting warm cream & pastel surface shades for balanced contrast
val CreamBackground = Color(0xFFFCE7DA)
val CreamSoft = Color(0xFFFFF5EE)
val CardSurface = Color(0xFFFFFDFA)
val BlushSoft = Color(0xFFF7E7E2)
val IvorySoft = Color(0xFFE2FAF7)
val SageSoft = Color(0xFFE9EEF4)
val TealAccent = Color(0xFF5EB4B7)
val DeepTeal = Color(0xFF2D6D72)
val RosyCheek = Color(0xFFE99A8E)
val SkinTone = Color(0xFFF9DEC9)
val GoldSparkle = Color(0xFFD8A464)
val CocoaSecondary = Color(0xFF7B5C4F)
val CocoaMuted = Color(0xFF9E8377)

private val DermaColorScheme = lightColorScheme(
    primary = Terracotta,
    onPrimary = Color.White,
    primaryContainer = Blush,
    onPrimaryContainer = Cocoa,
    secondary = Sage,
    onSecondary = Cocoa,
    secondaryContainer = IvorySoft,
    onSecondaryContainer = Cocoa,
    tertiary = Ivory,
    onTertiary = Cocoa,
    background = CreamBackground,
    onBackground = Cocoa,
    surface = CardSurface,
    onSurface = Cocoa,
    surfaceVariant = BlushSoft,
    onSurfaceVariant = CocoaSecondary,
    outline = Blush
)

private val DermaTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontStyle = FontStyle.Italic,
        fontSize = 30.sp,
        lineHeight = 36.sp,
        color = Cocoa
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        color = Cocoa
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = Cocoa
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 21.sp,
        color = CocoaSecondary
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 15.sp,
        color = Color.White
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        color = CocoaMuted
    )
)

@Composable
fun DermaRhythmTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DermaColorScheme,
        typography = DermaTypography,
        content = content
    )
}

// ============================================================================
// 2. NAVIGATION ROUTES (PHASE 1: SCREENS 01–04 + PHASE 2 LOGIN LANDING)
// ============================================================================

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object OnboardingSkinType : Screen("onboarding_skin_type")
    data object OnboardingTrackProgress : Screen("onboarding_track_progress")
    data object OnboardingDiary : Screen("onboarding_diary")
    data object LoginPlaceholder : Screen("login_placeholder")
}

// ============================================================================
// 3. MAIN ACTIVITY
// ============================================================================

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            DermaRhythmTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = CreamBackground
                ) {
                    DermaRhythmNavApp()
                }
            }
        }
    }
}

@Composable
fun DermaRhythmNavApp(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        enterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(320, easing = FastOutSlowInEasing)
            ) + fadeIn(tween(260))
        },
        exitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(320, easing = FastOutSlowInEasing)
            ) + fadeOut(tween(200))
        },
        popEnterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(320, easing = FastOutSlowInEasing)
            ) + fadeIn(tween(260))
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(320, easing = FastOutSlowInEasing)
            ) + fadeOut(tween(200))
        }
    ) {
        // Screen 01: Splash Screen
        composable(
            route = Screen.Splash.route,
            enterTransition = { fadeIn(tween(250)) },
            exitTransition = { fadeOut(tween(350)) }
        ) {
            SplashScreen(
                onLoadingComplete = {
                    navController.navigate(Screen.OnboardingSkinType.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // Screen 02: Onboarding — Know Your Skin Type
        composable(Screen.OnboardingSkinType.route) {
            OnboardingSkinTypeScreen(
                onNext = {
                    navController.navigate(Screen.OnboardingTrackProgress.route)
                },
                onSkip = {
                    navController.navigate(Screen.LoginPlaceholder.route) {
                        popUpTo(Screen.OnboardingSkinType.route) { inclusive = true }
                    }
                }
            )
        }

        // Screen 03: Onboarding — Track Your Skin Over Time
        composable(Screen.OnboardingTrackProgress.route) {
            OnboardingTrackProgressScreen(
                onBack = { navController.popBackStack() },
                onNext = {
                    navController.navigate(Screen.OnboardingDiary.route)
                },
                onSkip = {
                    navController.navigate(Screen.LoginPlaceholder.route) {
                        popUpTo(Screen.OnboardingSkinType.route) { inclusive = true }
                    }
                }
            )
        }

        // Screen 04: Onboarding — Your Personal Diary
        composable(Screen.OnboardingDiary.route) {
            OnboardingDiaryScreen(
                onBack = { navController.popBackStack() },
                onGetStarted = {
                    navController.navigate(Screen.LoginPlaceholder.route) {
                        popUpTo(Screen.OnboardingSkinType.route) { inclusive = true }
                    }
                },
                onSkip = {
                    navController.navigate(Screen.LoginPlaceholder.route) {
                        popUpTo(Screen.OnboardingSkinType.route) { inclusive = true }
                    }
                }
            )
        }

        // Phase 2 Placeholder: Login Landing
        composable(
            route = Screen.LoginPlaceholder.route,
            enterTransition = { fadeIn(tween(300)) }
        ) {
            Phase2LoginPlaceholderScreen(
                onReplayOnboarding = {
                    navController.navigate(Screen.OnboardingSkinType.route) {
                        popUpTo(Screen.LoginPlaceholder.route) { inclusive = true }
                    }
                },
                onReplaySplash = {
                    navController.navigate(Screen.Splash.route) {
                        popUpTo(Screen.LoginPlaceholder.route) { inclusive = true }
                    }
                }
            )
        }
    }
}

// ============================================================================
// 4. SCREEN 01 — SPLASH SCREEN
// ============================================================================

@Composable
fun SplashScreen(onLoadingComplete: () -> Unit) {
    var progressTarget by remember { mutableFloatStateOf(0f) }
    val animatedProgress by animateFloatAsState(
        targetValue = progressTarget,
        animationSpec = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
        label = "splash_progress"
    )

    var visible by remember { mutableFloatStateOf(0f) }
    val contentAlpha by animateFloatAsState(
        targetValue = visible,
        animationSpec = tween(durationMillis = 650),
        label = "splash_alpha"
    )
    val logoScale by animateFloatAsState(
        targetValue = if (visible > 0f) 1f else 0.85f,
        animationSpec = tween(durationMillis = 700, easing = FastOutSlowInEasing),
        label = "logo_scale"
    )

    LaunchedEffect(Unit) {
        visible = 1f
        progressTarget = 1f
        delay(2550L)
        onLoadingComplete()
    }

    SplashScreenContent(
        progress = animatedProgress,
        contentAlpha = contentAlpha,
        logoScale = logoScale
    )
}

@Composable
fun SplashScreenContent(
    progress: Float,
    contentAlpha: Float = 1f,
    logoScale: Float = 1f
) {
    val percent = (progress * 100).toInt().coerceIn(0, 100)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(CreamSoft, BlushSoft, CreamBackground)
                )
            )
    ) {
        // Decorative botanical corners
        BotanicalLeafCorner(
            modifier = Modifier
                .align(Alignment.TopStart)
                .size(130.dp)
                .alpha(0.9f)
        )
        BotanicalLeafCorner(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(120.dp)
                .alpha(0.75f),
            flipped = true
        )

        // Delicate peacock feather decoration on top right
        PeacockFeatherDecoration(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 36.dp, end = 12.dp)
                .size(width = 86.dp, height = 130.dp)
                .alpha(0.92f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp)
                .alpha(contentAlpha),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Sparkle crest
            Text(
                text = "✦   ❋   ✦",
                color = Terracotta,
                fontSize = 18.sp,
                letterSpacing = 4.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // D-shaped Botanical Leaf Logo
            DermaRhythmLogo(
                size = 94.dp,
                modifier = Modifier.scale(logoScale)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // App Name & Tagline
            Text(
                text = "DermaRhythm AI",
                style = MaterialTheme.typography.displaySmall,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(IvorySoft)
                    .border(1.dp, TealAccent.copy(alpha = 0.7f), RoundedCornerShape(50))
                    .padding(horizontal = 14.dp, vertical = 5.dp)
            ) {
                Text(
                    text = "Skin Condition Pattern Predictor",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Cocoa
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Custom Canvas Illustration: Princess-style girl + white cat + leaves
            SplashHeroIllustration(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(225.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Slogan
            Text(
                text = "Track  •  Analyse  •  Understand  •  Care",
                fontSize = 14.sp,
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Medium,
                color = Cocoa,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Animated Pill Progress Bar
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.86f)
                        .height(34.dp)
                        .shadow(2.dp, RoundedCornerShape(50))
                        .clip(RoundedCornerShape(50))
                        .background(CardSurface)
                        .border(1.8.dp, Terracotta, RoundedCornerShape(50)),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .fillMaxHeight()
                            .fillMaxWidth(progress.coerceIn(0f, 1f))
                            .clip(RoundedCornerShape(50))
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(Ivory, TealAccent)
                                )
                            )
                    )
                    Text(
                        text = "Loading… $percent%",
                        color = Cocoa,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Your gentle botanical skin journey",
                    style = MaterialTheme.typography.labelSmall,
                    color = CocoaSecondary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

// ============================================================================
// 5. SCREEN 02 — ONBOARDING: KNOW YOUR SKIN TYPE
// ============================================================================

@Composable
fun OnboardingSkinTypeScreen(
    onNext: () -> Unit,
    onSkip: () -> Unit
) {
    OnboardingPageScaffold(
        stepNumber = 1,
        totalSteps = 3,
        title = "Know Your Skin Type",
        description = "Discover whether your skin is normal, oily, dry, combination, or sensitive — and receive gentle, personalized skincare guidance.",
        primaryButtonLabel = "Next",
        onPrimaryClick = onNext,
        onSkipClick = onSkip,
        onBackClick = null,
        illustration = {
            OnboardingSkinTypeIllustration(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            )
        }
    )
}

// ============================================================================
// 6. SCREEN 03 — ONBOARDING: TRACK YOUR SKIN OVER TIME
// ============================================================================

@Composable
fun OnboardingTrackProgressScreen(
    onBack: () -> Unit,
    onNext: () -> Unit,
    onSkip: () -> Unit
) {
    OnboardingPageScaffold(
        stepNumber = 2,
        totalSteps = 3,
        title = "Track Your Skin Over Time",
        description = "Capture daily check-ins, compare photos side by side with GoCompare, and understand visible skin patterns with AI-assisted tracking.",
        primaryButtonLabel = "Next",
        onPrimaryClick = onNext,
        onSkipClick = onSkip,
        onBackClick = onBack,
        illustration = {
            OnboardingCalendarIllustration(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            )
        }
    )
}

// ============================================================================
// 7. SCREEN 04 — ONBOARDING: YOUR PERSONAL DIARY
// ============================================================================

@Composable
fun OnboardingDiaryScreen(
    onBack: () -> Unit,
    onGetStarted: () -> Unit,
    onSkip: () -> Unit
) {
    OnboardingPageScaffold(
        stepNumber = 3,
        totalSteps = 3,
        title = "Your Personal Diary",
        description = "Record daily skin notes, moods, sleep, water intake, and routines inside a private, password-protected journal crafted just for you.",
        primaryButtonLabel = "Get Started",
        onPrimaryClick = onGetStarted,
        onSkipClick = onSkip,
        onBackClick = onBack,
        illustration = {
            OnboardingDiaryIllustration(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            )
        }
    )
}

// ============================================================================
// 8. REUSABLE ONBOARDING LAYOUT SCAFFOLD
// ============================================================================

@Composable
private fun OnboardingPageScaffold(
    stepNumber: Int,
    totalSteps: Int,
    title: String,
    description: String,
    primaryButtonLabel: String,
    onPrimaryClick: () -> Unit,
    onSkipClick: () -> Unit,
    onBackClick: (() -> Unit)?,
    illustration: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(CreamSoft, CreamBackground)
                )
            )
    ) {
        BotanicalLeafCorner(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(120.dp)
                .alpha(0.45f),
            flipped = true
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Navigation Row: Back / Step badge / Skip
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (onBackClick != null) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(CardSurface)
                            .border(1.dp, Blush, RoundedCornerShape(14.dp))
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                            tint = Cocoa
                        )
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(IvorySoft)
                            .border(1.dp, Ivory, RoundedCornerShape(50))
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "0$stepNumber / 0$totalSteps",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Cocoa
                        )
                    }
                }

                TextButton(onClick = onSkipClick) {
                    Text(
                        text = "Skip",
                        color = Terracotta,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Illustration Section
            illustration()

            Spacer(modifier = Modifier.height(18.dp))

            // Soft Blush-Trimmed Content Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = CardSurface),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Blush.copy(alpha = 0.85f), RoundedCornerShape(24.dp))
                        .padding(horizontal = 24.dp, vertical = 26.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineMedium,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Small mini logo badge
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Spa,
                            contentDescription = null,
                            tint = TealAccent,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "DermaRhythm AI",
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Serif,
                            fontStyle = FontStyle.Italic,
                            color = CocoaMuted
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.height(22.dp))

            // Animated Progress Dots
            OnboardingProgressDots(
                currentStep = stepNumber,
                totalSteps = totalSteps
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Primary Terracotta Button
            DermaPrimaryButton(
                label = primaryButtonLabel,
                onClick = onPrimaryClick
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

// ============================================================================
// 9. PHASE 2 LANDING PLACEHOLDER (SO GET STARTED & SKIP WORK CLEANLY)
// ============================================================================

@Composable
fun Phase2LoginPlaceholderScreen(
    onReplayOnboarding: () -> Unit,
    onReplaySplash: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(CreamSoft, CreamBackground)
                )
            )
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        DermaRhythmLogo(size = 82.dp)

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(IvorySoft)
                .border(1.dp, Ivory, RoundedCornerShape(50))
                .padding(horizontal = 14.dp, vertical = 6.dp)
        ) {
            Text(
                text = "Phase 1 Complete ✓",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Cocoa
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Ready for Login & Profile",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(10.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = CardSurface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .border(1.dp, Blush, RoundedCornerShape(22.dp))
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Screens 01–04 and Compose Navigation are working! Next in Phase 2 we will add:\n\n" +
                        "• Screen 05 — Login\n" +
                        "• Screen 06 — Create Account\n" +
                        "• Screen 07 — Profile Details\n" +
                        "• Screen 08 — Basic Information\n" +
                        "• Screen 09 — Skin Type Selection\n" +
                        "• Screen 10 — Set Diary Password\n" +
                        "• Screen 11 — Forgot Password",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        DermaPrimaryButton(
            label = "Replay Onboarding",
            onClick = onReplayOnboarding
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onReplaySplash,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(16.dp),
            border = androidx.compose.foundation.BorderStroke(1.5.dp, Terracotta),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Cocoa)
        ) {
            Text(
                text = "Replay Splash Screen",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}

// ============================================================================
// 10. REUSABLE UI COMPONENTS
// ============================================================================

@Composable
private fun DermaPrimaryButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(16.dp),
        contentPadding = PaddingValues(horizontal = 24.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 3.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Terracotta,
            contentColor = Color.White
        )
    ) {
        Text(
            text = label,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun OnboardingProgressDots(
    currentStep: Int,
    totalSteps: Int
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (step in 1..totalSteps) {
            val isActive = step == currentStep
            val width by animateDpAsState(
                targetValue = if (isActive) 28.dp else 9.dp,
                animationSpec = tween(260),
                label = "dot_width"
            )
            Box(
                modifier = Modifier
                    .width(width)
                    .height(9.dp)
                    .clip(RoundedCornerShape(50))
                    .background(if (isActive) Terracotta else Blush)
            )
        }
    }
}

@Composable
private fun FloatingIconBadge(
    icon: ImageVector,
    backgroundColor: Color,
    tint: Color = Cocoa,
    size: Dp = 40.dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .shadow(3.dp, CircleShape)
            .clip(CircleShape)
            .background(backgroundColor)
            .border(1.2.dp, CardSurface, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(size * 0.52f)
        )
    }
}

// ============================================================================
// 11. CUSTOM JETPACK COMPOSE CANVAS LOGO & ILLUSTRATIONS
// ============================================================================

/**
 * Elegant D-shaped botanical leaf logo in Cocoa, Terracotta, and Ivory.
 */
@Composable
fun DermaRhythmLogo(
    size: Dp = 90.dp,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height

        // Soft Ivory circular backdrop
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Ivory.copy(alpha = 0.72f), BlushSoft)
            ),
            radius = w * 0.46f
        )

        // Outer Terracotta ring
        drawCircle(
            color = Terracotta,
            radius = w * 0.45f,
            style = Stroke(width = w * 0.03f)
        )

        // Blush inner arc accent
        drawArc(
            color = Blush,
            startAngle = 20f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(w * 0.14f, h * 0.14f),
            size = Size(w * 0.72f, h * 0.72f),
            style = Stroke(width = w * 0.025f, cap = StrokeCap.Round)
        )

        // D-shaped letter frame
        val dPath = Path().apply {
            moveTo(w * 0.34f, h * 0.26f)
            lineTo(w * 0.34f, h * 0.74f)
            lineTo(w * 0.50f, h * 0.74f)
            cubicTo(
                w * 0.68f, h * 0.74f,
                w * 0.74f, h * 0.62f,
                w * 0.74f, h * 0.50f
            )
            cubicTo(
                w * 0.74f, h * 0.38f,
                w * 0.68f, h * 0.26f,
                w * 0.50f, h * 0.26f
            )
            close()
        }
        drawPath(dPath, color = Terracotta.copy(alpha = 0.16f))
        drawPath(
            dPath,
            color = Cocoa,
            style = Stroke(width = w * 0.048f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )

        // Botanical leaf curving inside the D
        val leafPath = Path().apply {
            moveTo(w * 0.39f, h * 0.63f)
            cubicTo(w * 0.41f, h * 0.44f, w * 0.53f, h * 0.34f, w * 0.68f, h * 0.32f)
            cubicTo(w * 0.66f, h * 0.49f, w * 0.57f, h * 0.61f, w * 0.39f, h * 0.63f)
            close()
        }
        drawPath(leafPath, color = TealAccent)
        drawPath(leafPath, color = Cocoa, style = Stroke(width = w * 0.018f))

        // Leaf center vein
        drawLine(
            color = Cocoa,
            start = Offset(w * 0.40f, h * 0.62f),
            end = Offset(w * 0.65f, h * 0.35f),
            strokeWidth = w * 0.015f,
            cap = StrokeCap.Round
        )

        // Tiny sparkles
        drawSparkle(Offset(w * 0.76f, h * 0.24f), w * 0.06f, GoldSparkle)
        drawSparkle(Offset(w * 0.23f, h * 0.34f), w * 0.042f, Terracotta)
    }
}

/**
 * Delicate stylized peacock feather decoration in Sage, Teal, Ivory & Gold.
 */
@Composable
fun PeacockFeatherDecoration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Feather stem
        val stem = Path().apply {
            moveTo(w * 0.20f, h * 0.96f)
            quadraticTo(w * 0.48f, h * 0.58f, w * 0.72f, h * 0.12f)
        }
        drawPath(
            stem,
            color = Cocoa.copy(alpha = 0.55f),
            style = Stroke(width = w * 0.025f, cap = StrokeCap.Round)
        )

        // Soft outer feather plume barbs
        val outerPlume = Path().apply {
            moveTo(w * 0.42f, h * 0.64f)
            cubicTo(w * 0.18f, h * 0.38f, w * 0.36f, h * 0.04f, w * 0.76f, h * 0.05f)
            cubicTo(w * 0.96f, h * 0.28f, w * 0.80f, h * 0.58f, w * 0.42f, h * 0.64f)
            close()
        }
        drawPath(outerPlume, color = Sage.copy(alpha = 0.42f))

        // Inner feather teal oval
        drawOval(
            color = TealAccent.copy(alpha = 0.75f),
            topLeft = Offset(w * 0.42f, h * 0.10f),
            size = Size(w * 0.40f, h * 0.36f)
        )

        // Ivory luminous ring
        drawOval(
            color = Ivory.copy(alpha = 0.9f),
            topLeft = Offset(w * 0.48f, h * 0.15f),
            size = Size(w * 0.28f, h * 0.25f)
        )

        // Terracotta-gold halo & deep teal peacock eye
        drawOval(
            color = GoldSparkle.copy(alpha = 0.8f),
            topLeft = Offset(w * 0.53f, h * 0.20f),
            size = Size(w * 0.18f, h * 0.16f)
        )
        drawOval(
            color = DeepTeal,
            topLeft = Offset(w * 0.57f, h * 0.24f),
            size = Size(w * 0.10f, h * 0.09f)
        )
    }
}

/**
 * Subtle botanical leaf spray placed in corners.
 */
@Composable
fun BotanicalLeafCorner(
    modifier: Modifier = Modifier,
    flipped: Boolean = false
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val angle = if (flipped) 180f else 0f

        rotate(angle, pivot = Offset(w / 2f, h / 2f)) {
            val stem = Path().apply {
                moveTo(w * 0.06f, h * 0.06f)
                quadraticTo(w * 0.45f, h * 0.24f, w * 0.78f, h * 0.76f)
            }
            drawPath(
                stem,
                color = Sage.copy(alpha = 0.55f),
                style = Stroke(width = 3f, cap = StrokeCap.Round)
            )
            drawLeaf(Offset(w * 0.22f, h * 0.15f), w * 0.28f, h * 0.13f, -25f, Ivory.copy(alpha = 0.55f))
            drawLeaf(Offset(w * 0.18f, h * 0.30f), w * 0.25f, h * 0.12f, 52f, Blush.copy(alpha = 0.7f))
            drawLeaf(Offset(w * 0.44f, h * 0.34f), w * 0.26f, h * 0.12f, -20f, Sage.copy(alpha = 0.45f))
            drawLeaf(Offset(w * 0.38f, h * 0.50f), w * 0.24f, h * 0.11f, 58f, Ivory.copy(alpha = 0.45f))
        }
    }
}

/**
 * Screen 01 Hero Illustration: Cute princess-style girl with tiny crown,
 * white cat mascot, botanical leaves & sparkles.
 */
@Composable
fun SplashHeroIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f

        // Soft organic pastel backdrop
        drawOval(
            color = Blush.copy(alpha = 0.52f),
            topLeft = Offset(cx - w * 0.38f, h * 0.08f),
            size = Size(w * 0.76f, h * 0.80f)
        )
        drawCircle(
            color = Ivory.copy(alpha = 0.48f),
            radius = h * 0.30f,
            center = Offset(cx, h * 0.45f)
        )

        // Botanical side leaves
        drawLeaf(Offset(cx - w * 0.34f, h * 0.56f), w * 0.16f, h * 0.09f, -55f, Sage.copy(alpha = 0.65f))
        drawLeaf(Offset(cx - w * 0.32f, h * 0.65f), w * 0.15f, h * 0.08f, -25f, TealAccent.copy(alpha = 0.55f))
        drawLeaf(Offset(cx + w * 0.20f, h * 0.55f), w * 0.16f, h * 0.09f, 50f, Sage.copy(alpha = 0.65f))
        drawLeaf(Offset(cx + w * 0.18f, h * 0.65f), w * 0.15f, h * 0.08f, 25f, TealAccent.copy(alpha = 0.55f))

        // Ground shadow
        drawOval(
            color = Terracotta.copy(alpha = 0.15f),
            topLeft = Offset(cx - w * 0.30f, h * 0.82f),
            size = Size(w * 0.60f, h * 0.08f)
        )

        // Draw Princess-Style Girl
        drawCuteGirl(
            center = Offset(cx - w * 0.08f, h * 0.52f),
            unit = h * 0.0085f,
            withCrown = true
        )

        // Draw Cute White Cat Mascot beside her
        drawCuteWhiteCat(
            center = Offset(cx + w * 0.17f, h * 0.66f),
            unit = h * 0.0072f
        )

        // Floating sparkles
        drawSparkle(Offset(cx - w * 0.28f, h * 0.24f), 14f, Terracotta)
        drawSparkle(Offset(cx + w * 0.27f, h * 0.20f), 12f, TealAccent)
        drawSparkle(Offset(cx + w * 0.06f, h * 0.15f), 10f, GoldSparkle)
    }
}

/**
 * Screen 02 Illustration: Girl with floating skin-type icons (Droplet, Sun, Spa, Sparkle).
 */
@Composable
fun OnboardingSkinTypeIllustration(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w / 2f

            drawOval(
                color = Ivory.copy(alpha = 0.45f),
                topLeft = Offset(cx - w * 0.36f, h * 0.08f),
                size = Size(w * 0.72f, h * 0.80f)
            )
            drawCircle(
                color = Blush.copy(alpha = 0.55f),
                radius = h * 0.28f,
                center = Offset(cx, h * 0.49f)
            )
            drawCuteGirl(
                center = Offset(cx, h * 0.54f),
                unit = h * 0.0082f,
                withCrown = false
            )
            drawSparkle(Offset(cx - w * 0.26f, h * 0.20f), 13f, Terracotta)
            drawSparkle(Offset(cx + w * 0.28f, h * 0.22f), 11f, GoldSparkle)
        }

        // Skin-type floating icon badges
        FloatingIconBadge(
            icon = Icons.Rounded.WaterDrop,
            backgroundColor = IvorySoft,
            tint = DeepTeal,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 34.dp, top = 34.dp)
        )
        FloatingIconBadge(
            icon = Icons.Rounded.WbSunny,
            backgroundColor = BlushSoft,
            tint = Terracotta,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(end = 34.dp, top = 46.dp)
        )
        FloatingIconBadge(
            icon = Icons.Rounded.Spa,
            backgroundColor = SageSoft,
            tint = Cocoa,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 42.dp, bottom = 34.dp)
        )
        FloatingIconBadge(
            icon = Icons.Rounded.AutoAwesome,
            backgroundColor = IvorySoft,
            tint = Terracotta,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 42.dp, bottom = 36.dp)
        )
    }
}

/**
 * Screen 03 Illustration: Girl + skin tracking calendar card + rising progress line + cat.
 */
@Composable
fun OnboardingCalendarIllustration(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w / 2f

            drawOval(
                color = Blush.copy(alpha = 0.48f),
                topLeft = Offset(cx - w * 0.38f, h * 0.08f),
                size = Size(w * 0.76f, h * 0.80f)
            )

            // Calendar Card on the left
            val calLeft = cx - w * 0.33f
            val calTop = h * 0.22f
            val calW = w * 0.38f
            val calH = h * 0.48f

            drawRoundRect(
                color = CardSurface,
                topLeft = Offset(calLeft, calTop),
                size = Size(calW, calH),
                cornerRadius = CornerRadius(24f, 24f)
            )
            drawRoundRect(
                color = Cocoa,
                topLeft = Offset(calLeft, calTop),
                size = Size(calW, calH),
                cornerRadius = CornerRadius(24f, 24f),
                style = Stroke(width = 4f)
            )
            // Calendar header bar
            drawRoundRect(
                color = Terracotta,
                topLeft = Offset(calLeft, calTop),
                size = Size(calW, calH * 0.24f),
                cornerRadius = CornerRadius(20f, 20f)
            )
            // Calendar day dots
            val dotColors = listOf(Ivory, Blush, Sage, Terracotta, TealAccent, Ivory)
            for (row in 0..2) {
                for (col in 0..2) {
                    val dx = calLeft + calW * (0.24f + col * 0.26f)
                    val dy = calTop + calH * (0.42f + row * 0.20f)
                    drawCircle(
                        color = dotColors[(row * 3 + col) % dotColors.size],
                        radius = calW * 0.07f,
                        center = Offset(dx, dy)
                    )
                }
            }

            // Rising glow trend line overlay
            val trend = Path().apply {
                moveTo(calLeft + calW * 0.16f, calTop + calH * 0.82f)
                lineTo(calLeft + calW * 0.45f, calTop + calH * 0.62f)
                lineTo(calLeft + calW * 0.72f, calTop + calH * 0.56f)
                lineTo(calLeft + calW * 0.88f, calTop + calH * 0.36f)
            }
            drawPath(
                trend,
                color = Cocoa,
                style = Stroke(width = 4.5f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            // Girl + tiny white cat on the right
            drawCuteGirl(
                center = Offset(cx + w * 0.16f, h * 0.54f),
                unit = h * 0.0074f,
                withCrown = false
            )
            drawCuteWhiteCat(
                center = Offset(cx - w * 0.16f, h * 0.75f),
                unit = h * 0.0046f
            )

            drawSparkle(Offset(cx + w * 0.02f, h * 0.18f), 12f, Terracotta)
        }

        FloatingIconBadge(
            icon = Icons.Rounded.CalendarMonth,
            backgroundColor = IvorySoft,
            tint = Cocoa,
            size = 38.dp,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 36.dp, top = 28.dp)
        )
    }
}

/**
 * Screen 04 Illustration: Girl beside a botanical locked Personal Diary.
 */
@Composable
fun OnboardingDiaryIllustration(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w / 2f

            drawOval(
                color = Sage.copy(alpha = 0.32f),
                topLeft = Offset(cx - w * 0.38f, h * 0.08f),
                size = Size(w * 0.76f, h * 0.80f)
            )
            drawCircle(
                color = Blush.copy(alpha = 0.52f),
                radius = h * 0.28f,
                center = Offset(cx + w * 0.08f, h * 0.48f)
            )

            // Girl gently behind/left of diary
            drawCuteGirl(
                center = Offset(cx - w * 0.11f, h * 0.50f),
                unit = h * 0.0076f,
                withCrown = true
            )

            // Personal Diary book on right
            val bookLeft = cx + w * 0.03f
            val bookTop = h * 0.32f
            val bookW = w * 0.28f
            val bookH = h * 0.44f

            drawRoundRect(
                color = CardSurface,
                topLeft = Offset(bookLeft, bookTop),
                size = Size(bookW, bookH),
                cornerRadius = CornerRadius(18f, 18f)
            )
            // Terracotta spine
            drawRoundRect(
                color = Terracotta,
                topLeft = Offset(bookLeft, bookTop),
                size = Size(bookW * 0.20f, bookH),
                cornerRadius = CornerRadius(14f, 14f)
            )
            drawRoundRect(
                color = Cocoa,
                topLeft = Offset(bookLeft, bookTop),
                size = Size(bookW, bookH),
                cornerRadius = CornerRadius(18f, 18f),
                style = Stroke(width = 4f)
            )
            // Bookmark ribbon
            drawRect(
                color = Ivory,
                topLeft = Offset(bookLeft + bookW * 0.65f, bookTop),
                size = Size(bookW * 0.14f, bookH * 0.32f)
            )
            // Diary cover lines
            drawLine(
                color = Blush,
                start = Offset(bookLeft + bookW * 0.32f, bookTop + bookH * 0.56f),
                end = Offset(bookLeft + bookW * 0.84f, bookTop + bookH * 0.56f),
                strokeWidth = 5f,
                cap = StrokeCap.Round
            )
            drawLine(
                color = Blush,
                start = Offset(bookLeft + bookW * 0.36f, bookTop + bookH * 0.70f),
                end = Offset(bookLeft + bookW * 0.80f, bookTop + bookH * 0.70f),
                strokeWidth = 5f,
                cap = StrokeCap.Round
            )

            drawSparkle(Offset(cx + w * 0.24f, h * 0.22f), 13f, Terracotta)
            drawSparkle(Offset(cx - w * 0.29f, h * 0.26f), 11f, TealAccent)
        }

        FloatingIconBadge(
            icon = Icons.Rounded.Lock,
            backgroundColor = IvorySoft,
            tint = Cocoa,
            size = 40.dp,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 42.dp, bottom = 36.dp)
        )
    }
}

// ============================================================================
// 12. LOW-LEVEL CANVAS DRAWING HELPERS
// ============================================================================

private fun DrawScope.drawCuteGirl(
    center: Offset,
    unit: Float,
    withCrown: Boolean
) {
    val cx = center.x
    val cy = center.y

    // Long flowing cocoa hair back
    drawOval(
        color = Cocoa,
        topLeft = Offset(cx - 26f * unit, cy - 30f * unit),
        size = Size(52f * unit, 62f * unit)
    )

    // Hair bun
    drawCircle(
        color = Cocoa,
        radius = 11f * unit,
        center = Offset(cx, cy - 34f * unit)
    )

    // Tiny princess crown / botanical tiara
    if (withCrown) {
        val crown = Path().apply {
            moveTo(cx - 10f * unit, cy - 39f * unit)
            lineTo(cx - 7f * unit, cy - 49f * unit)
            lineTo(cx - 2f * unit, cy - 43f * unit)
            lineTo(cx, cy - 52f * unit)
            lineTo(cx + 2f * unit, cy - 43f * unit)
            lineTo(cx + 7f * unit, cy - 49f * unit)
            lineTo(cx + 10f * unit, cy - 39f * unit)
            close()
        }
        drawPath(crown, color = GoldSparkle)
        drawPath(crown, color = Cocoa, style = Stroke(width = 1.6f * unit, join = StrokeJoin.Round))
    }

    // Shoulders & soft terracotta dress
    val dress = Path().apply {
        moveTo(cx - 28f * unit, cy + 40f * unit)
        quadraticTo(cx - 24f * unit, cy + 12f * unit, cx, cy + 12f * unit)
        quadraticTo(cx + 24f * unit, cy + 12f * unit, cx + 28f * unit, cy + 40f * unit)
        close()
    }
    drawPath(dress, color = Terracotta)

    // Ivory-cream scalloped collar
    drawOval(
        color = CreamSoft,
        topLeft = Offset(cx - 10f * unit, cy + 10f * unit),
        size = Size(20f * unit, 10f * unit)
    )

    // Neck
    drawRect(
        color = SkinTone,
        topLeft = Offset(cx - 5f * unit, cy + 3f * unit),
        size = Size(10f * unit, 11f * unit)
    )

    // Face
    drawOval(
        color = SkinTone,
        topLeft = Offset(cx - 18f * unit, cy - 23f * unit),
        size = Size(36f * unit, 34f * unit)
    )

    // Soft side-parted bangs
    drawArc(
        color = Cocoa,
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(cx - 19f * unit, cy - 25f * unit),
        size = Size(38f * unit, 24f * unit)
    )

    // Leaf hair clip
    drawLeaf(Offset(cx + 10f * unit, cy - 22f * unit), 10f * unit, 6f * unit, -22f, Ivory)

    // Rosy blush cheeks
    drawOval(
        color = RosyCheek.copy(alpha = 0.52f),
        topLeft = Offset(cx - 15f * unit, cy - 3f * unit),
        size = Size(9f * unit, 5.5f * unit)
    )
    drawOval(
        color = RosyCheek.copy(alpha = 0.52f),
        topLeft = Offset(cx + 6f * unit, cy - 3f * unit),
        size = Size(9f * unit, 5.5f * unit)
    )

    // Happy closed curved eyes
    val leftEye = Path().apply {
        moveTo(cx - 11f * unit, cy - 7f * unit)
        quadraticTo(cx - 7.5f * unit, cy - 11f * unit, cx - 4f * unit, cy - 7f * unit)
    }
    val rightEye = Path().apply {
        moveTo(cx + 4f * unit, cy - 7f * unit)
        quadraticTo(cx + 7.5f * unit, cy - 11f * unit, cx + 11f * unit, cy - 7f * unit)
    }
    drawPath(leftEye, color = Cocoa, style = Stroke(width = 2.0f * unit, cap = StrokeCap.Round))
    drawPath(rightEye, color = Cocoa, style = Stroke(width = 2.0f * unit, cap = StrokeCap.Round))

    // Gentle smile
    val smile = Path().apply {
        moveTo(cx - 5f * unit, cy + 1f * unit)
        quadraticTo(cx, cy + 6f * unit, cx + 5f * unit, cy + 1f * unit)
    }
    drawPath(smile, color = Cocoa, style = Stroke(width = 1.9f * unit, cap = StrokeCap.Round))
}

private fun DrawScope.drawCuteWhiteCat(
    center: Offset,
    unit: Float
) {
    val cx = center.x
    val cy = center.y

    // Curled tail
    val tail = Path().apply {
        moveTo(cx + 16f * unit, cy + 18f * unit)
        cubicTo(
            cx + 30f * unit, cy + 12f * unit,
            cx + 30f * unit, cy - 6f * unit,
            cx + 20f * unit, cy - 10f * unit
        )
    }
    drawPath(tail, color = CardSurface, style = Stroke(width = 7f * unit, cap = StrokeCap.Round))
    drawPath(tail, color = Cocoa, style = Stroke(width = 1.8f * unit, cap = StrokeCap.Round))

    // Cat body
    drawOval(
        color = CardSurface,
        topLeft = Offset(cx - 17f * unit, cy - 4f * unit),
        size = Size(34f * unit, 30f * unit)
    )
    drawOval(
        color = Cocoa,
        topLeft = Offset(cx - 17f * unit, cy - 4f * unit),
        size = Size(34f * unit, 30f * unit),
        style = Stroke(width = 2.0f * unit)
    )

    // Ears
    val leftEar = Path().apply {
        moveTo(cx - 15f * unit, cy - 14f * unit)
        lineTo(cx - 13f * unit, cy - 30f * unit)
        lineTo(cx - 3f * unit, cy - 20f * unit)
        close()
    }
    val rightEar = Path().apply {
        moveTo(cx + 15f * unit, cy - 14f * unit)
        lineTo(cx + 13f * unit, cy - 30f * unit)
        lineTo(cx + 3f * unit, cy - 20f * unit)
        close()
    }
    drawPath(leftEar, color = CardSurface)
    drawPath(leftEar, color = Cocoa, style = Stroke(width = 1.9f * unit, join = StrokeJoin.Round))
    drawPath(rightEar, color = CardSurface)
    drawPath(rightEar, color = Cocoa, style = Stroke(width = 1.9f * unit, join = StrokeJoin.Round))

    // Pink inner ears
    val innerLeft = Path().apply {
        moveTo(cx - 13f * unit, cy - 17f * unit)
        lineTo(cx - 12f * unit, cy - 25f * unit)
        lineTo(cx - 6f * unit, cy - 19f * unit)
        close()
    }
    val innerRight = Path().apply {
        moveTo(cx + 13f * unit, cy - 17f * unit)
        lineTo(cx + 12f * unit, cy - 25f * unit)
        lineTo(cx + 6f * unit, cy - 19f * unit)
        close()
    }
    drawPath(innerLeft, color = Blush)
    drawPath(innerRight, color = Blush)

    // Cat head
    drawOval(
        color = CardSurface,
        topLeft = Offset(cx - 18f * unit, cy - 24f * unit),
        size = Size(36f * unit, 28f * unit)
    )
    drawOval(
        color = Cocoa,
        topLeft = Offset(cx - 18f * unit, cy - 24f * unit),
        size = Size(36f * unit, 28f * unit),
        style = Stroke(width = 2.0f * unit)
    )

    // Cat rosy cheeks
    drawOval(
        color = RosyCheek.copy(alpha = 0.5f),
        topLeft = Offset(cx - 14f * unit, cy - 9f * unit),
        size = Size(7f * unit, 4.5f * unit)
    )
    drawOval(
        color = RosyCheek.copy(alpha = 0.5f),
        topLeft = Offset(cx + 7f * unit, cy - 9f * unit),
        size = Size(7f * unit, 4.5f * unit)
    )

    // Cat eyes
    drawCircle(Cocoa, radius = 2.2f * unit, center = Offset(cx - 7f * unit, cy - 12f * unit))
    drawCircle(Cocoa, radius = 2.2f * unit, center = Offset(cx + 7f * unit, cy - 12f * unit))

    // Cute nose & smile
    drawCircle(Terracotta, radius = 1.8f * unit, center = Offset(cx, cy - 8f * unit))
    val mouth = Path().apply {
        moveTo(cx - 4f * unit, cy - 5f * unit)
        quadraticTo(cx - 2f * unit, cy - 2.5f * unit, cx, cy - 5.5f * unit)
        quadraticTo(cx + 2f * unit, cy - 2.5f * unit, cx + 4f * unit, cy - 5f * unit)
    }
    drawPath(mouth, color = Cocoa, style = Stroke(width = 1.5f * unit, cap = StrokeCap.Round))

    // Ivory collar + terracotta bell
    drawLine(
        color = Ivory,
        start = Offset(cx - 10f * unit, cy + 3f * unit),
        end = Offset(cx + 10f * unit, cy + 3f * unit),
        strokeWidth = 3.8f * unit,
        cap = StrokeCap.Round
    )
    drawCircle(Terracotta, radius = 3.0f * unit, center = Offset(cx, cy + 6f * unit))
}

private fun DrawScope.drawLeaf(
    topLeft: Offset,
    width: Float,
    height: Float,
    rotationDeg: Float,
    color: Color
) {
    rotate(rotationDeg, pivot = Offset(topLeft.x + width / 2f, topLeft.y + height / 2f)) {
        val leaf = Path().apply {
            moveTo(topLeft.x, topLeft.y + height / 2f)
            quadraticTo(topLeft.x + width / 2f, topLeft.y - height * 0.45f, topLeft.x + width, topLeft.y + height / 2f)
            quadraticTo(topLeft.x + width / 2f, topLeft.y + height * 1.45f, topLeft.x, topLeft.y + height / 2f)
            close()
        }
        drawPath(leaf, color = color)
    }
}

private fun DrawScope.drawSparkle(center: Offset, radius: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x + radius * 0.16f, center.y - radius * 0.16f, center.x + radius, center.y)
        quadraticTo(center.x + radius * 0.16f, center.y + radius * 0.16f, center.x, center.y + radius)
        quadraticTo(center.x - radius * 0.16f, center.y + radius * 0.16f, center.x - radius, center.y)
        quadraticTo(center.x - radius * 0.16f, center.y - radius * 0.16f, center.x, center.y - radius)
        close()
    }
    drawPath(path, color = color)
}

// ============================================================================
// 13. ANDROID STUDIO PREVIEWS
// ============================================================================

@Preview(showBackground = true, widthDp = 390, heightDp = 844, name = "Screen 01 — Splash")
@Composable
fun SplashScreenPreview() {
    DermaRhythmTheme {
        SplashScreenContent(progress = 0.62f, contentAlpha = 1f, logoScale = 1f)
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844, name = "Screen 02 — Know Your Skin Type")
@Composable
fun Onboarding1Preview() {
    DermaRhythmTheme {
        OnboardingSkinTypeScreen(onNext = {}, onSkip = {})
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844, name = "Screen 03 — Track Progress")
@Composable
fun Onboarding2Preview() {
    DermaRhythmTheme {
        OnboardingTrackProgressScreen(onBack = {}, onNext = {}, onSkip = {})
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844, name = "Screen 04 — Personal Diary")
@Composable
fun Onboarding3Preview() {
    DermaRhythmTheme {
        OnboardingDiaryScreen(onBack = {}, onGetStarted = {}, onSkip = {})
    }
}
