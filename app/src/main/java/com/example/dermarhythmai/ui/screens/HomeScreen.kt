package com.example.dermarhythmai.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Compare
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DirectionsRun
import androidx.compose.material.icons.rounded.EditCalendar
import androidx.compose.material.icons.rounded.EventAvailable
import androidx.compose.material.icons.rounded.Face
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.NotificationsNone
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.ShowChart
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dermarhythmai.R
import com.example.dermarhythmai.data.model.DailyHabitsRecord
import com.example.dermarhythmai.data.model.SkinAnalysisResult
import com.example.dermarhythmai.data.model.UserProfile
import com.example.dermarhythmai.ui.components.LocalPhotoImage
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.DeepPlum
import com.example.dermarhythmai.ui.theme.DermaRhythmAITheme
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PastelPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.PureWhite
import com.example.dermarhythmai.ui.theme.SoftLavender
import java.util.Calendar

private val HabitGreen = Color(0xFF6AB947)
private val StatusSegmentGreen = Color(0xFF79C143)
private val BellBadgePink = Color(0xFFE65A9E)

private val DailyMotivationalQuotes = listOf(
    "“A little care for your skin today, a healthier and happier you tomorrow.”",
    "“Consistency is the quiet secret behind every calm, glowing complexion.”",
    "“Listen gently to your skin’s rhythm—hydration, rest, and kindness matter.”",
    "“Every mindful routine is a small love note to your future self.”",
    "“Soft progress every day creates lasting radiance from within.”",
    "“Nurture your glow with patience, water, sleep, and calm moments.”",
    "“Healthy skin is a reflection of gentle daily habits and inner balance.”"
)

