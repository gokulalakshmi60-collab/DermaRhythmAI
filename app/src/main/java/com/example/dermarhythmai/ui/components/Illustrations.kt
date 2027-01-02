package com.example.dermarhythmai.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dermarhythmai.data.model.MoodType
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.PastelPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftBlushLavender
import com.example.dermarhythmai.ui.theme.SoftLavender

/**
 * Centered elegant "D" logo inside a rounded purple square (Matches Screen 01, 02 & 06).
 */
@Composable
fun RoundedSquareDLogo(
    modifier: Modifier = Modifier,
    size: Dp = 74.dp,
    letterSize: TextUnit = 42.sp
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(size * 0.28f))
            .background(
                Brush.linearGradient(
                    colors = listOf(PrimaryPurple, DarkPurple)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "D",
            fontSize = letterSize,
            fontFamily = FontFamily.Serif,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Bold,
            color = PureWhite
        )
    }
}

/**
 * Simplified princess with purple hair and a cute lavender cat inside a soft circular background.
 */
@Composable
fun PrincessAndCatIllustration(
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = size.minDimension * 0.44f

        // Soft lavender circular illustration backdrop
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(LavenderMist, LavenderCard),
                center = Offset(cx, cy),
                radius = r * 1.06f
            ),
            radius = r * 1.06f,
            center = Offset(cx, cy)
        )
        drawCircle(
            color = SoftLavender.copy(alpha = 0.72f),
            radius = r * 0.88f,
            center = Offset(cx, cy)
        )

        // Subtle sparkle accents
        drawSparkle(Offset(cx - r * 0.72f, cy - r * 0.34f), r * 0.075f, PrimaryPurple.copy(alpha = 0.65f))
        drawSparkle(Offset(cx + r * 0.72f, cy - r * 0.40f), r * 0.085f, PrimaryPurple.copy(alpha = 0.55f))
        drawSparkle(Offset(cx + r * 0.58f, cy + r * 0.42f), r * 0.055f, PastelPurple)

        // Princess purple hair
        drawOval(
            color = DarkPurple,
            topLeft = Offset(cx - r * 0.58f, cy - r * 0.72f),
            size = Size(r * 1.16f, r * 1.42f)
        )

        // Dainty crown / tiara
        val tiara = Path().apply {
            moveTo(cx - r * 0.22f, cy - r * 0.64f)
            lineTo(cx - r * 0.16f, cy - r * 0.80f)
            lineTo(cx - r * 0.07f, cy - r * 0.69f)
            lineTo(cx, cy - r * 0.86f)
            lineTo(cx + r * 0.07f, cy - r * 0.69f)
            lineTo(cx + r * 0.16f, cy - r * 0.80f)
            lineTo(cx + r * 0.22f, cy - r * 0.64f)
            close()
        }
        drawPath(tiara, color = PastelPurple)
        drawCircle(PrimaryPurple, radius = r * 0.032f, center = Offset(cx, cy - r * 0.74f))

        // Neck
        drawRoundRect(
            color = SoftBlushLavender,
            topLeft = Offset(cx - r * 0.13f, cy + r * 0.14f),
            size = Size(r * 0.26f, r * 0.34f),
            cornerRadius = CornerRadius(r * 0.10f)
        )

        // Dress
        val dress = Path().apply {
            moveTo(cx - r * 0.60f, cy + r * 0.75f)
            quadraticTo(cx - r * 0.54f, cy + r * 0.28f, cx - r * 0.13f, cy + r * 0.28f)
            quadraticTo(cx, cy + r * 0.50f, cx + r * 0.13f, cy + r * 0.28f)
            quadraticTo(cx + r * 0.54f, cy + r * 0.28f, cx + r * 0.60f, cy + r * 0.75f)
            close()
        }
        drawPath(
            path = dress,
            brush = Brush.verticalGradient(
                colors = listOf(PastelPurple, PrimaryPurple.copy(alpha = 0.88f)),
                startY = cy + r * 0.28f,
                endY = cy + r * 0.75f
            )
        )

        // Face
        drawOval(
            color = SoftBlushLavender,
            topLeft = Offset(cx - r * 0.37f, cy - r * 0.56f),
            size = Size(r * 0.74f, r * 0.96f)
        )

        // Fringe
        val fringe = Path().apply {
            moveTo(cx - r * 0.42f, cy - r * 0.14f)
            quadraticTo(cx - r * 0.56f, cy - r * 0.74f, cx, cy - r * 0.70f)
            quadraticTo(cx + r * 0.51f, cy - r * 0.71f, cx + r * 0.40f, cy - r * 0.22f)
            quadraticTo(cx + r * 0.12f, cy - r * 0.32f, cx, cy - r * 0.48f)
            quadraticTo(cx - r * 0.19f, cy - r * 0.22f, cx - r * 0.42f, cy - r * 0.14f)
            close()
        }
        drawPath(fringe, color = DarkPurple)

        // Closed smiling eyes
        for (side in listOf(-1f, 1f)) {
            drawArc(
                color = DarkPurple,
                startAngle = 10f,
                sweepAngle = 160f,
                useCenter = false,
                topLeft = Offset(cx + side * r * 0.165f - r * 0.09f, cy - r * 0.12f),
                size = Size(r * 0.18f, r * 0.08f),
                style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round)
            )
            drawCircle(
                color = PastelPurple.copy(alpha = 0.50f),
                radius = r * 0.068f,
                center = Offset(cx + side * r * 0.24f, cy + r * 0.05f)
            )
        }

        // Smile
        drawArc(
            color = PrimaryPurple,
            startAngle = 15f,
            sweepAngle = 150f,
            useCenter = false,
            topLeft = Offset(cx - r * 0.08f, cy + r * 0.12f),
            size = Size(r * 0.16f, r * 0.08f),
            style = Stroke(width = 2.1.dp.toPx(), cap = StrokeCap.Round)
        )

        // Small hair flower
        val flowerX = cx - r * 0.34f
        val flowerY = cy - r * 0.44f
        for (i in 0..5) {
            rotate(degrees = i * 60f, pivot = Offset(flowerX, flowerY)) {
                drawOval(
                    color = SoftLavender,
                    topLeft = Offset(flowerX - r * 0.048f, flowerY - r * 0.145f),
                    size = Size(r * 0.096f, r * 0.145f)
                )
            }
        }
        drawCircle(PrimaryPurple, radius = r * 0.042f, center = Offset(flowerX, flowerY))

        // Cute lavender cat companion
        drawCuteCatFace(
            center = Offset(cx - r * 0.38f, cy + r * 0.48f),
            radius = r * 0.27f,
            bodyColor = LavenderCard,
            strokeWidth = 2.dp.toPx(),
            happySparkle = false
        )
    }
}

