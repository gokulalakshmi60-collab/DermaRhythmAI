package com.example.dermarhythmai.data.local

import android.content.Context
import android.content.SharedPreferences
import com.example.dermarhythmai.data.model.ComparisonRecord
import com.example.dermarhythmai.data.model.DailyHabitsRecord
import com.example.dermarhythmai.data.model.DiaryEntry
import com.example.dermarhythmai.data.model.MoodRecord
import com.example.dermarhythmai.data.model.MoodType
import com.example.dermarhythmai.data.model.NotificationPreferences
import com.example.dermarhythmai.data.model.SkinAnalysisResult
import com.example.dermarhythmai.data.model.SkinType
import com.example.dermarhythmai.data.model.UserProfile
import com.example.dermarhythmai.util.DateUtils
import com.example.dermarhythmai.util.SecurityUtils
import org.json.JSONArray
import org.json.JSONObject

/**
 * Local persistence contract (easily swappable to Room @Database/@Dao later).
 */
interface DermaRhythmLocalStore {
    fun loadUserProfile(): UserProfile
    fun saveUserProfile(profile: UserProfile)

    fun saveAuthAccount(email: String, passwordPlain: String)
    fun verifyAuthAccount(email: String, passwordPlain: String): Boolean
    fun hasRegisteredAccount(): Boolean
    fun isLoggedIn(): Boolean
    fun setLoggedIn(loggedIn: Boolean)
    fun isGuestSession(): Boolean
    fun setGuestSession(isGuest: Boolean)
    fun hasCompletedOnboarding(): Boolean
    fun setOnboardingCompleted(completed: Boolean)
    fun getRememberedEmail(): String
    fun setRememberedEmail(email: String)

    fun hasDiaryPin(): Boolean
    fun setDiaryPin(pinPlain: String)
    fun verifyDiaryPin(pinPlain: String): Boolean
    fun clearDiaryPin()
    fun isDiaryLockEnabled(): Boolean
    fun setDiaryLockEnabled(enabled: Boolean)

    fun loadSkinChecks(): List<SkinAnalysisResult>
    fun saveSkinChecks(items: List<SkinAnalysisResult>)

    fun loadDiaryEntries(): Map<String, DiaryEntry>
    fun saveDiaryEntries(entries: Map<String, DiaryEntry>)

    fun loadMoodRecords(): Map<String, MoodRecord>
    fun saveMoodRecords(records: Map<String, MoodRecord>)

    fun loadHabits(): Map<String, DailyHabitsRecord>
    fun saveHabits(records: Map<String, DailyHabitsRecord>)

    fun loadRoutineCompletion(dateKey: String, isMorning: Boolean): Set<String>
    fun saveRoutineCompletion(dateKey: String, isMorning: Boolean, completedIds: Set<String>)

    fun loadComparisons(): List<ComparisonRecord>
    fun saveComparisons(items: List<ComparisonRecord>)

    fun loadNotificationPrefs(): NotificationPreferences
    fun saveNotificationPrefs(prefs: NotificationPreferences)

    fun exportAllDataJson(): String
}

/**
 * Persistent local storage using SharedPreferences + org.json (built into Android SDK).
 * All passwords and diary PINs are stored solely as salted SHA-256 hashes, never plain text.
 * NOTE: Prototype local storage only — swap with Room + EncryptedSharedPreferences/Keystore
 * and secure backend authentication before production deployment.
 */
class PrefsDermaRhythmLocalStore(context: Context) : DermaRhythmLocalStore {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("dermarhythm_local_store", Context.MODE_PRIVATE)

    override fun loadUserProfile(): UserProfile {
        val raw = prefs.getString(KEY_PROFILE, null) ?: return UserProfile()
        return runCatching {
            val obj = JSONObject(raw)
            val goalsSet = buildSet {
                val arr = obj.optJSONArray("trackingGoals")
                if (arr != null) {
                    for (i in 0 until arr.length()) add(arr.optString(i))
                }
            }
            UserProfile(
                id = obj.optString("id", "demo-user-01"),
                fullName = obj.optString("fullName", "Lakshmi Devi"),
                preferredName = obj.optString("preferredName", "Lakshmi"),
                email = obj.optString("email", "lakshmi@dermarhythm.demo"),
                dateOfBirth = obj.optString("dateOfBirth", "2004-06-15"),
                age = obj.optInt("age", 22),
                gender = obj.optString("gender", "Prefer not to say"),
                primaryGoal = obj.optString("primaryGoal", "Consistent daily skin tracking"),
                trackingGoals = goalsSet.ifEmpty { setOf("Skin Changes", "Mood", "Routine") },
                skinType = runCatching {
                    SkinType.valueOf(obj.optString("skinType", SkinType.COMBINATION.name))
                }.getOrDefault(SkinType.COMBINATION),
                avatarPath = obj.optString("avatarPath", "").ifBlank { null }
            )
        }.getOrDefault(UserProfile())
    }

