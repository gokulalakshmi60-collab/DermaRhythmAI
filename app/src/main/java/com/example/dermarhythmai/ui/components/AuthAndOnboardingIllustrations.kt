package com.example.dermarhythmai.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.PastelPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftBlushLavender
import com.example.dermarhythmai.ui.theme.SoftLavender

private val GoldTiara = Color(0xFFE5BD66)
private val GoldTiaraHighlight = Color(0xFFFBE6A2)
private val SoftSkin = Color(0xFFFCE8EC)
private val SoftBlush = Color(0xFFF3B8CA)
private val HairPurpleDark = Color(0xFF563783)
private val HairPurpleMid = Color(0xFF7B56AF)

/**
 * Rounded purple square logo containing an elegant white letter "D"
 * with a small white leaf flourish.
 */
@Composable
fun PurpleDLeafLogo(
    modifier: Modifier = Modifier,
    size: Dp = 62.dp,
    letterSize: TextUnit = 36.sp
) {
    val shape = RoundedCornerShape(size * 0.28f)
    Box(
        modifier = modifier
            .size(size)
            .shadow(
                elevation = 6.dp,
                shape = shape,
                ambientColor = PrimaryPurple.copy(alpha = 0.25f),
                spotColor = PrimaryPurple.copy(alpha = 0.25f)
            )
            .clip(shape)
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
            color = PureWhite,
            modifier = Modifier.offset(x = (-2).dp)
        )
        Canvas(modifier = Modifier.size(size)) {
            val w = this.size.width
            val h = this.size.height
            val leaf = Path().apply {
                moveTo(w * 0.56f, h * 0.62f)
                quadraticTo(w * 0.78f, h * 0.42f, w * 0.78f, h * 0.24f)
                quadraticTo(w * 0.58f, h * 0.30f, w * 0.56f, h * 0.62f)
                close()
            }
            drawPath(leaf, color = PureWhite.copy(alpha = 0.90f))
            drawLine(
                color = PrimaryPurple.copy(alpha = 0.55f),
                start = Offset(w * 0.58f, h * 0.58f),
                end = Offset(w * 0.74f, h * 0.31f),
                strokeWidth = 1.2.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
    }
}

/**
 * Login & Create Account illustration:
 * Purple-haired princess with golden tiara & lavender dress applying skincare cream,
 * cute lavender-and-white cat, and skincare products inside a soft circular lavender background.
 */
@Composable
fun PrincessCreamAndCatIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = size.minDimension * 0.46f

        drawCircularLavenderBackdrop(cx, cy, r)

        // Princess centered-left
        val px = cx - r * 0.14f
        val py = cy + r * 0.04f
        drawPrincessBase(px, py, r * 0.90f)

        // Raised hand with cream jar/dab on cheek
        drawCircle(
            color = SoftSkin,
            radius = r * 0.10f,
            center = Offset(px + r * 0.26f, py + r * 0.02f)
        )
        // Cream dot on cheek
        drawCircle(
            color = PureWhite,
            radius = r * 0.055f,
            center = Offset(px + r * 0.18f, py - r * 0.02f)
        )

        // Skincare bottles beside princess (left)
        val bottleX = cx - r * 0.68f
        val bottleY = cy + r * 0.24f
        drawRoundRect(
            color = PastelPurple,
            topLeft = Offset(bottleX, bottleY),
            size = Size(r * 0.18f, r * 0.34f),
            cornerRadius = CornerRadius(r * 0.05f)
        )
        drawRoundRect(
            color = DarkPurple,
            topLeft = Offset(bottleX + r * 0.04f, bottleY - r * 0.08f),
            size = Size(r * 0.10f, r * 0.09f),
            cornerRadius = CornerRadius(r * 0.03f)
        )
        drawRoundRect(
            color = LavenderMist,
            topLeft = Offset(bottleX + r * 0.21f, bottleY + r * 0.12f),
            size = Size(r * 0.20f, r * 0.22f),
            cornerRadius = CornerRadius(r * 0.06f)
        )
        drawRoundRect(
            color = PrimaryPurple,
            topLeft = Offset(bottleX + r * 0.21f, bottleY + r * 0.08f),
            size = Size(r * 0.20f, r * 0.06f),
            cornerRadius = CornerRadius(r * 0.03f)
        )

        // Cute lavender-and-white cat on right
        drawLavenderWhiteCat(
            center = Offset(cx + r * 0.44f, cy + r * 0.34f),
            radius = r * 0.25f
        )
    }
}