/**
 * Reusable cute cat badge (congratulatory state when tasks are complete, gentle state otherwise).
 */
@Composable
fun CuteCatBadge(
    modifier: Modifier = Modifier,
    badgeSize: Dp = 96.dp,
    celebrating: Boolean = false
) {
    Canvas(modifier = modifier.size(badgeSize)) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        drawCircle(
            color = LavenderCard,
            radius = size.minDimension * 0.46f,
            center = Offset(cx, cy)
        )
        drawCuteCatFace(
            center = Offset(cx, cy + size.minDimension * 0.04f),
            radius = size.minDimension * 0.26f,
            bodyColor = LavenderMist,
            strokeWidth = 2.dp.toPx(),
            happySparkle = celebrating
        )
        if (celebrating) {
            drawSparkle(Offset(cx - size.width * 0.30f, cy - size.height * 0.26f), size.minDimension * 0.075f, PrimaryPurple)
            drawSparkle(Offset(cx + size.width * 0.31f, cy - size.height * 0.24f), size.minDimension * 0.085f, PrimaryPurple)
            drawSparkle(Offset(cx + size.width * 0.24f, cy + size.height * 0.30f), size.minDimension * 0.055f, PastelPurple)
        }
    }
}

/**
 * Face scanning frame guide used on Onboarding Screen 03 & Start Skin Check Screen 13.
 */