    override fun saveUserProfile(profile: UserProfile) {
        val obj = JSONObject().apply {
            put("id", profile.id)
            put("fullName", profile.fullName)
            put("preferredName", profile.preferredName)
            put("email", profile.email)
            put("dateOfBirth", profile.dateOfBirth)
            put("age", profile.age)
            put("gender", profile.gender)
            put("primaryGoal", profile.primaryGoal)
            put("trackingGoals", JSONArray(profile.trackingGoals.toList()))
            put("skinType", profile.skinType.name)
            put("avatarPath", profile.avatarPath ?: "")
        }
        prefs.edit().putString(KEY_PROFILE, obj.toString()).apply()
    }

    override fun saveAuthAccount(email: String, passwordPlain: String) {
        val salt = SecurityUtils.generateSaltHex()
        val hash = SecurityUtils.hashWithSalt(passwordPlain, salt)
        prefs.edit()
            .putString(KEY_AUTH_EMAIL, email.trim().lowercase())
            .putString(KEY_AUTH_SALT, salt)
            .putString(KEY_AUTH_HASH, hash)
            .apply()
    }

    override fun verifyAuthAccount(email: String, passwordPlain: String): Boolean {
        val storedEmail = prefs.getString(KEY_AUTH_EMAIL, null) ?: return false
        val salt = prefs.getString(KEY_AUTH_SALT, null) ?: return false
        val hash = prefs.getString(KEY_AUTH_HASH, null) ?: return false
        return storedEmail.equals(email.trim(), ignoreCase = true) &&
            SecurityUtils.verify(passwordPlain, salt, hash)
    }

    override fun hasRegisteredAccount(): Boolean =
        !prefs.getString(KEY_AUTH_HASH, null).isNullOrBlank()