/**
 * Forgot Password illustration:
 * Purple-haired princess with golden tiara & lavender dress holding a lavender envelope
 * with a small lock symbol, plus cute lavender cat inside a soft circular background.
 */
@Composable
fun PrincessEnvelopeLockIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = size.minDimension * 0.46f

        drawCircularLavenderBackdrop(cx, cy, r)
        drawPrincessBase(cx - r * 0.14f, cy + r * 0.02f, r * 0.88f)

        // Lavender envelope held in front
        val envW = r * 0.52f
        val envH = r * 0.34f
        val envLeft = cx - r * 0.32f
        val envTop = cy + r * 0.24f
        drawRoundRect(
            color = LavenderMist,
            topLeft = Offset(envLeft, envTop),
            size = Size(envW, envH),
            cornerRadius = CornerRadius(r * 0.06f)
        )
        drawRoundRect(
            color = PrimaryPurple,
            topLeft = Offset(envLeft, envTop),
            size = Size(envW, envH),
            cornerRadius = CornerRadius(r * 0.06f),
            style = Stroke(width = 2.dp.toPx())
        )
        val flap = Path().apply {
            moveTo(envLeft, envTop)
            lineTo(envLeft + envW / 2f, envTop + envH * 0.55f)
            lineTo(envLeft + envW, envTop)
        }
        drawPath(
            flap,
            color = PrimaryPurple,
            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
        // Small lock badge on envelope
        val lockCx = envLeft + envW / 2f
        val lockCy = envTop + envH * 0.58f
        drawCircle(color = PrimaryPurple, radius = r * 0.09f, center = Offset(lockCx, lockCy))
        drawArc(
            color = PureWhite,
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(lockCx - r * 0.035f, lockCy - r * 0.065f),
            size = Size(r * 0.07f, r * 0.06f),
            style = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round)
        )
        drawRoundRect(
            color = PureWhite,
            topLeft = Offset(lockCx - r * 0.045f, lockCy - r * 0.02f),
            size = Size(r * 0.09f, r * 0.065f),
            cornerRadius = CornerRadius(2.dp.toPx())
        )

        // Cute lavender cat beside princess
        drawLavenderWhiteCat(
            center = Offset(cx + r * 0.45f, cy + r * 0.34f),
            radius = r * 0.24f
        )
    }
}

/**
 * Onboarding Screen 1 illustration:
 * Princess holding a smartphone displaying a simple skin progress chart + cute cat + sparkles.
 */
@Composable
fun PrincessPhoneChartIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = size.minDimension * 0.46f

        drawCircularLavenderBackdrop(cx, cy, r)
        drawPrincessBase(cx - r * 0.16f, cy + r * 0.02f, r * 0.88f)

        // Smartphone on right-center
        val phoneW = r * 0.36f
        val phoneH = r * 0.56f
        val phoneLeft = cx + r * 0.16f
        val phoneTop = cy - r * 0.08f
        drawRoundRect(
            color = DarkPurple,
            topLeft = Offset(phoneLeft, phoneTop),
            size = Size(phoneW, phoneH),
            cornerRadius = CornerRadius(r * 0.07f)
        )
        drawRoundRect(
            color = LavenderMist,
            topLeft = Offset(phoneLeft + 3.dp.toPx(), phoneTop + 5.dp.toPx()),
            size = Size(phoneW - 6.dp.toPx(), phoneH - 10.dp.toPx()),
            cornerRadius = CornerRadius(r * 0.05f)
        )
        // Simple progress chart inside phone
        val chartPath = Path().apply {
            moveTo(phoneLeft + phoneW * 0.18f, phoneTop + phoneH * 0.68f)
            lineTo(phoneLeft + phoneW * 0.40f, phoneTop + phoneH * 0.52f)
            lineTo(phoneLeft + phoneW * 0.62f, phoneTop + phoneH * 0.56f)
            lineTo(phoneLeft + phoneW * 0.82f, phoneTop + phoneH * 0.32f)
        }
        drawPath(
            chartPath,
            color = PrimaryPurple,
            style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
        drawCircle(PrimaryPurple, radius = 2.8.dp.toPx(), center = Offset(phoneLeft + phoneW * 0.82f, phoneTop + phoneH * 0.32f))

        // Cute cat beside her
        drawLavenderWhiteCat(
            center = Offset(cx + r * 0.46f, cy + r * 0.44f),
            radius = r * 0.22f
        )
    }
}

