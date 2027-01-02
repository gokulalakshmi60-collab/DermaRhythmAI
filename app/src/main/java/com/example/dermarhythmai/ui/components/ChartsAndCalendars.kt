package com.example.dermarhythmai.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.MoodType
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PastelPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.DateUtils
import com.example.dermarhythmai.util.LocalImageStorage

/**
 * Three-dot onboarding indicator used on Screens 03, 04, and 05.
 */
@Composable
fun OnboardingDots(
    selectedIndex: Int,
    totalCount: Int = 3,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(totalCount) { idx ->
            val active = idx == selectedIndex
            Box(
                modifier = Modifier
                    .height(8.dp)
                    .width(if (active) 24.dp else 8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(if (active) PrimaryPurple else PastelPurple.copy(alpha = 0.6f))
            )
        }
    }
}

/**
 * Three-step profile setup progress indicator used on Screens 09, 10, and 11.
 */
@Composable
fun SetupStepIndicator(
    currentStep: Int,
    totalSteps: Int = 3,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (step in 1..totalSteps) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(if (step <= currentStep) PrimaryPurple else LavenderCard)
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Step $currentStep of $totalSteps",
            style = MaterialTheme.typography.labelMedium,
            color = MutedPurple
        )
    }
}

/**
 * Segmented 7 / 30 / 90 Days filter bar used on Trends & Correlation screens.
 */
@Composable
fun TimeRangeFilterBar(
    selectedDays: Int,
    onSelectDays: (Int) -> Unit,
    modifier: Modifier = Modifier,
    options: List<Int> = listOf(7, 30, 90)
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(LavenderCard)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        options.forEach { days ->
            val selected = days == selectedDays
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(18.dp))
                    .background(if (selected) PrimaryPurple else Color.Transparent)
                    .clickable { onSelectDays(days) }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "$days Days",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                    color = if (selected) PureWhite else DarkPurple
                )
            }
        }
    }
}

/**
 * Reusable single-series purple bar chart drawn with Compose Canvas.
 */