    override fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_LOGGED_IN, false)

    override fun setLoggedIn(loggedIn: Boolean) {
        prefs.edit().putBoolean(KEY_LOGGED_IN, loggedIn).apply()
    }

    override fun isGuestSession(): Boolean = prefs.getBoolean(KEY_GUEST_SESSION, false)

    override fun setGuestSession(isGuest: Boolean) {
        prefs.edit().putBoolean(KEY_GUEST_SESSION, isGuest).apply()
    }

    override fun hasCompletedOnboarding(): Boolean = prefs.getBoolean(KEY_ONBOARDING_COMPLETED, false)

    override fun setOnboardingCompleted(completed: Boolean) {
        prefs.edit().putBoolean(KEY_ONBOARDING_COMPLETED, completed).apply()
    }

    override fun getRememberedEmail(): String = prefs.getString(KEY_REMEMBER_EMAIL, "") ?: ""

    override fun setRememberedEmail(email: String) {
        prefs.edit().putString(KEY_REMEMBER_EMAIL, email).apply()
    }

    override fun hasDiaryPin(): Boolean =
        !prefs.getString(KEY_DIARY_PIN_HASH, null).isNullOrBlank()

    override fun setDiaryPin(pinPlain: String) {
        val salt = SecurityUtils.generateSaltHex()
        val hash = SecurityUtils.hashWithSalt(pinPlain, salt)
        prefs.edit()
            .putString(KEY_DIARY_PIN_SALT, salt)
            .putString(KEY_DIARY_PIN_HASH, hash)
            .putBoolean(KEY_DIARY_LOCK_ENABLED, true)
            .apply()
    }

    override fun verifyDiaryPin(pinPlain: String): Boolean {
        val salt = prefs.getString(KEY_DIARY_PIN_SALT, null) ?: return false
        val hash = prefs.getString(KEY_DIARY_PIN_HASH, null) ?: return false
        return SecurityUtils.verify(pinPlain, salt, hash)
    }

    override fun clearDiaryPin() {
        prefs.edit()
            .remove(KEY_DIARY_PIN_SALT)
            .remove(KEY_DIARY_PIN_HASH)
            .putBoolean(KEY_DIARY_LOCK_ENABLED, false)
            .apply()
    }

    override fun isDiaryLockEnabled(): Boolean =
        prefs.getBoolean(KEY_DIARY_LOCK_ENABLED, false) && hasDiaryPin()

    override fun setDiaryLockEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DIARY_LOCK_ENABLED, enabled && hasDiaryPin()).apply()
    }

    override fun loadSkinChecks(): List<SkinAnalysisResult> {
        val raw = prefs.getString(KEY_SKIN_CHECKS, null) ?: return defaultSampleSkinChecks()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        SkinAnalysisResult(
                            id = o.getString("id"),
                            dateKey = o.getString("dateKey"),
                            dateLabel = o.getString("dateLabel"),
                            photoPath = o.optString("photoPath", "").ifBlank { null },
                            visibleTextureScore = o.optInt("visibleTextureScore", 72),
                            visibleTextureLabel = o.optString("visibleTextureLabel", "Balanced"),
                            visibleRednessScore = o.optInt("visibleRednessScore", 28),
                            visibleRednessLabel = o.optString("visibleRednessLabel", "Low"),
                            skinComfortScore = o.optInt("skinComfortScore", 4),
                            lightingConsistency = o.optString("lightingConsistency", "Natural daylight"),
                            summary = o.optString("summary", ""),
                            isSampleData = o.optBoolean("isSampleData", true)
                        )
                    )
                }
            }
        }.getOrDefault(defaultSampleSkinChecks())
    }

    override fun saveSkinChecks(items: List<SkinAnalysisResult>) {
        val arr = JSONArray()
        items.forEach { item ->
            arr.put(
                JSONObject().apply {
                    put("id", item.id)
                    put("dateKey", item.dateKey)
                    put("dateLabel", item.dateLabel)
                    put("photoPath", item.photoPath ?: "")
                    put("visibleTextureScore", item.visibleTextureScore)
                    put("visibleTextureLabel", item.visibleTextureLabel)
                    put("visibleRednessScore", item.visibleRednessScore)
                    put("visibleRednessLabel", item.visibleRednessLabel)
                    put("skinComfortScore", item.skinComfortScore)
                    put("lightingConsistency", item.lightingConsistency)
                    put("summary", item.summary)
                    put("isSampleData", item.isSampleData)
                }
            )
        }
        prefs.edit().putString(KEY_SKIN_CHECKS, arr.toString()).apply()
    }

    override fun loadDiaryEntries(): Map<String, DiaryEntry> {
        val raw = prefs.getString(KEY_DIARY_ENTRIES, null) ?: return defaultSampleDiaryEntries()
        return runCatching {
            val arr = JSONArray(raw)
            buildMap {
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    val feelings = buildSet {
                        val fArr = o.optJSONArray("skinFeelings")
                        if (fArr != null) {
                            for (j in 0 until fArr.length()) add(fArr.optString(j))
                        }
                    }
                    val entry = DiaryEntry(
                        id = o.getString("id"),
                        dateKey = o.getString("dateKey"),
                        title = o.optString("title", ""),
                        content = o.optString("content", ""),
                        skinFeelings = feelings,
                        linkedSkinCheckId = o.optString("linkedSkinCheckId", "").ifBlank { null },
                        updatedAtLabel = o.optString("updatedAtLabel", "")
                    )
                    put(entry.dateKey, entry)
                }
            }
        }.getOrDefault(defaultSampleDiaryEntries())
    }

    override fun saveDiaryEntries(entries: Map<String, DiaryEntry>) {
        val arr = JSONArray()
        entries.values.forEach { entry ->
            arr.put(
                JSONObject().apply {
                    put("id", entry.id)
                    put("dateKey", entry.dateKey)
                    put("title", entry.title)
                    put("content", entry.content)
                    put("skinFeelings", JSONArray(entry.skinFeelings.toList()))
                    put("linkedSkinCheckId", entry.linkedSkinCheckId ?: "")
                    put("updatedAtLabel", entry.updatedAtLabel)
                }
            )
        }
        prefs.edit().putString(KEY_DIARY_ENTRIES, arr.toString()).apply()
    }

    override fun loadMoodRecords(): Map<String, MoodRecord> {
        val raw = prefs.getString(KEY_MOOD_RECORDS, null) ?: return defaultSampleMoodRecords()
        return runCatching {
            val arr = JSONArray(raw)
            buildMap {
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    val factors = buildSet {
                        val fArr = o.optJSONArray("factors")
                        if (fArr != null) {
                            for (j in 0 until fArr.length()) add(fArr.optString(j))
                        }
                    }
                    val record = MoodRecord(
                        dateKey = o.getString("dateKey"),
                        mood = runCatching {
                            MoodType.valueOf(o.optString("mood", MoodType.CALM.name))
                        }.getOrDefault(MoodType.CALM),
                        factors = factors,
                        note = o.optString("note", "")
                    )
                    put(record.dateKey, record)
                }
            }
        }.getOrDefault(defaultSampleMoodRecords())
    }

    override fun saveMoodRecords(records: Map<String, MoodRecord>) {
        val arr = JSONArray()
        records.values.forEach { r ->
            arr.put(
                JSONObject().apply {
                    put("dateKey", r.dateKey)
                    put("mood", r.mood.name)
                    put("factors", JSONArray(r.factors.toList()))
                    put("note", r.note)
                }
            )
        }
        prefs.edit().putString(KEY_MOOD_RECORDS, arr.toString()).apply()
    }

    override fun loadHabits(): Map<String, DailyHabitsRecord> {
        val raw = prefs.getString(KEY_HABITS, null) ?: return defaultSampleHabits()
        return runCatching {
            val arr = JSONArray(raw)
            buildMap {
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    val rec = DailyHabitsRecord(
                        dateKey = o.getString("dateKey"),
                        sleepHours = o.optDouble("sleepHours", 0.0).toFloat(),
                        waterGlasses = o.optInt("waterGlasses", 0),
                        dietNote = o.optString("dietNote", ""),
                        lifestyleNote = o.optString("lifestyleNote", ""),
                        isSaved = o.optBoolean("isSaved", true)
                    )
                    put(rec.dateKey, rec)
                }
            }
        }.getOrDefault(defaultSampleHabits())
    }

    override fun saveHabits(records: Map<String, DailyHabitsRecord>) {
        val arr = JSONArray()
        records.values.forEach { r ->
            arr.put(
                JSONObject().apply {
                    put("dateKey", r.dateKey)
                    put("sleepHours", r.sleepHours.toDouble())
                    put("waterGlasses", r.waterGlasses)
                    put("dietNote", r.dietNote)
                    put("lifestyleNote", r.lifestyleNote)
                    put("isSaved", r.isSaved)
                }
            )
        }
        prefs.edit().putString(KEY_HABITS, arr.toString()).apply()
    }

    override fun loadRoutineCompletion(dateKey: String, isMorning: Boolean): Set<String> {
        val key = if (isMorning) "routine_am_$dateKey" else "routine_pm_$dateKey"
        return prefs.getStringSet(key, emptySet())?.toSet() ?: emptySet()
    }

    override fun saveRoutineCompletion(dateKey: String, isMorning: Boolean, completedIds: Set<String>) {
        val key = if (isMorning) "routine_am_$dateKey" else "routine_pm_$dateKey"
        prefs.edit().putStringSet(key, completedIds).apply()
    }

    override fun loadComparisons(): List<ComparisonRecord> {
        val raw = prefs.getString(KEY_COMPARISONS, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        ComparisonRecord(
                            id = o.getString("id"),
                            firstCheckId = o.getString("firstCheckId"),
                            secondCheckId = o.getString("secondCheckId"),
                            savedDateLabel = o.optString("savedDateLabel", ""),
                            note = o.optString("note", "")
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    override fun saveComparisons(items: List<ComparisonRecord>) {
        val arr = JSONArray()
        items.forEach { c ->
            arr.put(
                JSONObject().apply {
                    put("id", c.id)
                    put("firstCheckId", c.firstCheckId)
                    put("secondCheckId", c.secondCheckId)
                    put("savedDateLabel", c.savedDateLabel)
                    put("note", c.note)
                }
            )
        }
        prefs.edit().putString(KEY_COMPARISONS, arr.toString()).apply()
    }

    override fun loadNotificationPrefs(): NotificationPreferences {
        return NotificationPreferences(
            dailySkinCheckEnabled = prefs.getBoolean("notif_skin_check", true),
            diaryReminderEnabled = prefs.getBoolean("notif_diary", true),
            nightRoutineEnabled = prefs.getBoolean("notif_night", true)
        )
    }

    override fun saveNotificationPrefs(notificationPrefs: NotificationPreferences) {
        prefs.edit()
            .putBoolean("notif_skin_check", notificationPrefs.dailySkinCheckEnabled)
            .putBoolean("notif_diary", notificationPrefs.diaryReminderEnabled)
            .putBoolean("notif_night", notificationPrefs.nightRoutineEnabled)
            .apply()
    }

    override fun exportAllDataJson(): String {
        val profile = loadUserProfile()
        return JSONObject().apply {
            put("app", "DermaRhythm AI")
            put("exportedAt", DateUtils.todayKey())
            put("disclaimer", "Contains user entries and clearly labelled sample demonstration data.")
            put("profile", JSONObject().apply {
                put("fullName", profile.fullName)
                put("preferredName", profile.preferredName)
                put("skinType", profile.skinType.label)
                put("age", profile.age)
            })
            put("skinCheckCount", loadSkinChecks().size)
            put("diaryEntryCount", loadDiaryEntries().size)
            put("moodRecordCount", loadMoodRecords().size)
            put("habitLogCount", loadHabits().size)
            put("savedComparisonCount", loadComparisons().size)
        }.toString(2)
    }

    private fun defaultSampleSkinChecks(): List<SkinAnalysisResult> = listOf(
        SkinAnalysisResult(
            id = "sample-day-1",
            dateKey = DateUtils.offsetDateKey(9),
            dateLabel = "Day 1 • ${DateUtils.formatShort(DateUtils.offsetDateKey(9))}",
            visibleTextureScore = 62,
            visibleTextureLabel = "Mildly uneven (sample)",
            visibleRednessScore = 44,
            visibleRednessLabel = "Mild redness (sample)",
            skinComfortScore = 3,
            lightingConsistency = "Indoor soft light",
            summary = "Sample Day 1 baseline entry. Keep lighting and distance consistent when capturing future photos.",
            isSampleData = true
        ),
        SkinAnalysisResult(
            id = "sample-day-4",
            dateKey = DateUtils.offsetDateKey(6),
            dateLabel = "Day 4 • ${DateUtils.formatShort(DateUtils.offsetDateKey(6))}",
            visibleTextureScore = 69,
            visibleTextureLabel = "Moderately smooth (sample)",
            visibleRednessScore = 38,
            visibleRednessLabel = "Mild-low (sample)",
            skinComfortScore = 3,
            lightingConsistency = "Consistent morning light",
            summary = "Sample mid-week observation showing steady routine consistency.",
            isSampleData = true
        ),
        SkinAnalysisResult(
            id = "sample-day-7",
            dateKey = DateUtils.offsetDateKey(3),
            dateLabel = "Day 7 • ${DateUtils.formatShort(DateUtils.offsetDateKey(3))}",
            visibleTextureScore = 76,
            visibleTextureLabel = "Balanced (sample)",
            visibleRednessScore = 30,
            visibleRednessLabel = "Low (sample)",
            skinComfortScore = 4,
            lightingConsistency = "Consistent natural light",
            summary = "Sample Day 7 observation. Always note lighting differences when reviewing side-by-side photos.",
            isSampleData = true
        ),
        SkinAnalysisResult(
            id = "sample-day-10",
            dateKey = DateUtils.todayKey(),
            dateLabel = "Day 10 • ${DateUtils.formatShort(DateUtils.todayKey())}",
            visibleTextureScore = 82,
            visibleTextureLabel = "Smooth appearance (sample)",
            visibleRednessScore = 24,
            visibleRednessLabel = "Low redness (sample)",
            skinComfortScore = 5,
            lightingConsistency = "Consistent morning daylight",
            summary = "Sample Day 10 observation paired with logged routine consistency. Not a medical assessment.",
            isSampleData = true
        )
    )

    private fun defaultSampleDiaryEntries(): Map<String, DiaryEntry> {
        val d1 = DateUtils.offsetDateKey(9)
        val d5 = DateUtils.offsetDateKey(4)
        val today = DateUtils.todayKey()
        return mapOf(
            d1 to DiaryEntry(
                id = "diary-sample-1",
                dateKey = d1,
                title = "Starting my DermaRhythm",
                content = "Sample entry: Noticed mild dryness on cheeks after a late study night. Focusing on gentle cleansing and moisturizing.",
                skinFeelings = setOf("Dry", "Sensitive"),
                linkedSkinCheckId = "sample-day-1",
                updatedAtLabel = "Sample entry"
            ),
            d5 to DiaryEntry(
                id = "diary-sample-2",
                dateKey = d5,
                title = "Mid-week calm check",
                content = "Sample entry: Skin felt more comfortable today after keeping morning sunscreen consistent.",
                skinFeelings = setOf("Calm", "Balanced"),
                updatedAtLabel = "Sample entry"
            ),
            today to DiaryEntry(
                id = "diary-sample-3",
                dateKey = today,
                title = "Feeling refreshed",
                content = "Sample entry: Good rest made my skin feel calm and balanced this morning.",
                skinFeelings = setOf("Balanced"),
                linkedSkinCheckId = "sample-day-10",
                updatedAtLabel = "Sample entry"
            )
        )
    }

    private fun defaultSampleMoodRecords(): Map<String, MoodRecord> = mapOf(
        DateUtils.offsetDateKey(9) to MoodRecord(DateUtils.offsetDateKey(9), MoodType.TIRED, setOf("Study", "Sleep"), "Late night study"),
        DateUtils.offsetDateKey(8) to MoodRecord(DateUtils.offsetDateKey(8), MoodType.NEUTRAL, setOf("Work"), ""),
        DateUtils.offsetDateKey(6) to MoodRecord(DateUtils.offsetDateKey(6), MoodType.CALM, setOf("Sleep", "Skin"), "Relaxed evening"),
        DateUtils.offsetDateKey(5) to MoodRecord(DateUtils.offsetDateKey(5), MoodType.STRESSED, setOf("Study"), "Project deadline"),
        DateUtils.offsetDateKey(4) to MoodRecord(DateUtils.offsetDateKey(4), MoodType.CALM, setOf("Sleep"), ""),
        DateUtils.offsetDateKey(2) to MoodRecord(DateUtils.offsetDateKey(2), MoodType.HAPPY, setOf("Skin", "Sleep"), "Fresh morning"),
        DateUtils.offsetDateKey(1) to MoodRecord(DateUtils.offsetDateKey(1), MoodType.CALM, setOf("Skin"), ""),
        DateUtils.todayKey() to MoodRecord(DateUtils.todayKey(), MoodType.HAPPY, setOf("Sleep", "Skin"), "Consistent routine")
    )

    private fun defaultSampleHabits(): Map<String, DailyHabitsRecord> = mapOf(
        DateUtils.todayKey() to DailyHabitsRecord(
            dateKey = DateUtils.todayKey(),
            sleepHours = 7.5f,
            waterGlasses = 5,
            dietNote = "Fresh fruits and balanced lunch (sample)",
            lifestyleNote = "",
            isSaved = false
        )
    )

    companion object {
        private const val KEY_PROFILE = "user_profile"
        private const val KEY_AUTH_EMAIL = "auth_email"
        private const val KEY_AUTH_SALT = "auth_salt"
        private const val KEY_AUTH_HASH = "auth_hash"
        private const val KEY_LOGGED_IN = "is_logged_in"
        private const val KEY_GUEST_SESSION = "is_guest_session"
        private const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
        private const val KEY_REMEMBER_EMAIL = "remembered_email"
        private const val KEY_DIARY_PIN_SALT = "diary_pin_salt"
        private const val KEY_DIARY_PIN_HASH = "diary_pin_hash"
        private const val KEY_DIARY_LOCK_ENABLED = "diary_lock_enabled"
        private const val KEY_SKIN_CHECKS = "skin_checks"
        private const val KEY_DIARY_ENTRIES = "diary_entries"
        private const val KEY_MOOD_RECORDS = "mood_records"
        private const val KEY_HABITS = "daily_habits"
        private const val KEY_COMPARISONS = "saved_comparisons"
    }
}