@Composable
fun FaceScanGuideFrame(
    modifier: Modifier = Modifier,
    showCornerGuides: Boolean = true
) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val faceW = size.minDimension * 0.56f
        val faceH = size.minDimension * 0.72f
        val cornerLen = size.minDimension * 0.13f
        val stroke = 3.5.dp.toPx()

        if (showCornerGuides) {
            val pad = size.minDimension * 0.08f
            val l = pad
            val t = pad
            val r = size.width - pad
            val b = size.height - pad
            // Top-left
            drawLine(PrimaryPurple, Offset(l, t + cornerLen), Offset(l, t + 16f), stroke, StrokeCap.Round)
            drawLine(PrimaryPurple, Offset(l + 16f, t), Offset(l + cornerLen, t), stroke, StrokeCap.Round)
            // Top-right
            drawLine(PrimaryPurple, Offset(r - cornerLen, t), Offset(r - 16f, t), stroke, StrokeCap.Round)
            drawLine(PrimaryPurple, Offset(r, t + 16f), Offset(r, t + cornerLen), stroke, StrokeCap.Round)
            // Bottom-left
            drawLine(PrimaryPurple, Offset(l, b - cornerLen), Offset(l, b - 16f), stroke, StrokeCap.Round)
            drawLine(PrimaryPurple, Offset(l + 16f, b), Offset(l + cornerLen, b), stroke, StrokeCap.Round)
            // Bottom-right
            drawLine(PrimaryPurple, Offset(r - cornerLen, b), Offset(r - 16f, b), stroke, StrokeCap.Round)
            drawLine(PrimaryPurple, Offset(r, b - 16f), Offset(r, b - cornerLen), stroke, StrokeCap.Round)
        }

        // Soft face oval silhouette
        drawOval(
            color = SoftLavender.copy(alpha = 0.75f),
            topLeft = Offset(cx - faceW / 2f, cy - faceH / 2f),
            size = Size(faceW, faceH)
        )
        drawOval(
            color = PrimaryPurple.copy(alpha = 0.55f),
            topLeft = Offset(cx - faceW / 2f, cy - faceH / 2f),
            size = Size(faceW, faceH),
            style = Stroke(width = 2.dp.toPx())
        )
        // Friendly minimal eyes and smile inside guide
        for (side in listOf(-1f, 1f)) {
            drawCircle(
                color = DarkPurple.copy(alpha = 0.65f),
                radius = faceW * 0.045f,
                center = Offset(cx + side * faceW * 0.20f, cy - faceH * 0.08f)
            )
        }
        drawArc(
            color = PrimaryPurple.copy(alpha = 0.7f),
            startAngle = 15f,
            sweepAngle = 150f,
            useCenter = false,
            topLeft = Offset(cx - faceW * 0.14f, cy + faceH * 0.08f),
            size = Size(faceW * 0.28f, faceH * 0.12f),
            style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round)
        )
        drawSparkle(Offset(cx + faceW * 0.44f, cy - faceH * 0.40f), faceW * 0.11f, PrimaryPurple)
    }
}

/**
 * Simple lavender skincare bottles illustration for Morning & Night routine cards.
 */
@Composable
fun SkincareBottlesIllustration(
    modifier: Modifier = Modifier,
    isNight: Boolean = false
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val primary = if (isNight) DarkPurple else PrimaryPurple
        val secondary = if (isNight) PrimaryPurple.copy(alpha = 0.7f) else PastelPurple

        // Soft base shadow pill
        drawRoundRect(
            color = primary.copy(alpha = 0.12f),
            topLeft = Offset(w * 0.10f, h * 0.80f),
            size = Size(w * 0.80f, h * 0.10f),
            cornerRadius = CornerRadius(h * 0.05f)
        )

        // Bottle 1 (Tall cleanser)
        drawRoundRect(
            color = LavenderMist,
            topLeft = Offset(w * 0.16f, h * 0.30f),
            size = Size(w * 0.24f, h * 0.52f),
            cornerRadius = CornerRadius(14f)
        )
        drawRoundRect(
            color = primary,
            topLeft = Offset(w * 0.22f, h * 0.18f),
            size = Size(w * 0.12f, h * 0.14f),
            cornerRadius = CornerRadius(6f)
        )
        drawRoundRect(
            color = secondary.copy(alpha = 0.45f),
            topLeft = Offset(w * 0.20f, h * 0.46f),
            size = Size(w * 0.16f, h * 0.20f),
            cornerRadius = CornerRadius(8f)
        )

        // Bottle 2 (Jar moisturizer)
        drawRoundRect(
            color = secondary,
            topLeft = Offset(w * 0.45f, h * 0.52f),
            size = Size(w * 0.26f, h * 0.30f),
            cornerRadius = CornerRadius(14f)
        )
        drawRoundRect(
            color = primary,
            topLeft = Offset(w * 0.47f, h * 0.45f),
            size = Size(w * 0.22f, h * 0.09f),
            cornerRadius = CornerRadius(8f)
        )

        // Bottle 3 (Dropper serum)
        drawRoundRect(
            color = LavenderMist,
            topLeft = Offset(w * 0.74f, h * 0.40f),
            size = Size(w * 0.16f, h * 0.42f),
            cornerRadius = CornerRadius(12f)
        )
        drawRoundRect(
            color = DarkPurple,
            topLeft = Offset(w * 0.78f, h * 0.28f),
            size = Size(w * 0.08f, h * 0.14f),
            cornerRadius = CornerRadius(6f)
        )

        drawSparkle(Offset(w * 0.55f, h * 0.22f), h * 0.08f, primary)
    }
}

