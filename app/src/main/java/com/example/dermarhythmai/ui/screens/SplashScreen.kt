package com.example.dermarhythmai.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dermarhythmai.R
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.DermaRhythmAITheme
import com.example.dermarhythmai.ui.theme.PastelPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftLavender
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * Screen 01 — Splash Screen for DermaRhythm AI.
 *
 * Uses `R.drawable.splash_screen` as the responsive splash background without
 * distortion or unwanted cropping, overlays a smooth 0% -> 100% animated loading
 * bar over 3 seconds in place of the static indicator, and triggers automatic
 * navigation upon completion.
 */
@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {
    val fadeAlpha = remember { Animatable(0f) }
    val progressAnim = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        launch {
            fadeAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 400, easing = FastOutSlowInEasing)
            )
        }
        // Smooth 0% -> 100% loading over 3 seconds
        progressAnim.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 3000, easing = FastOutSlowInEasing)
        )
        delay(120L)
        onSplashFinished()
    }

    val progressPercent = (progressAnim.value * 100f).roundToInt().coerceIn(0, 100)

    // Full-screen edge-to-edge splash container
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .alpha(fadeAlpha.value)
    ) {
        Image(
            painter = painterResource(id = R.drawable.splash_screen),
            contentDescription = "DermaRhythm AI splash screen",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )

        // Covers the static "Loading... 60%" bar in the asset and renders the
        // smooth dynamic 0% -> 100% loading bar in its exact position.
        val barWidth = maxWidth * 0.68f
        val barHeight = (maxHeight * 0.036f).coerceIn(26.dp, 36.dp)
        val barTopOffset = maxHeight * 0.844f

        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = barTopOffset)
                .width(barWidth + 12.dp)
                .height(barHeight + 12.dp)
                .clip(RoundedCornerShape(50))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFEBE0FC),
                            Color(0xFFE6D8FB)
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            DynamicSplashLoadingBar(
                progressFraction = progressAnim.value,
                progressPercent = progressPercent,
                modifier = Modifier
                    .width(barWidth)
                    .height(barHeight)
            )
        }
    }
}

@Composable
private fun DynamicSplashLoadingBar(
    progressFraction: Float,
    progressPercent: Int,
    modifier: Modifier = Modifier
) {
    val pillShape = RoundedCornerShape(50)
    val safeFraction = progressFraction.coerceIn(0f, 1f)

    Box(
        modifier = modifier
            .shadow(
                elevation = 4.dp,
                shape = pillShape,
                ambientColor = DarkPurple.copy(alpha = 0.25f),
                spotColor = DarkPurple.copy(alpha = 0.25f)
            )
            .clip(pillShape)
            .background(PureWhite)
            .border(
                width = 1.6.dp,
                color = DarkPurple,
                shape = pillShape
            )
            .padding(2.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        // Inner track
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(pillShape)
                .background(SoftLavender)
        ) {
            // Animated purple gradient fill
            if (safeFraction > 0f) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(safeFraction)
                        .clip(pillShape)
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    PastelPurple,
                                    PrimaryPurple,
                                    DarkPurple
                                )
                            )
                        )
                )
            }
        }

        // Centered percentage label with readable contrast across 0% -> 100%
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            val labelColor = if (progressPercent >= 46) PureWhite else DarkPurple
            Text(
                text = "Loading... $progressPercent%",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = labelColor
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun SplashScreenPreview() {
    DermaRhythmAITheme {
        SplashScreen(onSplashFinished = {})
    }
}