/**
 * Onboarding Screen 2 illustration:
 * Princess holding a purple tablet displaying Day 1 & Day 10 previews, comparison arrow,
 * and a simple purple progress chart + cute lavender cat.
 */
@Composable
fun PrincessTabletCompareIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = size.minDimension * 0.46f

        drawCircularLavenderBackdrop(cx, cy, r)
        drawPrincessBase(cx - r * 0.20f, cy - r * 0.04f, r * 0.82f)

        // Purple tablet in foreground
        val tabW = r * 0.96f
        val tabH = r * 0.58f
        val tabLeft = cx - r * 0.34f
        val tabTop = cy + r * 0.14f
        drawRoundRect(
            color = PrimaryPurple,
            topLeft = Offset(tabLeft, tabTop),
            size = Size(tabW, tabH),
            cornerRadius = CornerRadius(r * 0.08f)
        )
        drawRoundRect(
            color = LavenderMist,
            topLeft = Offset(tabLeft + 4.dp.toPx(), tabTop + 4.dp.toPx()),
            size = Size(tabW - 8.dp.toPx(), tabH - 8.dp.toPx()),
            cornerRadius = CornerRadius(r * 0.06f)
        )

        // Day 1 & Day 10 face photo previews
        val cardW = tabW * 0.26f
        val cardH = tabH * 0.54f
        val d1Left = tabLeft + tabW * 0.08f
        val d10Left = tabLeft + tabW * 0.44f
        val cardTop = tabTop + tabH * 0.14f

        drawRoundRect(LavenderCard, Offset(d1Left, cardTop), Size(cardW, cardH), CornerRadius(6.dp.toPx()))
        drawCircle(SoftSkin, radius = cardW * 0.28f, center = Offset(d1Left + cardW / 2f, cardTop + cardH * 0.46f))

        // Comparison arrow
        drawLine(
            color = PrimaryPurple,
            start = Offset(d1Left + cardW + 4.dp.toPx(), cardTop + cardH / 2f),
            end = Offset(d10Left - 4.dp.toPx(), cardTop + cardH / 2f),
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )

        drawRoundRect(LavenderCard, Offset(d10Left, cardTop), Size(cardW, cardH), CornerRadius(6.dp.toPx()))
        drawCircle(SoftSkin, radius = cardW * 0.28f, center = Offset(d10Left + cardW / 2f, cardTop + cardH * 0.46f))

        // Simple purple chart bars on right side of tablet
        val chartLeft = tabLeft + tabW * 0.76f
        val heights = listOf(0.24f, 0.34f, 0.48f)
        heights.forEachIndexed { idx, frac ->
            val bx = chartLeft + idx * (tabW * 0.06f)
            val bh = tabH * frac
            drawRoundRect(
                color = PrimaryPurple,
                topLeft = Offset(bx, tabTop + tabH * 0.72f - bh),
                size = Size(tabW * 0.04f, bh),
                cornerRadius = CornerRadius(2.dp.toPx())
            )
        }

        // Cute cat on right
        drawLavenderWhiteCat(
            center = Offset(cx + r * 0.54f, cy + r * 0.46f),
            radius = r * 0.21f
        )
    }
}