@Composable
fun PurpleBarChart(
    labels: List<String>,
    values: List<Float>,
    maxValue: Float,
    modifier: Modifier = Modifier,
    barColor: Color = PrimaryPurple,
    height: Dp = 170.dp
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
        ) {
            if (values.isEmpty()) return@Canvas
            val safeMax = maxValue.coerceAtLeast(1f)
            val count = values.size
            val slotW = size.width / count
            val barW = (slotW * 0.56f).coerceAtLeast(12f).coerceAtMost(48f)

            values.forEachIndexed { idx, value ->
                val x = idx * slotW + (slotW - barW) / 2f
                val trackH = size.height - 8f
                val fillH = ((value / safeMax).coerceIn(0f, 1f)) * trackH

                // Background soft bar track
                drawRoundRect(
                    color = SoftLavender,
                    topLeft = Offset(x, 4f),
                    size = Size(barW, trackH),
                    cornerRadius = CornerRadius(barW / 2f, barW / 2f)
                )
                // Active purple bar
                if (fillH > 0f) {
                    drawRoundRect(
                        color = barColor,
                        topLeft = Offset(x, size.height - 4f - fillH),
                        size = Size(barW, fillH),
                        cornerRadius = CornerRadius(barW / 2f, barW / 2f)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            labels.forEach { lbl ->
                Text(
                    text = lbl,
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedPurple,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

/**
 * Grouped bar chart comparing daily mood (#B69AD9) and skin comfort (#7951B1).
 */
@Composable
fun GroupedCorrelationChart(
    labels: List<String>,
    moodValues: List<Float>,
    skinValues: List<Float>,
    maxValue: Float = 5f,
    modifier: Modifier = Modifier,
    height: Dp = 180.dp
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
        ) {
            val count = labels.size.coerceAtMost(minOf(moodValues.size, skinValues.size))
            if (count == 0) return@Canvas
            val safeMax = maxValue.coerceAtLeast(1f)
            val slotW = size.width / count
            val barW = (slotW * 0.28f).coerceAtLeast(8f).coerceAtMost(24f)
            val gap = (barW * 0.25f).coerceAtLeast(3f)

            for (i in 0 until count) {
                val centerX = i * slotW + slotW / 2f
                val trackH = size.height - 8f
                val mH = (moodValues[i] / safeMax).coerceIn(0f, 1f) * trackH
                val sH = (skinValues[i] / safeMax).coerceIn(0f, 1f) * trackH

                drawRoundRect(
                    color = PastelPurple,
                    topLeft = Offset(centerX - barW - gap / 2f, size.height - 4f - mH),
                    size = Size(barW, mH),
                    cornerRadius = CornerRadius(barW / 2f, barW / 2f)
                )
                drawRoundRect(
                    color = PrimaryPurple,
                    topLeft = Offset(centerX + gap / 2f, size.height - 4f - sH),
                    size = Size(barW, sH),
                    cornerRadius = CornerRadius(barW / 2f, barW / 2f)
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            labels.forEach { lbl ->
                Text(
                    text = lbl,
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedPurple,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

/**
 * Selectable monthly calendar used on Daily Skin Diary (Screen 15) and DayMood Calendar (Screen 18).
 */
@Composable
fun MonthlyLavenderCalendar(
    year: Int,
    monthZeroIndexed: Int,
    selectedDateKey: String,
    markedDateKeys: Set<String> = emptySet(),
    moodByDate: Map<String, MoodType> = emptyMap(),
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onSelectDate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val daysInMonth = DateUtils.daysInMonth(year, monthZeroIndexed)
    val startOffset = DateUtils.firstDayOfWeekOffset(year, monthZeroIndexed)
    val totalCells = ((startOffset + daysInMonth + 6) / 7) * 7
    val weekdayHeaders = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(LavenderMist)
            .padding(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onPreviousMonth) {
                Icon(Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = "Previous month", tint = DarkPurple)
            }
            Text(
                text = DateUtils.formatMonthYear(year, monthZeroIndexed),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = DarkPurple
            )
            IconButton(onClick = onNextMonth) {
                Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = "Next month", tint = DarkPurple)
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            weekdayHeaders.forEach { day ->
                Text(
                    text = day,
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedPurple,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        val rows = totalCells / 7
        for (row in 0 until rows) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 2.dp)
            ) {
                for (col in 0 until 7) {
                    val cellIdx = row * 7 + col
                    val dayNum = cellIdx - startOffset + 1
                    if (dayNum in 1..daysInMonth) {
                        val dateKey = DateUtils.dateKeyFor(year, monthZeroIndexed, dayNum)
                        val isSelected = dateKey == selectedDateKey
                        val hasMarker = dateKey in markedDateKeys
                        val mood = moodByDate[dateKey]

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (isSelected) PrimaryPurple else Color.Transparent)
                                .clickable { onSelectDate(dateKey) }
                                .padding(vertical = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = "$dayNum",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) PureWhite else DarkPurple
                            )
                            when {
                                mood != null -> {
                                    MoodFaceIcon(
                                        mood = mood,
                                        size = 16.dp,
                                        faceColor = if (isSelected) LavenderMist else LavenderCard
                                    )
                                }
                                hasMarker -> {
                                    Box(
                                        modifier = Modifier
                                            .size(6.dp)
                                            .clip(CircleShape)
                                            .background(if (isSelected) PureWhite else PrimaryPurple)
                                    )
                                }
                                else -> {
                                    Spacer(modifier = Modifier.height(6.dp))
                                }
                            }
                        }
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

/**
 * Renders a locally saved facial/avatar photo path when present, or a clean fallback slot.
 */
@Composable
fun LocalPhotoImage(
    photoPath: String?,
    contentDescription: String,
    modifier: Modifier = Modifier,
    fallbackContent: @Composable () -> Unit
) {
    val bitmap = remember(photoPath) { LocalImageStorage.loadBitmap(photoPath) }
    if (bitmap != null) {
        Image(
            bitmap = bitmap.asImageBitmap(),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = modifier
        )
    } else {
        Box(modifier = modifier, contentAlignment = Alignment.Center) {
            fallbackContent()
        }
    }
}