/**
 * Screen 12 — DermaRhythm AI Home Dashboard.
 *
 * Closely recreates the lavender editorial home layout with:
 * - Actual system status bar (`statusBarsPadding()`) + top bar (menu, crowned D logo, bell, profile)
 * - Personalized greeting + princess & white cat illustration (`R.drawable.home_princess_cat`)
 * - Dynamic Today's Skin Status card & Explore All Features gradient CTA
 * - 2 × 2 equal-height feature grid (Daily Skin Diary, DayMood Calendar, DayGlow Graph, GoCompare)
 * - Interactive Today's Habits tracker (Sleep, Water, Diet, Lifestyle) with live count
 * - Daily rotating motivational quote card
 * - Fixed bottom navigation bar (Home, Personal Diary, elevated Camera FAB, Routine, Advisr Care)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    userProfile: UserProfile,
    todayHabits: DailyHabitsRecord,
    latestSkinCheck: SkinAnalysisResult? = null,
    onSaveHabits: (DailyHabitsRecord) -> Unit = {},
    onStartSkinCheckClick: () -> Unit,
    onDiaryClick: () -> Unit,
    onDayMoodClick: () -> Unit,
    onDayGlowClick: () -> Unit,
    onGoCompareClick: () -> Unit,
    onAdvisrCareClick: () -> Unit,
    onDailyHabitsClick: () -> Unit,
    onMorningRoutineClick: () -> Unit,
    onNightRoutineClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onProfileClick: () -> Unit,
    onSkinTrendClick: () -> Unit = onDayGlowClick,
    onMoodTrendClick: () -> Unit = onDayGlowClick,
    onCorrelationClick: () -> Unit = onDayGlowClick
) {
    val displayName = userProfile.preferredName.ifBlank {
        userProfile.fullName.ifBlank { "Friend" }
    }
    var showFeaturesSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val dayOfYear = remember { Calendar.getInstance().get(Calendar.DAY_OF_YEAR) }
    val dailyQuote = DailyMotivationalQuotes[dayOfYear % DailyMotivationalQuotes.size]

    // Dynamic Today's Skin Status derived from latest check & habit completion
    val (statusLabel, activeSegments) = remember(latestSkinCheck, todayHabits) {
        val score = latestSkinCheck?.visibleTextureScore ?: (72 + todayHabits.completedCount * 5)
        when {
            score >= 82 -> "Radiant" to 4
            score >= 70 -> "Good" to 4
            score >= 55 -> "Balanced" to 3
            else -> "Needs Care" to 2
        }
    }

    Scaffold(
        containerColor = SoftLavender,
        bottomBar = {
            HomeFixedBottomBar(
                onHomeClick = {},
                onDiaryClick = onDiaryClick,
                onCameraClick = onStartSkinCheckClick,
                onRoutineClick = onMorningRoutineClick,
                onAdvisrCareClick = onAdvisrCareClick
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            SoftLavender,
                            Color(0xFFEEE4FF),
                            LavenderCard.copy(alpha = 0.70f)
                        )
                    )
                )
        ) {
            // Subtle ambient lavender botanical background waves
            HomeAmbientBackdrop(modifier = Modifier.fillMaxSize())

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(bottom = innerPadding.calculateBottomPadding())
                    .verticalScroll(rememberScrollState())
            ) {
                // Top Bar: Hamburger, Crowned D + DermaRhythm AI, Notification Bell, Profile Avatar
                HomeTopBar(
                    avatarPath = userProfile.avatarPath,
                    onMenuClick = { showFeaturesSheet = true },
                    onNotificationsClick = onNotificationsClick,
                    onProfileClick = onProfileClick
                )

                // Hero Greeting + Princess & White Cat Illustration + Today's Skin Status
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 18.dp, end = 8.dp)
                ) {
                    // Right-aligned Princess & Cute White Cat illustration
                    Image(
                        painter = painterResource(id = R.drawable.home_princess_cat),
                        contentDescription = "Princess and cute white cat illustration",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = 6.dp, y = (-6).dp)
                            .size(width = 166.dp, height = 190.dp)
                            .clip(RoundedCornerShape(28.dp))
                    )

                    // Left greeting + Status card + Explore CTA
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 10.dp)
                    ) {
                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth(0.66f)
                        ) {
                            Text(
                                text = "Hello, $displayName!",
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold,
                                color = DeepPlum,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.Rounded.Favorite,
                                contentDescription = null,
                                tint = PrimaryPurple,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(2.dp))

                        Text(
                            text = "Ready for your daily skin journey?",
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Medium,
                            color = PrimaryPurple,
                            modifier = Modifier.fillMaxWidth(0.64f)
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Today's Skin Status Card (overlaps gracefully beside the illustration)
                        TodaySkinStatusCard(
                            statusLabel = statusLabel,
                            activeSegments = activeSegments,
                            onClick = onStartSkinCheckClick,
                            modifier = Modifier.fillMaxWidth(0.62f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Explore All Features Gradient Pill Button
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp)
                ) {
                    ExploreFeaturesButton(
                        onClick = { showFeaturesSheet = true }
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // 2 × 2 Grid of Equally Sized Feature Cards
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        HomeFeatureGridCard(
                            title = "Daily\nSkin Diary",
                            icon = Icons.Rounded.EditCalendar,
                            gradientColors = listOf(Color(0xFFFCF0F8), Color(0xFFF6EEFF)),
                            iconTint = PrimaryPurple,
                            onClick = onDiaryClick,
                            modifier = Modifier.weight(1f)
                        )
                        HomeFeatureGridCard(
                            title = "DayMood\nCalendar",
                            icon = Icons.Rounded.CalendarMonth,
                            gradientColors = listOf(Color(0xFFEDF2FF), Color(0xFFF4EFFF)),
                            iconTint = PrimaryPurple,
                            onClick = onDayMoodClick,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        HomeFeatureGridCard(
                            title = "DayGlow\nGraph",
                            icon = Icons.Rounded.BarChart,
                            gradientColors = listOf(Color(0xFFFFF5EA), Color(0xFFF8F0FF)),
                            iconTint = PrimaryPurple,
                            onClick = onDayGlowClick,
                            modifier = Modifier.weight(1f)
                        )
                        HomeFeatureGridCard(
                            title = "GoCompare",
                            icon = Icons.Rounded.Compare,
                            gradientColors = listOf(Color(0xFFF1E8FE), Color(0xFFF9F4FF)),
                            iconTint = PrimaryPurple,
                            onClick = onGoCompareClick,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Compact Today's Habits Card
                CompactHabitsCard(
                    todayHabits = todayHabits,
                    onToggleSleep = {
                        val next = if (todayHabits.sleepHours > 0f) 0f else 8f
                        onSaveHabits(todayHabits.copy(sleepHours = next))
                    },
                    onToggleWater = {
                        val next = if (todayHabits.waterGlasses > 0) 0 else 8
                        onSaveHabits(todayHabits.copy(waterGlasses = next))
                    },
                    onToggleDiet = {
                        val next = if (todayHabits.dietNote.isNotBlank()) "" else "Balanced meals"
                        onSaveHabits(todayHabits.copy(dietNote = next))
                    },
                    onToggleLifestyle = {
                        val next = if (todayHabits.lifestyleNote.isNotBlank()) "" else "Active & calm"
                        onSaveHabits(todayHabits.copy(lifestyleNote = next))
                    },
                    onHeaderClick = onDailyHabitsClick,
                    modifier = Modifier.padding(horizontal = 18.dp)
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Daily Motivational Quote Card
                DailyQuoteCard(
                    quote = dailyQuote,
                    modifier = Modifier.padding(horizontal = 18.dp)
                )

                Spacer(modifier = Modifier.height(18.dp))
            }
        }
    }

    if (showFeaturesSheet) {
        ModalBottomSheet(
            onDismissRequest = { showFeaturesSheet = false },
            sheetState = sheetState,
            containerColor = SoftLavender,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            ExploreAllFeaturesSheetContent(
                onDismiss = { showFeaturesSheet = false },
                onSkinCheck = onStartSkinCheckClick,
                onDiary = onDiaryClick,
                onMoodCalendar = onDayMoodClick,
                onDayGlow = onDayGlowClick,
                onSkinTrend = onSkinTrendClick,
                onMoodTrend = onMoodTrendClick,
                onCorrelation = onCorrelationClick,
                onGoCompare = onGoCompareClick,
                onMorningRoutine = onMorningRoutineClick,
                onNightRoutine = onNightRoutineClick,
                onDailyHabits = onDailyHabitsClick,
                onAdvisrCare = onAdvisrCareClick,
                onProfile = onProfileClick
            )
        }
    }
}

@Composable
private fun HomeTopBar(
    avatarPath: String?,
    onMenuClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onMenuClick) {
            Icon(
                imageVector = Icons.Rounded.Menu,
                contentDescription = "Open features menu",
                tint = DarkPurple,
                modifier = Modifier.size(26.dp)
            )
        }

        // Crowned D Logo + DermaRhythm AI title
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            MiniCrownedDLogo()
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = DeepPlum, fontWeight = FontWeight.Bold)) {
                        append("DermaRhythm ")
                    }
                    withStyle(SpanStyle(color = PrimaryPurple, fontWeight = FontWeight.SemiBold)) {
                        append("AI")
                    }
                },
                fontSize = 20.sp,
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // Notification Bell with dot badge
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .clickable(onClick = onNotificationsClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.NotificationsNone,
                contentDescription = "Notifications",
                tint = DarkPurple,
                modifier = Modifier.size(25.dp)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 8.dp, end = 8.dp)
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(BellBadgePink)
                    .border(1.dp, SoftLavender, CircleShape)
            )
        }

        Spacer(modifier = Modifier.width(4.dp))

        // Profile Picture Avatar
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .border(1.5.dp, PastelPurple, CircleShape)
                .background(LavenderCard)
                .clickable(onClick = onProfileClick),
            contentAlignment = Alignment.Center
        ) {
            LocalPhotoImage(
                photoPath = avatarPath,
                contentDescription = "Profile",
                modifier = Modifier.fillMaxSize()
            ) {
                Image(
                    painter = painterResource(id = R.drawable.home_princess_cat),
                    contentDescription = "Profile avatar",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
private fun MiniCrownedDLogo() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Canvas(modifier = Modifier.size(width = 18.dp, height = 8.dp)) {
            val w = size.width
            val h = size.height
            val crown = Path().apply {
                moveTo(w * 0.1f, h * 0.9f)
                lineTo(w * 0.05f, h * 0.25f)
                lineTo(w * 0.32f, h * 0.58f)
                lineTo(w * 0.50f, h * 0.05f)
                lineTo(w * 0.68f, h * 0.58f)
                lineTo(w * 0.95f, h * 0.25f)
                lineTo(w * 0.90f, h * 0.9f)
                close()
            }
            drawPath(crown, color = PrimaryPurple)
            drawCircle(DarkPurple, radius = 1.3.dp.toPx(), center = Offset(w * 0.5f, h * 0.08f))
        }
        Text(
            text = "D",
            fontSize = 22.sp,
            lineHeight = 22.sp,
            fontFamily = FontFamily.Serif,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Bold,
            color = DarkPurple
        )
    }
}

@Composable
private fun TodaySkinStatusCard(
    statusLabel: String,
    activeSegments: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(24.dp),
                ambientColor = PrimaryPurple.copy(alpha = 0.16f),
                spotColor = PrimaryPurple.copy(alpha = 0.16f)
            )
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        color = LavenderMist,
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .border(1.dp, LavenderCard, RoundedCornerShape(24.dp))
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(PastelPurple.copy(alpha = 0.7f), PrimaryPurple.copy(alpha = 0.85f))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Face,
                    contentDescription = null,
                    tint = PureWhite,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = PrimaryPurple,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Today's Skin Status",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = MutedPurple,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Text(
                    text = statusLabel,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepPlum,
                    maxLines = 1
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    for (i in 1..4) {
                        Box(
                            modifier = Modifier
                                .width(15.dp)
                                .height(3.5.dp)
                                .clip(RoundedCornerShape(50))
                                .background(
                                    if (i <= activeSegments) StatusSegmentGreen else LavenderCard
                                )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(6.dp))

            Box(
                modifier = Modifier
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(SoftLavender)
                    .border(1.dp, LavenderCard, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = "Open skin check",
                    tint = PrimaryPurple,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun ExploreFeaturesButton(
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(46.dp)
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(50),
                ambientColor = PrimaryPurple.copy(alpha = 0.28f),
                spotColor = PrimaryPurple.copy(alpha = 0.28f)
            )
            .clip(RoundedCornerShape(50))
            .background(
                Brush.horizontalGradient(
                    colors = listOf(PrimaryPurple, DarkPurple)
                )
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.AutoAwesome,
                contentDescription = null,
                tint = PureWhite,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Explore All Features",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = PureWhite
            )
            Spacer(modifier = Modifier.width(10.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                tint = PureWhite,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun HomeFeatureGridCard(
    title: String,
    icon: ImageVector,
    gradientColors: List<Color>,
    iconTint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(120.dp)
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = PrimaryPurple.copy(alpha = 0.14f),
                spotColor = PrimaryPurple.copy(alpha = 0.14f)
            )
            .clip(RoundedCornerShape(22.dp))
            .background(Brush.verticalGradient(gradientColors))
            .border(1.dp, PureWhite.copy(alpha = 0.85f), RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 14.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(LavenderCard.copy(alpha = 0.55f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(25.dp)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = title,
                    fontSize = 14.5.sp,
                    lineHeight = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepPlum,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(LavenderCard.copy(alpha = 0.70f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                        contentDescription = null,
                        tint = PrimaryPurple,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun CompactHabitsCard(
    todayHabits: DailyHabitsRecord,
    onToggleSleep: () -> Unit,
    onToggleWater: () -> Unit,
    onToggleDiet: () -> Unit,
    onToggleLifestyle: () -> Unit,
    onHeaderClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = PrimaryPurple.copy(alpha = 0.14f),
                spotColor = PrimaryPurple.copy(alpha = 0.14f)
            ),
        shape = RoundedCornerShape(22.dp),
        color = LavenderMist
    ) {
        Column(
            modifier = Modifier
                .border(1.dp, LavenderCard, RoundedCornerShape(22.dp))
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .clickable(onClick = onHeaderClick)
                    .padding(vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.TrackChanges,
                        contentDescription = null,
                        tint = PrimaryPurple,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Today's Habits",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = DeepPlum
                    )
                }
                Text(
                    text = "${todayHabits.completedCount} / 4 Completed",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PrimaryPurple
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HabitQuickTile(
                    label = "Sleep",
                    icon = Icons.Rounded.Bedtime,
                    completed = todayHabits.sleepHours > 0f,
                    onClick = onToggleSleep,
                    modifier = Modifier.weight(1f)
                )
                HabitVerticalDivider()
                HabitQuickTile(
                    label = "Water",
                    icon = Icons.Rounded.WaterDrop,
                    completed = todayHabits.waterGlasses > 0,
                    onClick = onToggleWater,
                    modifier = Modifier.weight(1f)
                )
                HabitVerticalDivider()
                HabitQuickTile(
                    label = "Diet",
                    icon = Icons.Rounded.Restaurant,
                    completed = todayHabits.dietNote.isNotBlank(),
                    onClick = onToggleDiet,
                    modifier = Modifier.weight(1f)
                )
                HabitVerticalDivider()
                HabitQuickTile(
                    label = "Lifestyle",
                    icon = Icons.Rounded.DirectionsRun,
                    completed = todayHabits.lifestyleNote.isNotBlank(),
                    onClick = onToggleLifestyle,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun HabitVerticalDivider() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(38.dp)
            .background(LavenderCard)
    )
}

@Composable
private fun HabitQuickTile(
    label: String,
    icon: ImageVector,
    completed: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val badgeColor by animateColorAsState(
        targetValue = if (completed) HabitGreen else LavenderCard,
        label = "habitBadgeColor"
    )
    val scale by animateFloatAsState(
        targetValue = if (completed) 1.04f else 1f,
        animationSpec = tween(220, easing = FastOutSlowInEasing),
        label = "habitScale"
    )

    Column(
        modifier = modifier
            .scale(scale)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.size(40.dp)) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .align(Alignment.Center)
                    .clip(CircleShape)
                    .background(SoftLavender)
                    .border(1.dp, LavenderCard, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = PrimaryPurple,
                    modifier = Modifier.size(19.dp)
                )
            }
            Box(
                modifier = Modifier
                    .size(15.dp)
                    .align(Alignment.TopEnd)
                    .clip(CircleShape)
                    .background(badgeColor)
                    .border(1.2.dp, PureWhite, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                if (completed) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = "Completed",
                        tint = PureWhite,
                        modifier = Modifier.size(10.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Medium,
            color = DeepPlum,
            maxLines = 1
        )
    }
}

@Composable
private fun DailyQuoteCard(
    quote: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 5.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = PrimaryPurple.copy(alpha = 0.12f),
                spotColor = PrimaryPurple.copy(alpha = 0.12f)
            ),
        shape = RoundedCornerShape(22.dp),
        color = LavenderMist
    ) {
        Row(
            modifier = Modifier
                .border(1.dp, LavenderCard, RoundedCornerShape(22.dp))
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(LavenderCard.copy(alpha = 0.7f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.CalendarMonth,
                    contentDescription = null,
                    tint = PrimaryPurple,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = quote,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Medium,
                    color = DeepPlum,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth(0.6f)
                ) {
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        color = PastelPurple
                    )
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = PrimaryPurple,
                        modifier = Modifier
                            .padding(horizontal = 6.dp)
                            .size(12.dp)
                    )
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        color = PastelPurple
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeFixedBottomBar(
    onHomeClick: () -> Unit,
    onDiaryClick: () -> Unit,
    onCameraClick: () -> Unit,
    onRoutineClick: () -> Unit,
    onAdvisrCareClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
        contentAlignment = Alignment.BottomCenter
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 14.dp,
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                    ambientColor = PrimaryPurple.copy(alpha = 0.22f),
                    spotColor = PrimaryPurple.copy(alpha = 0.22f)
                ),
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            color = LavenderMist
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                // Active Home Pill
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            Brush.verticalGradient(listOf(PrimaryPurple, DarkPurple))
                        )
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onHomeClick
                        )
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Rounded.Home,
                            contentDescription = "Home",
                            tint = PureWhite,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = "Home",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = PureWhite
                        )
                    }
                }

                BottomNavTextTab(
                    icon = Icons.Rounded.MenuBook,
                    label = "Personal\nDiary",
                    onClick = onDiaryClick,
                    modifier = Modifier.weight(1f)
                )

                // Spacer for elevated Camera button
                Spacer(modifier = Modifier.width(68.dp))

                BottomNavTextTab(
                    icon = Icons.Rounded.EventAvailable,
                    label = "Routine",
                    onClick = onRoutineClick,
                    modifier = Modifier.weight(1f)
                )

                BottomNavTextTab(
                    icon = Icons.Rounded.ChatBubbleOutline,
                    label = "Advisr\nCare",
                    onClick = onAdvisrCareClick,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Elevated Center Camera Button
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-18).dp)
                .size(62.dp)
                .shadow(
                    elevation = 10.dp,
                    shape = CircleShape,
                    ambientColor = PrimaryPurple.copy(alpha = 0.35f),
                    spotColor = PrimaryPurple.copy(alpha = 0.35f)
                )
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color(0xFF9368D1), PrimaryPurple, DarkPurple)
                    )
                )
                .border(3.dp, LavenderMist, CircleShape)
                .clickable(onClick = onCameraClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.PhotoCamera,
                contentDescription = "Skin Check Camera",
                tint = PureWhite,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
private fun BottomNavTextTab(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label.replace("\n", " "),
            tint = DarkPurple,
            modifier = Modifier.size(21.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            fontSize = 10.sp,
            lineHeight = 11.5.sp,
            fontWeight = FontWeight.Medium,
            color = DarkPurple,
            textAlign = TextAlign.Center,
            maxLines = 2
        )
    }
}

@Composable
private fun HomeAmbientBackdrop(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        drawCircle(
            color = LavenderCard.copy(alpha = 0.35f),
            radius = w * 0.42f,
            center = Offset(w * 0.92f, h * 0.18f)
        )
        drawCircle(
            color = LavenderCard.copy(alpha = 0.30f),
            radius = w * 0.35f,
            center = Offset(w * 0.08f, h * 0.55f)
        )
    }
}

@Composable
private fun ExploreAllFeaturesSheetContent(
    onDismiss: () -> Unit,
    onSkinCheck: () -> Unit,
    onDiary: () -> Unit,
    onMoodCalendar: () -> Unit,
    onDayGlow: () -> Unit,
    onSkinTrend: () -> Unit,
    onMoodTrend: () -> Unit,
    onCorrelation: () -> Unit,
    onGoCompare: () -> Unit,
    onMorningRoutine: () -> Unit,
    onNightRoutine: () -> Unit,
    onDailyHabits: () -> Unit,
    onAdvisrCare: () -> Unit,
    onProfile: () -> Unit
) {
    val items = listOf(
        Triple("Start Skin Check", Icons.Rounded.PhotoCamera, onSkinCheck),
        Triple("Daily Skin Diary", Icons.Rounded.EditCalendar, onDiary),
        Triple("DayMood Calendar", Icons.Rounded.CalendarMonth, onMoodCalendar),
        Triple("DayGlow Graph", Icons.Rounded.BarChart, onDayGlow),
        Triple("Skin Trend", Icons.Rounded.ShowChart, onSkinTrend),
        Triple("Mood Trend", Icons.Rounded.Insights, onMoodTrend),
        Triple("Skin & Mood Correlation", Icons.Rounded.AutoAwesome, onCorrelation),
        Triple("GoCompare", Icons.Rounded.Compare, onGoCompare),
        Triple("Morning Routine", Icons.Rounded.WbSunny, onMorningRoutine),
        Triple("Night Routine", Icons.Rounded.DarkMode, onNightRoutine),
        Triple("Daily Habits", Icons.Rounded.TrackChanges, onDailyHabits),
        Triple("Advisr Care", Icons.Rounded.ChatBubbleOutline, onAdvisrCare),
        Triple("Profile & Settings", Icons.Rounded.Person, onProfile)
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(bottom = 28.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Explore All Features",
            style = MaterialTheme.typography.headlineMedium,
            color = DarkPurple
        )
        Text(
            text = "Jump directly to any tracking, routine, or wellness tool.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedPurple
        )
        Spacer(modifier = Modifier.height(4.dp))

        items.forEach { (title, icon, action) ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable {
                        onDismiss()
                        action()
                    },
                shape = RoundedCornerShape(16.dp),
                color = LavenderMist
            ) {
                Row(
                    modifier = Modifier
                        .border(1.dp, LavenderCard, RoundedCornerShape(16.dp))
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(icon, contentDescription = title, tint = PrimaryPurple, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepPlum,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                        contentDescription = null,
                        tint = PrimaryPurple
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun HomeScreenPreview() {
    DermaRhythmAITheme {
        HomeScreen(
            userProfile = UserProfile(preferredName = "Gokula Lakshmi"),
            todayHabits = DailyHabitsRecord(
                dateKey = "2026-12-31",
                sleepHours = 8f,
                waterGlasses = 6
            ),
            onStartSkinCheckClick = {},
            onDiaryClick = {},
            onDayMoodClick = {},
            onDayGlowClick = {},
            onGoCompareClick = {},
            onAdvisrCareClick = {},
            onDailyHabitsClick = {},
            onMorningRoutineClick = {},
            onNightRoutineClick = {},
            onNotificationsClick = {},
            onProfileClick = {}
        )
    }
}