/**
 * Onboarding Screen 3 illustration:
 * Princess writing reflections in a purple personal diary + cute cat + small mood calendar
 * displaying happy, neutral, and sad facial expressions.
 */
@Composable
fun PrincessDiaryMoodIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = size.minDimension * 0.46f

        drawCircularLavenderBackdrop(cx, cy, r)
        drawPrincessBase(cx - r * 0.16f, cy + r * 0.02f, r * 0.86f)

        // Purple personal diary open in front
        val bookW = r * 0.62f
        val bookH = r * 0.38f
        val bookLeft = cx - r * 0.38f
        val bookTop = cy + r * 0.26f
        drawRoundRect(
            color = PrimaryPurple,
            topLeft = Offset(bookLeft, bookTop),
            size = Size(bookW, bookH),
            cornerRadius = CornerRadius(r * 0.06f)
        )
        drawRoundRect(
            color = LavenderMist,
            topLeft = Offset(bookLeft + 4.dp.toPx(), bookTop + 4.dp.toPx()),
            size = Size(bookW - 8.dp.toPx(), bookH - 8.dp.toPx()),
            cornerRadius = CornerRadius(r * 0.04f)
        )
        // Pen diagonal
        drawLine(
            color = DarkPurple,
            start = Offset(bookLeft + bookW * 0.55f, bookTop + bookH * 0.55f),
            end = Offset(bookLeft + bookW * 0.85f, bookTop + bookH * 0.15f),
            strokeWidth = 2.6.dp.toPx(),
            cap = StrokeCap.Round
        )

        // Small mood calendar card top-right with happy, neutral, sad faces
        val calW = r * 0.56f
        val calH = r * 0.34f
        val calLeft = cx + r * 0.22f
        val calTop = cy - r * 0.42f
        drawRoundRect(
            color = LavenderMist,
            topLeft = Offset(calLeft, calTop),
            size = Size(calW, calH),
            cornerRadius = CornerRadius(r * 0.06f)
        )
        drawRoundRect(
            color = PrimaryPurple,
            topLeft = Offset(calLeft, calTop),
            size = Size(calW, calH * 0.26f),
            cornerRadius = CornerRadius(r * 0.06f)
        )
        val faceR = calW * 0.10f
        val faceY = calTop + calH * 0.62f
        // Happy, Neutral, Sad mini faces
        for (idx in 0..2) {
            val fx = calLeft + calW * (0.22f + idx * 0.28f)
            drawCircle(LavenderCard, radius = faceR, center = Offset(fx, faceY))
            drawCircle(DarkPurple, radius = 1.2.dp.toPx(), center = Offset(fx - faceR * 0.32f, faceY - faceR * 0.18f))
            drawCircle(DarkPurple, radius = 1.2.dp.toPx(), center = Offset(fx + faceR * 0.32f, faceY - faceR * 0.18f))
            when (idx) {
                0 -> drawArc(
                    DarkPurple, 15f, 150f, false,
                    Offset(fx - faceR * 0.45f, faceY + faceR * 0.05f),
                    Size(faceR * 0.9f, faceR * 0.45f),
                    style = Stroke(1.3.dp.toPx(), cap = StrokeCap.Round)
                )
                1 -> drawLine(
                    DarkPurple,
                    Offset(fx - faceR * 0.35f, faceY + faceR * 0.32f),
                    Offset(fx + faceR * 0.35f, faceY + faceR * 0.32f),
                    strokeWidth = 1.3.dp.toPx(),
                    cap = StrokeCap.Round
                )
                else -> drawArc(
                    DarkPurple, 195f, 150f, false,
                    Offset(fx - faceR * 0.45f, faceY + faceR * 0.22f),
                    Size(faceR * 0.9f, faceR * 0.45f),
                    style = Stroke(1.3.dp.toPx(), cap = StrokeCap.Round)
                )
            }
        }

        // Cute lavender-and-white cat
        drawLavenderWhiteCat(
            center = Offset(cx + r * 0.46f, cy + r * 0.36f),
            radius = r * 0.22f
        )
    }
}

