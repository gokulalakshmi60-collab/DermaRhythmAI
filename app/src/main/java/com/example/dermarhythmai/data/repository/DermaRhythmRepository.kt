package com.example.dermarhythmai.data.repository

import android.content.Context
import com.example.dermarhythmai.data.local.DermaRhythmLocalStore
import com.example.dermarhythmai.data.local.PrefsDermaRhythmLocalStore
import com.example.dermarhythmai.data.model.ChatMessage
import com.example.dermarhythmai.data.model.ComparisonRecord
import com.example.dermarhythmai.data.model.DailyHabitsRecord
import com.example.dermarhythmai.data.model.DiaryEntry
import com.example.dermarhythmai.data.model.MoodRecord
import com.example.dermarhythmai.data.model.NotificationPreferences
import com.example.dermarhythmai.data.model.RoutineTask
import com.example.dermarhythmai.data.model.SkinAnalysisResult
import com.example.dermarhythmai.data.model.UserProfile
import com.example.dermarhythmai.data.remote.DermaRhythmApiService
import com.example.dermarhythmai.data.remote.SampleDermaRhythmApiService
import com.example.dermarhythmai.util.DateUtils

/**
 * Single source of truth for DermaRhythm AI.
 * Persists user data locally via [DermaRhythmLocalStore] and reserves
 * [DermaRhythmApiService] for future Python REST API integration.
 */
class DermaRhythmRepository(
    val localStore: DermaRhythmLocalStore,
    @Suppress("unused")
    val apiService: DermaRhythmApiService = SampleDermaRhythmApiService()
) {
    fun getUserProfile(): UserProfile = localStore.loadUserProfile()
    fun saveUserProfile(profile: UserProfile) = localStore.saveUserProfile(profile)

    fun getSkinChecks(): List<SkinAnalysisResult> = localStore.loadSkinChecks()
    fun saveSkinChecks(items: List<SkinAnalysisResult>) = localStore.saveSkinChecks(items)

    fun getDiaryEntries(): Map<String, DiaryEntry> = localStore.loadDiaryEntries()
    fun saveDiaryEntries(entries: Map<String, DiaryEntry>) = localStore.saveDiaryEntries(entries)

    fun getMoodRecords(): Map<String, MoodRecord> = localStore.loadMoodRecords()
    fun saveMoodRecords(records: Map<String, MoodRecord>) = localStore.saveMoodRecords(records)

    fun getHabits(): Map<String, DailyHabitsRecord> = localStore.loadHabits()
    fun saveHabits(records: Map<String, DailyHabitsRecord>) = localStore.saveHabits(records)

    fun getMorningRoutineTemplate(completedIds: Set<String>): List<RoutineTask> = listOf(
        RoutineTask("am_cleanser", "Gentle Cleanser", "Cleanse softly with lukewarm water", isMorning = true, isCompleted = "am_cleanser" in completedIds),
        RoutineTask("am_moisturizer", "Moisturizer", "Seal in light daily hydration", isMorning = true, isCompleted = "am_moisturizer" in completedIds),
        RoutineTask("am_sunscreen", "Sun Protection", "Finish with broad-spectrum SPF", isMorning = true, isCompleted = "am_sunscreen" in completedIds)
    )

    fun getNightRoutineTemplate(completedIds: Set<String>): List<RoutineTask> = listOf(
        RoutineTask("pm_cleanser", "Gentle Cleanser", "Remove sunscreen and daily buildup", isMorning = false, isCompleted = "pm_cleanser" in completedIds),
        RoutineTask("pm_moisturizer", "Moisturizer", "Nourish skin comfortably overnight", isMorning = false, isCompleted = "pm_moisturizer" in completedIds),
        RoutineTask("pm_optional", "Personal Care Step", "Optional soothing serum or lip balm", isMorning = false, isOptional = true, isCompleted = "pm_optional" in completedIds)
    )

    fun getComparisons(): List<ComparisonRecord> = localStore.loadComparisons()
    fun saveComparisons(items: List<ComparisonRecord>) = localStore.saveComparisons(items)

    fun getNotificationPrefs(): NotificationPreferences = localStore.loadNotificationPrefs()
    fun saveNotificationPrefs(prefs: NotificationPreferences) = localStore.saveNotificationPrefs(prefs)

    fun getInitialChatMessages(): List<ChatMessage> = listOf(
        ChatMessage(
            id = "ai-welcome",
            text = "Hi! I'm Advisr Care, your educational skin companion. Ask me to review your diary or reflect on your daily habits. (Demo mode — general skincare information only, not medical advice.)",
            isFromUser = false,
            timestampLabel = DateUtils.currentTimeLabel()
        )
    )

    /**
     * Generates clearly labelled local demonstration guidance based on the user's
     * saved local diary, mood, and habit history until the Python AI backend is ready.
     */
    fun generateDemoCareReply(
        prompt: String,
        profile: UserProfile,
        diaryCount: Int,
        latestMood: String?,
        latestHabits: DailyHabitsRecord?
    ): ChatMessage {
        val lower = prompt.lowercase()
        val text = when {
            "diary" in lower -> buildString {
                append("Demo Summary: You currently have $diaryCount saved diary reflection(s)")
                if (!latestMood.isNullOrBlank()) append(" and your most recent mood was $latestMood")
                append(". For ${profile.skinType.label.lowercase()} skin, keeping short daily notes on weather, stress, and products can help you spot gentle patterns over time. ")
                append("General educational guidance only — not a medical diagnosis.")
            }
            "habit" in lower || "sleep" in lower || "water" in lower -> buildString {
                val sleepText = if ((latestHabits?.sleepHours ?: 0f) > 0f) "${latestHabits!!.sleepHours} hrs sleep" else "no sleep logged yet"
                val waterText = if ((latestHabits?.waterGlasses ?: 0) > 0) "${latestHabits!!.waterGlasses} glass(es) of water" else "no water logged yet"
                append("Demo Reflection: Today shows $sleepText and $waterText. ")
                append("Restful sleep, comfortable hydration, and a gentle morning/night routine often support overall skin comfort. Needs vary per person, so consider consulting a qualified professional for personalised advice.")
            }
            "red" in lower || "acne" in lower || "rash" in lower || "burn" in lower || "pain" in lower ->
                "Demo Notice: I cannot evaluate or diagnose medical skin concerns. If redness, irritation, or discomfort persists or worsens, please consult a dermatologist or qualified healthcare professional."
            else ->
                "Demo Response (${profile.skinType.label} skin): Consistency usually matters more than complex routines — gentle cleansing, comfortable moisturizing, and daily sun protection are widely recommended basics. When connected to the Python AI backend, Advisr Care will tailor educational suggestions using your authorized history."
        }
        return ChatMessage(
            id = "ai-${System.currentTimeMillis()}",
            text = text,
            isFromUser = false,
            timestampLabel = DateUtils.currentTimeLabel(),
            isDemoResponse = true
        )
    }

    companion object {
        @Volatile
        private var instance: DermaRhythmRepository? = null

        fun getInstance(context: Context): DermaRhythmRepository =
            instance ?: synchronized(this) {
                instance ?: DermaRhythmRepository(
                    localStore = PrefsDermaRhythmLocalStore(context.applicationContext)
                ).also { instance = it }
            }
    }
}