/**
 * Cute expressive purple face icon drawn with Compose Canvas for all 6 moods.
 */
@Composable
fun MoodFaceIcon(
    mood: MoodType,
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
    faceColor: Color = LavenderMist,
    strokeColor: Color = DarkPurple
) {
    Canvas(modifier = modifier.size(size)) {
        val cx = this.size.width / 2f
        val cy = this.size.height / 2f
        val r = this.size.minDimension * 0.44f
        val stroke = (this.size.minDimension * 0.055f).coerceAtLeast(1.8f)

        drawCircle(faceColor, radius = r, center = Offset(cx, cy))
        drawCircle(strokeColor.copy(alpha = 0.25f), radius = r, center = Offset(cx, cy), style = Stroke(stroke * 0.7f))

        when (mood) {
            MoodType.HAPPY -> {
                for (s in listOf(-1f, 1f)) {
                    drawArc(
                        strokeColor, 190f, 160f, false,
                        Offset(cx + s * r * 0.34f - r * 0.14f, cy - r * 0.24f),
                        Size(r * 0.28f, r * 0.20f),
                        style = Stroke(stroke, cap = StrokeCap.Round)
                    )
                }
                drawArc(
                    PrimaryPurple, 10f, 160f, false,
                    Offset(cx - r * 0.32f, cy + r * 0.06f),
                    Size(r * 0.64f, r * 0.36f),
                    style = Stroke(stroke, cap = StrokeCap.Round)
                )
            }
            MoodType.CALM -> {
                for (s in listOf(-1f, 1f)) {
                    drawLine(
                        strokeColor,
                        Offset(cx + s * r * 0.46f, cy - r * 0.12f),
                        Offset(cx + s * r * 0.18f, cy - r * 0.12f),
                        stroke, StrokeCap.Round
                    )
                }
                drawArc(
                    PrimaryPurple, 20f, 140f, false,
                    Offset(cx - r * 0.24f, cy + r * 0.10f),
                    Size(r * 0.48f, r * 0.22f),
                    style = Stroke(stroke, cap = StrokeCap.Round)
                )
            }
            MoodType.NEUTRAL -> {
                for (s in listOf(-1f, 1f)) {
                    drawCircle(strokeColor, r * 0.09f, Offset(cx + s * r * 0.32f, cy - r * 0.14f))
                }
                drawLine(
                    PrimaryPurple,
                    Offset(cx - r * 0.26f, cy + r * 0.24f),
                    Offset(cx + r * 0.26f, cy + r * 0.24f),
                    stroke, StrokeCap.Round
                )
            }
            MoodType.SAD -> {
                for (s in listOf(-1f, 1f)) {
                    drawCircle(strokeColor, r * 0.09f, Offset(cx + s * r * 0.32f, cy - r * 0.14f))
                }
                drawArc(
                    PrimaryPurple, 200f, 140f, false,
                    Offset(cx - r * 0.26f, cy + r * 0.18f),
                    Size(r * 0.52f, r * 0.28f),
                    style = Stroke(stroke, cap = StrokeCap.Round)
                )
            }
            MoodType.STRESSED -> {
                for (s in listOf(-1f, 1f)) {
                    drawLine(
                        strokeColor,
                        Offset(cx + s * r * 0.44f, cy - r * 0.24f),
                        Offset(cx + s * r * 0.16f, cy - r * 0.10f),
                        stroke, StrokeCap.Round
                    )
                    drawCircle(strokeColor, r * 0.075f, Offset(cx + s * r * 0.30f, cy - r * 0.02f))
                }
                val wave = Path().apply {
                    moveTo(cx - r * 0.30f, cy + r * 0.26f)
                    quadraticTo(cx - r * 0.15f, cy + r * 0.14f, cx, cy + r * 0.26f)
                    quadraticTo(cx + r * 0.15f, cy + r * 0.38f, cx + r * 0.30f, cy + r * 0.26f)
                }
                drawPath(wave, PrimaryPurple, style = Stroke(stroke, cap = StrokeCap.Round))
            }
            MoodType.TIRED -> {
                for (s in listOf(-1f, 1f)) {
                    drawArc(
                        strokeColor, 10f, 160f, false,
                        Offset(cx + s * r * 0.32f - r * 0.15f, cy - r * 0.16f),
                        Size(r * 0.30f, r * 0.16f),
                        style = Stroke(stroke, cap = StrokeCap.Round)
                    )
                }
                drawCircle(
                    color = PrimaryPurple.copy(alpha = 0.7f),
                    radius = r * 0.13f,
                    center = Offset(cx, cy + r * 0.26f),
                    style = Stroke(stroke * 0.9f)
                )
            }
        }
    }
}