private fun DrawScope.drawCircularLavenderBackdrop(cx: Float, cy: Float, r: Float) {
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(LavenderMist, LavenderCard),
            center = Offset(cx, cy),
            radius = r * 1.04f
        ),
        radius = r * 1.04f,
        center = Offset(cx, cy)
    )
    drawCircle(
        color = SoftLavender.copy(alpha = 0.65f),
        radius = r * 0.84f,
        center = Offset(cx, cy)
    )
    drawSparkleAccent(Offset(cx - r * 0.72f, cy - r * 0.42f), r * 0.07f, PrimaryPurple.copy(alpha = 0.55f))
    drawSparkleAccent(Offset(cx + r * 0.74f, cy - r * 0.36f), r * 0.08f, PrimaryPurple.copy(alpha = 0.50f))
    drawSparkleAccent(Offset(cx + r * 0.66f, cy + r * 0.14f), r * 0.05f, PastelPurple)
}

private fun DrawScope.drawPrincessBase(cx: Float, cy: Float, r: Float) {
    // Flowing purple hair
    drawOval(
        color = HairPurpleDark,
        topLeft = Offset(cx - r * 0.44f, cy - r * 0.64f),
        size = Size(r * 0.88f, r * 1.12f)
    )
    // Golden tiara
    val tiara = Path().apply {
        moveTo(cx - r * 0.20f, cy - r * 0.56f)
        lineTo(cx - r * 0.14f, cy - r * 0.71f)
        lineTo(cx - r * 0.06f, cy - r * 0.61f)
        lineTo(cx, cy - r * 0.76f)
        lineTo(cx + r * 0.06f, cy - r * 0.61f)
        lineTo(cx + r * 0.14f, cy - r * 0.71f)
        lineTo(cx + r * 0.20f, cy - r * 0.56f)
        close()
    }
    drawPath(
        tiara,
        brush = Brush.verticalGradient(listOf(GoldTiaraHighlight, GoldTiara))
    )
    drawCircle(PrimaryPurple, radius = r * 0.028f, center = Offset(cx, cy - r * 0.65f))

    // Lavender dress
    val dress = Path().apply {
        moveTo(cx - r * 0.46f, cy + r * 0.68f)
        quadraticTo(cx - r * 0.40f, cy + r * 0.24f, cx - r * 0.10f, cy + r * 0.24f)
        quadraticTo(cx, cy + r * 0.40f, cx + r * 0.10f, cy + r * 0.24f)
        quadraticTo(cx + r * 0.40f, cy + r * 0.24f, cx + r * 0.46f, cy + r * 0.68f)
        close()
    }
    drawPath(
        dress,
        brush = Brush.verticalGradient(listOf(PastelPurple, PrimaryPurple.copy(alpha = 0.9f)))
    )

    // Neck & face
    drawRoundRect(
        color = SoftSkin,
        topLeft = Offset(cx - r * 0.09f, cy + r * 0.12f),
        size = Size(r * 0.18f, r * 0.22f),
        cornerRadius = CornerRadius(r * 0.08f)
    )
    drawOval(
        color = SoftSkin,
        topLeft = Offset(cx - r * 0.28f, cy - r * 0.46f),
        size = Size(r * 0.56f, r * 0.70f)
    )

    // Hair bangs
    val bangs = Path().apply {
        moveTo(cx - r * 0.30f, cy - r * 0.16f)
        quadraticTo(cx - r * 0.34f, cy - r * 0.56f, cx, cy - r * 0.56f)
        quadraticTo(cx + r * 0.34f, cy - r * 0.56f, cx + r * 0.30f, cy - r * 0.16f)
        quadraticTo(cx + r * 0.08f, cy - r * 0.28f, cx, cy - r * 0.38f)
        quadraticTo(cx - r * 0.12f, cy - r * 0.26f, cx - r * 0.30f, cy - r * 0.16f)
        close()
    }
    drawPath(bangs, color = HairPurpleMid)

    // Serene eyes & blush & gentle smile
    for (side in listOf(-1f, 1f)) {
        drawArc(
            color = DarkPurple,
            startAngle = 10f,
            sweepAngle = 160f,
            useCenter = false,
            topLeft = Offset(cx + side * r * 0.12f - r * 0.065f, cy - r * 0.12f),
            size = Size(r * 0.13f, r * 0.06f),
            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
        )
        drawCircle(
            color = SoftBlush.copy(alpha = 0.55f),
            radius = r * 0.05f,
            center = Offset(cx + side * r * 0.17f, cy + r * 0.02f)
        )
    }
    drawArc(
        color = PrimaryPurple,
        startAngle = 15f,
        sweepAngle = 150f,
        useCenter = false,
        topLeft = Offset(cx - r * 0.06f, cy + r * 0.08f),
        size = Size(r * 0.12f, r * 0.06f),
        style = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round)
    )
}

