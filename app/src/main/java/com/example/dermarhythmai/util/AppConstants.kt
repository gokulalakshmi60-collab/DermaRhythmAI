package com.example.dermarhythmai.util

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * Project-wide constants, date helpers, and educational notices.
 */
object AppConstants {
    const val APP_NAME = "DermaRhythm AI"
    const val APP_SUBTITLE = "Your skin, your rhythm."
    const val APP_TAGLINE = "Track • Understand • Care"

    // Design reference dimensions (390 × 844 px)
    const val REFERENCE_WIDTH_DP = 390
    const val REFERENCE_HEIGHT_DP = 844

    // Placeholder base URL for future Python REST API (FastAPI / Flask)
    const val FUTURE_API_BASE_URL = "https://your-backend-api.example.com/api/v1/"

    // Splash loading configuration (~3 seconds total)
    const val SPLASH_STEP_DELAY_MS = 27L
    const val SPLASH_HOLD_DELAY_MS = 250L

    // Educational disclaimers
    const val AI_EDUCATIONAL_DISCLAIMER =
        "AI observations are general educational guidance only and are not a medical diagnosis."
    const val MOOD_DISCLAIMER =
        "Mood tracking is for personal reflection only and is not a mental health assessment."
    const val CORRELATION_DISCLAIMER =
        "Recorded patterns may change together over time, but correlation does not establish causation."
    const val MOCK_AUTH_NOTICE =
        "Demo mode stores hashed credentials locally for prototype demonstration only."

    val TRACKING_GOALS = listOf(
        "Skin Changes", "Mood", "Sleep", "Water Intake", "Routine"
    )
    val SKIN_FEELINGS = listOf(
        "Dry", "Calm", "Oily", "Sensitive", "Balanced"
    )
    val MOOD_FACTORS = listOf(
        "Sleep", "Study", "Work", "Skin", "Other"
    )
    val GENDER_OPTIONS = listOf(
        "Female", "Male", "Non-binary", "Prefer not to say"
    )
}

object DateUtils {
    private val keyFormat get() = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    private val displayFormat get() = SimpleDateFormat("MMM d, yyyy", Locale.US)
    private val shortFormat get() = SimpleDateFormat("MMM d", Locale.US)
    private val monthYearFormat get() = SimpleDateFormat("MMMM yyyy", Locale.US)
    private val timeFormat get() = SimpleDateFormat("h:mm a", Locale.US)

    fun todayKey(): String = keyFormat.format(Date())

    fun offsetDateKey(daysAgo: Int): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -daysAgo)
        return keyFormat.format(cal.time)
    }

    fun formatDisplay(dateKey: String): String = runCatching {
        val parsed = keyFormat.parse(dateKey)
        if (parsed != null) displayFormat.format(parsed) else dateKey
    }.getOrDefault(dateKey)

    fun formatShort(dateKey: String): String = runCatching {
        val parsed = keyFormat.parse(dateKey)
        if (parsed != null) shortFormat.format(parsed) else dateKey
    }.getOrDefault(dateKey)

    fun formatMonthYear(year: Int, monthZeroIndexed: Int): String {
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, monthZeroIndexed)
            set(Calendar.DAY_OF_MONTH, 1)
        }
        return monthYearFormat.format(cal.time)
    }

    fun dateKeyFor(year: Int, monthZeroIndexed: Int, dayOfMonth: Int): String {
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, monthZeroIndexed)
            set(Calendar.DAY_OF_MONTH, dayOfMonth)
        }
        return keyFormat.format(cal.time)
    }

    fun daysInMonth(year: Int, monthZeroIndexed: Int): Int {
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, monthZeroIndexed)
            set(Calendar.DAY_OF_MONTH, 1)
        }
        return cal.getActualMaximum(Calendar.DAY_OF_MONTH)
    }

    fun firstDayOfWeekOffset(year: Int, monthZeroIndexed: Int): Int {
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, monthZeroIndexed)
            set(Calendar.DAY_OF_MONTH, 1)
        }
        // Sunday = 1 -> 0 offset
        return cal.get(Calendar.DAY_OF_WEEK) - 1
    }

    fun currentTimeLabel(): String = timeFormat.format(Date())

    fun greetingForCurrentHour(): String {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when {
            hour < 12 -> "Good Morning"
            hour < 17 -> "Good Afternoon"
            else -> "Good Evening"
        }
    }

    fun parseEpochMillisToDateKey(millis: Long): String = keyFormat.format(Date(millis))
}
