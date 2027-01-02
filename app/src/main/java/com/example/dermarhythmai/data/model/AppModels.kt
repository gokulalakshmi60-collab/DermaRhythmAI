package com.example.dermarhythmai.data.model

/**
 * Core domain models shared across all 30 Compose screens, ViewModels,
 * Repository, persistent local store, and future Python REST API DTOs.
 */

enum class SkinType(val label: String, val summary: String) {
    NORMAL("Normal", "Balanced hydration and smooth visible texture"),
    DRY("Dry", "Feels tight, flaky, or benefits from extra moisture"),
    OILY("Oily", "Shiny T-zone with more visible pores"),
    COMBINATION("Combination", "Oily T-zone with drier cheeks"),
    SENSITIVE("Sensitive", "Reacts easily to harsh products or weather")
}

enum class MoodType(val label: String, val score: Int) {
    HAPPY("Happy", 5),
    CALM("Calm", 4),
    NEUTRAL("Neutral", 3),
    SAD("Sad", 2),
    STRESSED("Stressed", 1),
    TIRED("Tired", 2)
}

data class UserProfile(
    val id: String = "demo-user-01",
    val fullName: String = "Lakshmi Devi",
    val preferredName: String = "Lakshmi",
    val email: String = "lakshmi@dermarhythm.demo",
    val dateOfBirth: String = "2004-06-15",
    val age: Int = 22,
    val gender: String = "Prefer not to say",
    val primaryGoal: String = "Consistent daily skin tracking",
    val trackingGoals: Set<String> = setOf("Skin Changes", "Mood", "Routine"),
    val skinType: SkinType = SkinType.COMBINATION,
    val avatarPath: String? = null
)

data class SkinAnalysisResult(
    val id: String,
    val dateKey: String,
    val dateLabel: String,
    val photoPath: String? = null,
    val visibleTextureScore: Int,      // 0–100 demo observation score
    val visibleTextureLabel: String,   // e.g. "Balanced", "Slightly Uneven"
    val visibleRednessScore: Int,      // 0–100 demo observation score
    val visibleRednessLabel: String,   // e.g. "Low", "Mild"
    val skinComfortScore: Int,         // 1–5 self/demo comfort rating
    val lightingConsistency: String,   // e.g. "Good natural lighting"
    val summary: String,
    val isSampleData: Boolean = true
)

data class DiaryEntry(
    val id: String,
    val dateKey: String,
    val title: String,
    val content: String,
    val skinFeelings: Set<String> = emptySet(),
    val linkedSkinCheckId: String? = null,
    val updatedAtLabel: String = ""
)

data class MoodRecord(
    val dateKey: String,
    val mood: MoodType,
    val factors: Set<String> = emptySet(),
    val note: String = ""
)

data class DailyHabitsRecord(
    val dateKey: String,
    val sleepHours: Float = 0f,
    val waterGlasses: Int = 0,
    val dietNote: String = "",
    val lifestyleNote: String = "",
    val isSaved: Boolean = false
) {
    val completedCount: Int
        get() {
            var count = 0
            if (sleepHours > 0f) count++
            if (waterGlasses > 0) count++
            if (dietNote.isNotBlank()) count++
            if (lifestyleNote.isNotBlank()) count++
            return count
        }
}

data class RoutineTask(
    val id: String,
    val title: String,
    val subtitle: String,
    val isMorning: Boolean,
    val isOptional: Boolean = false,
    val isCompleted: Boolean = false
)

data class ComparisonRecord(
    val id: String,
    val firstCheckId: String,
    val secondCheckId: String,
    val savedDateLabel: String,
    val note: String
)

data class ChatMessage(
    val id: String,
    val text: String,
    val isFromUser: Boolean,
    val timestampLabel: String,
    val isDemoResponse: Boolean = true
)

data class NotificationPreferences(
    val dailySkinCheckEnabled: Boolean = true,
    val diaryReminderEnabled: Boolean = true,
    val nightRoutineEnabled: Boolean = true,
    val morningRoutineTime: String = "08:00 AM",
    val skinCheckTime: String = "09:30 AM",
    val moodCheckInTime: String = "08:30 PM",
    val nightRoutineTime: String = "09:45 PM"
)