private fun DrawScope.drawLavenderWhiteCat(center: Offset, radius: Float) {
    val cx = center.x
    val cy = center.y
    val leftEar = Path().apply {
        moveTo(cx - radius * 0.72f, cy - radius * 0.25f)
        lineTo(cx - radius * 0.85f, cy - radius * 1.02f)
        lineTo(cx - radius * 0.20f, cy - radius * 0.72f)
        close()
    }
    val rightEar = Path().apply {
        moveTo(cx + radius * 0.72f, cy - radius * 0.25f)
        lineTo(cx + radius * 0.85f, cy - radius * 1.02f)
        lineTo(cx + radius * 0.20f, cy - radius * 0.72f)
        close()
    }
    drawPath(leftEar, color = PureWhite)
    drawPath(rightEar, color = PureWhite)
    drawPath(leftEar, color = DarkPurple, style = Stroke(width = 1.6.dp.toPx(), join = StrokeJoin.Round))
    drawPath(rightEar, color = DarkPurple, style = Stroke(width = 1.6.dp.toPx(), join = StrokeJoin.Round))

    drawOval(
        color = PureWhite,
        topLeft = Offset(cx - radius, cy - radius * 0.85f),
        size = Size(radius * 2f, radius * 1.68f)
    )
    drawOval(
        color = DarkPurple,
        topLeft = Offset(cx - radius, cy - radius * 0.85f),
        size = Size(radius * 2f, radius * 1.68f),
        style = Stroke(width = 1.6.dp.toPx())
    )
    // Cute inner ears & ribbon
    drawCircle(SoftBlushLavender, radius = radius * 0.16f, center = Offset(cx - radius * 0.56f, cy - radius * 0.62f))
    drawCircle(SoftBlushLavender, radius = radius * 0.16f, center = Offset(cx + radius * 0.56f, cy - radius * 0.62f))

    // Eyes & tiny nose
    for (side in listOf(-1f, 1f)) {
        drawArc(
            color = DarkPurple,
            startAngle = 190f,
            sweepAngle = 160f,
            useCenter = false,
            topLeft = Offset(cx + side * radius * 0.34f - radius * 0.14f, cy - radius * 0.18f),
            size = Size(radius * 0.28f, radius * 0.16f),
            style = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round)
        )
    }
    drawCircle(PrimaryPurple, radius = radius * 0.08f, center = Offset(cx, cy + radius * 0.08f))
    // Lavender collar ribbon
    drawRoundRect(
        color = PastelPurple,
        topLeft = Offset(cx - radius * 0.42f, cy + radius * 0.66f),
        size = Size(radius * 0.84f, radius * 0.18f),
        cornerRadius = CornerRadius(radius * 0.09f)
    )
}

private fun DrawScope.drawSparkleAccent(center: Offset, radius: Float, color: Color) {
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