private fun DrawScope.drawSparkle(center: Offset, radius: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x, center.y, center.x + radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y + radius)
        quadraticTo(center.x, center.y, center.x - radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y - radius)
        close()
    }
    drawPath(path, color = color)
}

private fun DrawScope.drawCuteCatFace(
    center: Offset,
    radius: Float,
    bodyColor: Color,
    strokeWidth: Float,
    happySparkle: Boolean
) {
    val leftEar = Path().apply {
        moveTo(center.x - radius, center.y)
        lineTo(center.x - radius * 0.92f, center.y - radius * 1.30f)
        lineTo(center.x - radius * 0.08f, center.y - radius * 0.56f)
        close()
    }
    val rightEar = Path().apply {
        moveTo(center.x + radius, center.y)
        lineTo(center.x + radius * 0.92f, center.y - radius * 1.30f)
        lineTo(center.x + radius * 0.08f, center.y - radius * 0.56f)
        close()
    }
    drawPath(leftEar, color = bodyColor)
    drawPath(rightEar, color = bodyColor)

    val innerLeft = Path().apply {
        moveTo(center.x - radius * 0.76f, center.y - radius * 0.34f)
        lineTo(center.x - radius * 0.70f, center.y - radius * 0.98f)
        lineTo(center.x - radius * 0.28f, center.y - radius * 0.54f)
        close()
    }
    val innerRight = Path().apply {
        moveTo(center.x + radius * 0.76f, center.y - radius * 0.34f)
        lineTo(center.x + radius * 0.70f, center.y - radius * 0.98f)
        lineTo(center.x + radius * 0.28f, center.y - radius * 0.54f)
        close()
    }
    drawPath(innerLeft, color = SoftBlushLavender)
    drawPath(innerRight, color = SoftBlushLavender)

    drawOval(
        color = bodyColor,
        topLeft = Offset(center.x - radius * 1.08f, center.y - radius * 0.80f),
        size = Size(radius * 2.16f, radius * 1.62f)
    )

    for (side in listOf(-1f, 1f)) {
        drawArc(
            color = DarkPurple,
            startAngle = 190f,
            sweepAngle = 160f,
            useCenter = false,
            topLeft = Offset(center.x + side * radius * 0.42f - radius * 0.18f, center.y - radius * 0.22f),
            size = Size(radius * 0.36f, radius * 0.24f),
            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
        )
        drawCircle(
            color = PastelPurple.copy(alpha = if (happySparkle) 0.6f else 0.38f),
            radius = radius * 0.14f,
            center = Offset(center.x + side * radius * 0.60f, center.y + radius * 0.18f)
        )
    }

    drawCircle(
        color = PrimaryPurple,
        radius = radius * 0.085f,
        center = Offset(center.x, center.y + radius * 0.10f)
    )
    drawArc(
        color = DarkPurple,
        startAngle = 15f,
        sweepAngle = 150f,
        useCenter = false,
        topLeft = Offset(center.x - radius * 0.16f, center.y + radius * 0.12f),
        size = Size(radius * 0.32f, radius * 0.18f),
        style = Stroke(width = strokeWidth * 0.85f, cap = StrokeCap.Round)
    )
}
